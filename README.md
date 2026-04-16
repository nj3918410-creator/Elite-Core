# 🔐 Hotmail Code Extractor - Overlay Supported

## 📋 প্রজেক্ট সারমর্ম

এটি একটি **Android অ্যাপ্লিকেশন** যা Hotmail থেকে verification কোড এক্সট্র্যাক্ট করতে পারে এবং **সব অ্যাপ্লিকেশনের উপর overlay হিসেবে কাজ করে**।

### মূল বৈশিষ্ট্য:
- ✅ 6-digit verification code এক্সট্র্যাকশন
- ✅ Overlay/Floating Window সাপোর্ট (সব অ্যাপের উপরে কাজ করে)
- ✅ ড্র্যাগযোগ্য floating button
- ✅ One-tap code কপি
- ✅ Clipboard ইন্টিগ্রেশন
- ✅ টেস্ট কোড জেনারেশন
- ✅ Beautiful UI design

---

## 📦 ফাইল স্ট্রাকচার

```
project/
├── HotmailCodeExtractor.html          # Web ভার্সন (স্ট্যান্ডঅ্যালোন)
├── AndroidManifest.xml                 # App permissions এবং components
├── MainActivity.java                   # Main UI Activity
├── HotmailOverlayService.java         # Overlay সার্ভিস (সব অ্যাপের উপরে)
├── AccessibilityService.java          # Accessibility সার্ভিস
└── README.md                          # এই ফাইল

```

---

## 🚀 ইনস্টলেশন এবং সেটআপ

### প্রয়োজনীয় সফটওয়্যার:
- Android Studio 4.1+
- Android SDK 21 (Minimum)
- Android SDK 33 (Target)
- Java JDK 11+

### স্টেপ 1: প্রজেক্ট তৈরি করুন

```bash
# Android Studio খুলুন
# File → New → New Android Project
# প্রজেক্ট নাম: HotmailCodeExtractor
# Package name: com.hotmail.codeextractor
# Minimum API level: 21
# Target API level: 33
```

### স্টেপ 2: ফাইলগুলি কপি করুন

```
src/main/java/com/hotmail/codeextractor/
├── MainActivity.java
└── HotmailOverlayService.java

src/main/AndroidManifest.xml (প্রদত্ত এক্সএমএল দিয়ে রিপ্লেস করুন)

src/main/res/layout/activity_main.xml (নীচে দেখুন)
```

### স্টেপ 3: Layout XML তৈরি করুন

**res/layout/activity_main.xml:**

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:padding="16dp"
    android:background="@color/white">

    <LinearLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:orientation="vertical"
        android:padding="16dp"
        android:background="@drawable/header_background"
        android:gravity="center">

        <TextView
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:text="🔐 Hotmail Code Extractor"
            android:textSize="24sp"
            android:textColor="@color/white"
            android:textStyle="bold" />

        <TextView
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:text="Extract verification codes from Hotmail data"
            android:textSize="12sp"
            android:textColor="@color/white"
            android:layout_marginTop="8dp" />
    </LinearLayout>

    <ScrollView
        android:layout_width="match_parent"
        android:layout_height="0dp"
        android:layout_weight="1"
        android:layout_marginTop="16dp">

        <LinearLayout
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:orientation="vertical">

            <!-- Email Input -->
            <TextView
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:text="Email Address"
                android:textStyle="bold"
                android:textSize="12sp"
                android:layout_marginBottom="4dp" />

            <EditText
                android:id="@+id/emailInput"
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:hint="user@hotmail.com"
                android:inputType="text"
                android:padding="12dp"
                android:background="@drawable/input_background"
                android:layout_marginBottom="16dp" />

            <!-- Data Input -->
            <TextView
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:text="Paste Hotmail Data"
                android:textStyle="bold"
                android:textSize="12sp"
                android:layout_marginBottom="4dp" />

            <EditText
                android:id="@+id/dataInput"
                android:layout_width="match_parent"
                android:layout_height="150dp"
                android:hint="Paste extracted data here"
                android:inputType="text"
                android:padding="12dp"
                android:background="@drawable/input_background"
                android:gravity="top"
                android:layout_marginBottom="16dp" />

            <!-- Buttons -->
            <LinearLayout
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:orientation="horizontal"
                android:spacing="8dp">

                <Button
                    android:id="@+id/extractBtn"
                    android:layout_width="0dp"
                    android:layout_height="48dp"
                    android:layout_weight="1"
                    android:text="Extract Code"
                    android:textSize="12sp"
                    android:textColor="@color/white"
                    android:background="@drawable/button_primary" />

                <Button
                    android:id="@+id/clearBtn"
                    android:layout_width="0dp"
                    android:layout_height="48dp"
                    android:layout_weight="1"
                    android:text="Clear"
                    android:textSize="12sp"
                    android:textColor="@color/primary"
                    android:background="@drawable/button_secondary"
                    android:layout_marginStart="8dp" />
            </LinearLayout>

            <Button
                android:id="@+id/generateBtn"
                android:layout_width="match_parent"
                android:layout_height="48dp"
                android:text="🎲 Generate Test Code"
                android:textSize="12sp"
                android:textColor="@color/white"
                android:background="@drawable/button_accent"
                android:layout_marginTop="8dp"
                android:layout_marginBottom="16dp" />

            <!-- Result Display -->
            <TextView
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:text="Verification Code"
                android:textStyle="bold"
                android:textSize="12sp"
                android:layout_marginBottom="4dp" />

            <TextView
                android:id="@+id/resultText"
                android:layout_width="match_parent"
                android:layout_height="80dp"
                android:text="Extracted code will appear here"
                android:textSize="18sp"
                android:textColor="@color/text_light"
                android:padding="16dp"
                android:background="@drawable/result_background"
                android:gravity="center"
                android:textStyle="bold"
                android:layout_marginBottom="16dp" />

            <!-- Copy Button -->
            <Button
                android:id="@+id/copyBtn"
                android:layout_width="match_parent"
                android:layout_height="48dp"
                android:text="📋 Copy Code"
                android:textSize="12sp"
                android:textColor="@color/white"
                android:background="@drawable/button_success" />
        </LinearLayout>
    </ScrollView>
</LinearLayout>
```

### স্টেপ 4: Colors এবং Drawables তৈরি করুন

**res/values/colors.xml:**

```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <color name="primary">#0078d4</color>
    <color name="primary_dark">#005a9e</color>
    <color name="accent">#ff6b35</color>
    <color name="success">#10b981</color>
    <color name="error">#ef4444</color>
    <color name="white">#ffffff</color>
    <color name="light_bg">#f6f8fa</color>
    <color name="text_dark">#24292e</color>
    <color name="text_light">#57606a</color>
</resources>
```

### স্টেপ 5: বিল্ড করুন এবং রান করুন

```bash
# Android Studio এ
Build → Build Bundle(s)/APK(s) → Build APK(s)

# অথবা কমান্ড লাইন থেকে:
./gradlew assembleDebug

# ইনস্টল করতে:
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

---

## 🎯 ফিচার ডিটেইলস

### 1. **Main Activity (UI)**
- Email ইনপুট ফিল্ড
- Data পেস্ট করার এরিয়া
- Extract, Clear, Generate, Copy বাটন
- Result display

### 2. **Overlay Service**
- **Floating Button**: স্ক্রিনের যেকোনো জায়গায় রাখা যায়
- **Draggable**: আপনার পছন্দের স্থানে মুভ করা যায়
- **Tap to Expand**: বাটন ক্লিক করলে পূর্ণ ইন্টারফেস খুলে যায়
- **Works on All Apps**: গেমস, সোশ্যাল মিডিয়া, ব্যাংকিং অ্যাপ - সব জায়গায় কাজ করে

### 3. **Code Extraction Patterns** (4-8 সংখ্যা সাপোর্ট)
```
✅ সমর্থিত ফরম্যাটসমূহ:
- 12345 to 12345678 (4-8 সংখ্যা)
- code=123456 / code: 12345
- verification=123456 / verification: 1234567
- otp=12345 / token: 123456
- pin: 1234567 / pass: 12345678
- pipe-separated: email|pass|token|12345|id
- comma-separated: email,pass,token,123456,id
- মাল্টিলাইন JSON/Text ডেটা

📝 বিস্তারিত: SUPPORTED_FORMATS.md দেখুন
```

---

## 📱 পারমিশন এক্সপ্লেনেশন

| পারমিশন | উদ্দেশ্য |
|---------|----------|
| `SYSTEM_ALERT_WINDOW` | অন্যান্য অ্যাপের উপর overlay অনুমতি |
| `INTERNET` | ডেটা সিঙ্ক এবং আপডেট |
| `READ_CLIPBOARD` | ক্লিপবোর্ড থেকে কোড পড়া |
| `WRITE_EXTERNAL_STORAGE` | লগ এবং ডেটা সংরক্ষণ |

---

## 🔐 নিরাপত্তা নোট

⚠️ **এটি শিক্ষামূলক উদ্দেশ্যে তৈরি**। উৎপাদন পরিবেশে ব্যবহারের জন্য:

```java
// ডেটা এনক্রিপ্ট করুন
String encrypted = encryptData(code);
preferences.edit().putString("code", encrypted).apply();

// HTTPS ব্যবহার করুন
// Sensitive data শেয়ার করবেন না
```

---

## 🧪 টেস্টিং

### ইউনিট টেস্ট:
```java
@Test
public void testCodeExtraction() {
    String data = "email|pass|token|123456|id";
    String code = parseCode(data);
    assertEquals("123456", code);
}
```

### ম্যানুয়াল টেস্টিং চেকলিস্ট:
- [ ] অ্যাপ লঞ্চ হয়
- [ ] ওভারলে বাটন দৃশ্যমান
- [ ] ড্র্যাগ করা যায়
- [ ] Expand/Collapse কাজ করে
- [ ] কোড এক্সট্র্যাকশন কাজ করে
- [ ] ক্লিপবোর্ড কপি কাজ করে
- [ ] সব অ্যাপের উপরে দেখা যায়

---

## 📊 API ইন্টিগ্রেশন (অপশনাল)

ক্লাউডে ডেটা সিঙ্ক করতে:

```java
// Firebase Realtime Database
DatabaseReference ref = FirebaseDatabase.getInstance().getReference("codes");
ref.push().setValue(new Code(email, timestamp, code));

// REST API
OkHttpClient client = new OkHttpClient();
RequestBody body = RequestBody.create(json, MediaType.get("application/json"));
Request request = new Request.Builder().url("your-api-endpoint").post(body).build();
```

---

## 🎨 UI কাস্টমাইজেশন

### রঙ পরিবর্তন:
**res/values/colors.xml** এ যেকোনো রঙ পরিবর্তন করুন।

### ফন্ট পরিবর্তন:
```xml
<EditText
    android:fontFamily="@font/custom_font"
    ... />
```

### থিম পরিবর্তন:
```xml
<!-- res/values-night/colors.xml -->
<!-- Dark theme colors -->
```

---

## 🐛 Troubleshooting

### সমস্যা: Overlay দৃশ্যমান নয়
**সমাধান:**
```
Settings → Apps → Permission → Appear on top
অ্যাপের জন্য পারমিশন enable করুন
```

### সমস্যা: কোড এক্সট্র্যাকশন কাজ করছে না
**সমাধান:**
- ডেটা ফরম্যাট চেক করুন
- Generate Test Code ব্যবহার করুন
- Logcat দেখুন: `adb logcat | grep HotmailOverlay`

### সমস্যা: অ্যাপ ক্র্যাশ হচ্ছে
**সমাধান:**
```bash
adb logcat > crash_log.txt
# এরর মেসেজ দেখুন এবং ফিক্স করুন
```

---

## 📈 ভবিষ্যত উন্নতি

- [ ] OCR ক্ষমতা যোগ করুন (স্ক্রিনশট থেকে কোড পড়তে)
- [ ] Multi-language সাপোর্ট
- [ ] ক্লাউড সিঙ্ক
- [ ] Widget সাপোর্ট
- [ ] Biometric সিকিউরিটি
- [ ] Auto-fill ইন্টিগ্রেশন

---

## 📝 লাইসেন্স

এডুকেশনাল পারপাস অনলি

---

## 📞 সাপোর্ট

কোনো সমস্যা হলে:
1. Logcat চেক করুন
2. AndroidManifest.xml ভেরিফাই করুন
3. পারমিশন এনেবল করেছেন কিনা চেক করুন
4. স্টুডিও ক্লিন/রিবিল্ড করুন

---

## ⭐ হাইলাইটস

```
✨ এক্সক্লুসিভ ফিচারস:
- সব অ্যাপের উপর overlay
- ড্র্যাগেবল floating window
- Beautiful modern UI
- Fast code extraction
- One-tap copy
- Dark mode ready
- Zero dependencies (নো থার্ড পার্টি লাইব্রেরি প্রয়োজন)
```

---

**Created with ❤️ for Hotmail Verification**
