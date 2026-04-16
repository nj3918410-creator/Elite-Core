package com.hotmail.codeextractor;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText emailInput, dataInput;
    private TextView resultText;
    private Button extractBtn, clearBtn, generateBtn, copyBtn;
    private SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        preferences = getSharedPreferences("HotmailExtractor", MODE_PRIVATE);

        // Initialize Views
        emailInput = findViewById(R.id.emailInput);
        dataInput = findViewById(R.id.dataInput);
        resultText = findViewById(R.id.resultText);
        extractBtn = findViewById(R.id.extractBtn);
        clearBtn = findViewById(R.id.clearBtn);
        generateBtn = findViewById(R.id.generateBtn);
        copyBtn = findViewById(R.id.copyBtn);

        // Set saved email if exists
        String savedEmail = preferences.getString("email", "user@hotmail.com");
        emailInput.setText(savedEmail);

        // Button Listeners
        extractBtn.setOnClickListener(v -> extractCode());
        clearBtn.setOnClickListener(v -> clearData());
        generateBtn.setOnClickListener(v -> generateTestCode());
        copyBtn.setOnClickListener(v -> copyCode());

        // Check if overlay permission is granted
        if (Build.VERSION.SDK_16 >= Build.VERSION_CODES.30) {
            if (!Settings.canDrawOverlays(this)) {
                showOverlayPermissionDialog();
            }
        }

        // Start overlay service
        startOverlayService();
    }

    private void extractCode() {
        String data = dataInput.getText().toString().trim();
        
        if (data.isEmpty()) {
            Toast.makeText(this, "Please paste data first", Toast.LENGTH_SHORT).show();
            return;
        }

        // Extract verification code
        String code = parseCode(data);
        
        if (!code.isEmpty()) {
            resultText.setText(code);
            resultText.setTextColor(getResources().getColor(R.color.success_green));
            Toast.makeText(this, "Code extracted: " + code, Toast.LENGTH_SHORT).show();
            
            // Save to preferences
            preferences.edit().putString("last_code", code).apply();
        } else {
            resultText.setText("No code found!");
            resultText.setTextColor(getResources().getColor(R.color.error_red));
            Toast.makeText(this, "Could not extract code from data", Toast.LENGTH_SHORT).show();
        }
    }

    private String parseCode(String data) {
        // Pattern 1: code=XXXXXX or code: XXXXXX (4-8 digits)
        java.util.regex.Pattern pattern1 = java.util.regex.Pattern.compile("code[=:\\s]+(\\d{4,8})", java.util.regex.Pattern.CASE_INSENSITIVE);
        java.util.regex.Matcher matcher1 = pattern1.matcher(data);
        if (matcher1.find()) {
            return matcher1.group(1);
        }

        // Pattern 2: verification=XXXXXX or verification: XXXXXX (4-8 digits)
        java.util.regex.Pattern pattern2 = java.util.regex.Pattern.compile("verification[=:\\s]+(\\d{4,8})", java.util.regex.Pattern.CASE_INSENSITIVE);
        java.util.regex.Matcher matcher2 = pattern2.matcher(data);
        if (matcher2.find()) {
            return matcher2.group(1);
        }

        // Pattern 3: otp=XXXXXX, token=XXXXXX, pin=XXXXXX (4-8 digits)
        java.util.regex.Pattern pattern3 = java.util.regex.Pattern.compile("(otp|token|pin|passwd|pass)[=:\\s]+(\\d{4,8})", java.util.regex.Pattern.CASE_INSENSITIVE);
        java.util.regex.Matcher matcher3 = pattern3.matcher(data);
        if (matcher3.find()) {
            return matcher3.group(2);
        }

        // Pattern 4: Standalone 5-8 digit codes (word boundaries)
        java.util.regex.Pattern pattern4 = java.util.regex.Pattern.compile("\\b(\\d{5,8})\\b");
        java.util.regex.Matcher matcher4 = pattern4.matcher(data);
        if (matcher4.find()) {
            return matcher4.group(1);
        }

        // Pattern 5: Extract from pipe-separated data (email|pass|token|code|id)
        String[] parts = data.split("[|,;\\s]+");
        for (String part : parts) {
            // Try 5-8 digit codes
            if (part.matches("\\d{5,8}")) {
                return part;
            }
        }

        // Pattern 6: Last resort - any 4+ digit sequence
        java.util.regex.Pattern pattern6 = java.util.regex.Pattern.compile("(\\d{4,8})");
        java.util.regex.Matcher matcher6 = pattern6.matcher(data);
        if (matcher6.find()) {
            return matcher6.group(1);
        }

        return "";
    }

    private void generateTestCode() {
        int code = (int) (Math.random() * 900000) + 100000;
        String codeStr = String.valueOf(code);
        resultText.setText(codeStr);
        resultText.setTextColor(getResources().getColor(R.color.success_green));
        Toast.makeText(this, "Test code generated: " + codeStr, Toast.LENGTH_SHORT).show();
    }

    private void copyCode() {
        String code = resultText.getText().toString();
        if (code.isEmpty() || code.contains("code")) {
            Toast.makeText(this, "No code to copy", Toast.LENGTH_SHORT).show();
            return;
        }

        android.content.ClipboardManager clipboard = 
            (android.content.ClipboardManager) getSystemService(android.content.Context.CLIPBOARD_SERVICE);
        android.content.ClipData clip = android.content.ClipData.newPlainText("code", code);
        clipboard.setPrimaryClip(clip);
        
        Toast.makeText(this, "Code copied to clipboard!", Toast.LENGTH_SHORT).show();
    }

    private void clearData() {
        dataInput.setText("");
        resultText.setText("Extracted code will appear here");
        resultText.setTextColor(getResources().getColor(R.color.text_light));
    }

    private void startOverlayService() {
        Intent intent = new Intent(this, HotmailOverlayService.class);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            startForegroundService(intent);
        } else {
            startService(intent);
        }
    }

    private void showOverlayPermissionDialog() {
        new androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle("Overlay Permission Required")
            .setMessage("This app needs permission to draw over other apps for overlay functionality.")
            .setPositiveButton("Grant", (dialog, which) -> {
                Intent intent = new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    android.net.Uri.parse("package:" + getPackageName()));
                startActivity(intent);
            })
            .setNegativeButton("Cancel", null)
            .show();
    }

    @Override
    protected void onPause() {
        super.onPause();
        // Save current email
        String email = emailInput.getText().toString();
        if (!email.isEmpty()) {
            preferences.edit().putString("email", email).apply();
        }
    }
}
