package com.hotmail.codeextractor;

import android.app.Service;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.PixelFormat;
import android.os.Build;
import android.os.IBinder;
import android.provider.Settings;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;

public class HotmailOverlayService extends Service {
    
    private WindowManager windowManager;
    private View overlayView;
    private LinearLayout floatingContainer;
    private WindowManager.LayoutParams params;
    private SharedPreferences preferences;
    private boolean isExpanded = false;
    private float lastX, lastY;
    private int offsetX, offsetY;

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        Log.d("HotmailOverlay", "Service Started");
        
        if (overlayView == null) {
            createOverlay();
        }
        
        return START_STICKY;
    }

    private void createOverlay() {
        preferences = getSharedPreferences("HotmailExtractor", MODE_PRIVATE);
        windowManager = (WindowManager) getSystemService(WINDOW_SERVICE);

        // Floating Button Layout
        LinearLayout floatingButton = new LinearLayout(this);
        floatingButton.setLayoutParams(new LinearLayout.LayoutParams(80, 80));
        floatingButton.setBackgroundResource(android.R.drawable.ic_dialog_info);
        floatingButton.setGravity(Gravity.CENTER);

        ImageView icon = new ImageView(this);
        icon.setLayoutParams(new LinearLayout.LayoutParams(48, 48));
        icon.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        icon.setImageResource(android.R.drawable.ic_menu_view);
        floatingButton.addView(icon);

        // Expanded Container
        floatingContainer = new LinearLayout(this);
        floatingContainer.setLayoutParams(new LinearLayout.LayoutParams(320, LinearLayout.LayoutParams.WRAP_CONTENT));
        floatingContainer.setOrientation(LinearLayout.VERTICAL);
        floatingContainer.setBackgroundColor(0xFFFFFFFF);
        floatingContainer.setPadding(16, 16, 16, 16);
        floatingContainer.setElevation(8);
        floatingContainer.setVisibility(View.GONE);

        // Title
        TextView title = new TextView(this);
        title.setText("🔐 Hotmail Code Extractor");
        title.setTextSize(14);
        title.setTextColor(0xFF0078d4);
        title.setTypeface(null, android.graphics.Typeface.BOLD);
        floatingContainer.addView(title);

        // Data Input
        EditText dataInput = new EditText(this);
        dataInput.setHint("Paste data here");
        dataInput.setLayoutParams(new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 
            100
        ));
        dataInput.setPadding(8, 8, 8, 8);
        dataInput.setTextSize(12);
        floatingContainer.addView(dataInput);

        // Extract Button
        Button extractBtn = new Button(this);
        extractBtn.setText("Extract Code");
        extractBtn.setTextSize(11);
        extractBtn.setLayoutParams(new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        ));
        extractBtn.setBackgroundColor(0xFF0078d4);
        extractBtn.setTextColor(0xFFFFFFFF);
        extractBtn.setMargin(0, 8, 0, 4);
        floatingContainer.addView(extractBtn);

        // Result Text
        TextView resultText = new TextView(this);
        resultText.setText("Ready...");
        resultText.setTextSize(13);
        resultText.setTextColor(0xFF10b981);
        resultText.setTypeface(null, android.graphics.Typeface.BOLD);
        resultText.setLayoutParams(new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        ));
        resultText.setPadding(8, 8, 8, 8);
        resultText.setBackgroundColor(0xFFF0F0F0);
        floatingContainer.addView(resultText);

        // Copy Button
        Button copyBtn = new Button(this);
        copyBtn.setText("📋 Copy");
        copyBtn.setTextSize(11);
        copyBtn.setLayoutParams(new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        ));
        copyBtn.setBackgroundColor(0xFF10b981);
        copyBtn.setTextColor(0xFFFFFFFF);
        copyBtn.setMargin(0, 8, 0, 0);
        floatingContainer.addView(copyBtn);

        // Button Listeners
        extractBtn.setOnClickListener(v -> {
            String data = dataInput.getText().toString().trim();
            String code = parseCode(data);
            if (!code.isEmpty()) {
                resultText.setText(code);
                resultText.setTextColor(0xFF10b981);
                preferences.edit().putString("last_code", code).apply();
            } else {
                resultText.setText("No code found");
                resultText.setTextColor(0xFFef4444);
            }
        });

        copyBtn.setOnClickListener(v -> {
            String code = resultText.getText().toString();
            if (!code.isEmpty() && code.matches("\\d+")) {
                android.content.ClipboardManager clipboard = 
                    (android.content.ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
                android.content.ClipData clip = android.content.ClipData.newPlainText("code", code);
                clipboard.setPrimaryClip(clip);
                Toast.makeText(this, "✓ Copied: " + code, Toast.LENGTH_SHORT).show();
            }
        });

        floatingButton.setOnClickListener(v -> {
            isExpanded = !isExpanded;
            floatingContainer.setVisibility(isExpanded ? View.VISIBLE : View.GONE);
        });

        floatingButton.setOnTouchListener((v, event) -> handleTouch(event, floatingButton));

        // Add to window
        params = new WindowManager.LayoutParams(
            80, 80,
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.O 
                ? WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
                : WindowManager.LayoutParams.TYPE_PHONE,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE | 
            WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE |
            WindowManager.LayoutParams.FLAG_HARDWARE_ACCELERATED,
            PixelFormat.TRANSLUCENT
        );

        params.gravity = Gravity.TOP | Gravity.RIGHT;
        params.x = 0;
        params.y = 100;

        try {
            windowManager.addView(floatingButton, params);
            
            // Add expanded view (with touch)
            WindowManager.LayoutParams expandedParams = new WindowManager.LayoutParams(
                340, WindowManager.LayoutParams.WRAP_CONTENT,
                Build.VERSION.SDK_INT >= Build.VERSION_CODES.O 
                    ? WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
                    : WindowManager.LayoutParams.TYPE_PHONE,
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE |
                WindowManager.LayoutParams.FLAG_HARDWARE_ACCELERATED,
                PixelFormat.TRANSLUCENT
            );
            
            expandedParams.gravity = Gravity.TOP | Gravity.RIGHT;
            expandedParams.x = 0;
            expandedParams.y = 100;
            
            windowManager.addView(floatingContainer, expandedParams);
        } catch (Exception e) {
            Log.e("HotmailOverlay", "Error adding view: " + e.getMessage());
        }

        overlayView = floatingButton;
    }

    private boolean handleTouch(MotionEvent event, View view) {
        switch (event.getAction()) {
            case MotionEvent.ACTION_DOWN:
                lastX = event.getRawX();
                lastY = event.getRawY();
                offsetX = params.x;
                offsetY = params.y;
                return true;
            case MotionEvent.ACTION_MOVE:
                int dx = (int) (event.getRawX() - lastX);
                int dy = (int) (event.getRawY() - lastY);
                params.x = offsetX + dx;
                params.y = offsetY + dy;
                windowManager.updateViewLayout(view, params);
                return true;
        }
        return false;
    }

    private String parseCode(String data) {
        if (data.isEmpty()) return "";

        // Pattern 1: code=XXXXXX (4-8 digits)
        java.util.regex.Pattern pattern1 = java.util.regex.Pattern.compile("code[=:\\s]+(\\d{4,8})", java.util.regex.Pattern.CASE_INSENSITIVE);
        java.util.regex.Matcher matcher1 = pattern1.matcher(data);
        if (matcher1.find()) {
            return matcher1.group(1);
        }

        // Pattern 2: verification=XXXXXX (4-8 digits)
        java.util.regex.Pattern pattern2 = java.util.regex.Pattern.compile("verification[=:\\s]+(\\d{4,8})", java.util.regex.Pattern.CASE_INSENSITIVE);
        java.util.regex.Matcher matcher2 = pattern2.matcher(data);
        if (matcher2.find()) {
            return matcher2.group(1);
        }

        // Pattern 3: otp, token, pin, password (4-8 digits)
        java.util.regex.Pattern pattern3 = java.util.regex.Pattern.compile("(otp|token|pin|passwd|pass|verification)[=:\\s]+(\\d{4,8})", java.util.regex.Pattern.CASE_INSENSITIVE);
        java.util.regex.Matcher matcher3 = pattern3.matcher(data);
        if (matcher3.find()) {
            return matcher3.group(2);
        }

        // Pattern 4: Standalone 5-8 digit codes
        java.util.regex.Pattern pattern4 = java.util.regex.Pattern.compile("\\b(\\d{5,8})\\b");
        java.util.regex.Matcher matcher4 = pattern4.matcher(data);
        if (matcher4.find()) {
            return matcher4.group(1);
        }

        return "";
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (overlayView != null && windowManager != null) {
            try {
                windowManager.removeView(overlayView);
                windowManager.removeView(floatingContainer);
            } catch (Exception e) {
                Log.e("HotmailOverlay", "Error removing view: " + e.getMessage());
            }
        }
    }
}
