# ⚡ Quick Start Guide - Hotmail Code Extractor

## 📱 ৫ মিনিটে শুরু করুন!

### পদ্ধতি ১: ওয়েব ভার্সন (সবচেয়ে দ্রুত)

**HotmailCodeExtractor.html ফাইল কোনো ব্রাউজারে খুলুন:**

```bash
# অথবা এই লিংক কপি করে খুলুন:
file:///path/to/HotmailCodeExtractor.html
```

✅ তাৎক্ষণিক ফলাফল - কোনো ইনস্টলেশন প্রয়োজন নেই!

---

## 📱 পদ্ধতি ২: Android অ্যাপ (Overlay সাপোর্টেড)

### প্রয়োজনীয় জিনিস:
- Android Studio (ডাউনলোড: https://developer.android.com/studio)
- Android SDK API 21+
- একটি Android ডিভাইস বা এমুলেটর

### ধাপ 1️⃣: প্রজেক্ট তৈরি করুন

```
Android Studio খুলুন → File → New → New Android Project
```

**প্রজেক্ট সেটিংস:**
```
Name: HotmailCodeExtractor
Package: com.hotmail.codeextractor
API Level: 21
Language: Java
```

### ধাপ 2️⃣: ফাইলগুলি যোগ করুন

**ফোল্ডার স্ট্রাকচার:**
```
app/src/main/
├── java/com/hotmail/codeextractor/
│   ├── MainActivity.java
│   └── HotmailOverlayService.java
├── res/
│   ├── layout/
│   │   └── activity_main.xml
│   └── values/
│       └── colors.xml
└── AndroidManifest.xml
```

**প্রথমে এই ফোল্ডার তৈরি করুন:**
```bash
mkdir -p app/src/main/java/com/hotmail/codeextractor
```

**তারপর ফাইল যোগ করুন:**
```bash
# ফাইলগুলি কপি করুন:
cp MainActivity.java app/src/main/java/com/hotmail/codeextractor/
cp HotmailOverlayService.java app/src/main/java/com/hotmail/codeextractor/
cp AndroidManifest.xml app/src/main/
```

### ধাপ 3️⃣: Build & Run

**Android Studio এ:**
```
Build → Build Bundle(s)/APK(s) → Build APK(s)
```

**অথবা টার্মিনালে:**
```bash
./gradlew assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

### ধাপ 4️⃣: অ্যাপ চালান

1. ডিভাইসে অ্যাপ খুলুন
2. **"Overlay Permission Required"** দেখলে **"Grant"** ক্লিক করুন
3. Settings → Apps → Permission → Appear on top থেকে সক্ষম করুন

---

## 🔐 ব্যবহার করার নিয়ম

### ধাপ 1: ডেটা প্রস্তুত করুন

Hotmail/Outlook থেকে ডেটা এক্সপোর্ট করুন:
```
email|password|token|verification_code|account_id
```

### ধাপ 2: পেস্ট করুন

অ্যাপে **"Paste Hotmail Data"** বক্সে পেস্ট করুন।

### ধাপ 3: এক্সট্রাক্ট করুন

**"Extract Code"** বাটন ক্লিক করুন → কোড স্বয়ংক্রিয়ভাবে এক্সট্র্যাক্ট হবে।

### ধাপ 4: কপি করুন

**"Copy Code"** বাটন দিয়ে ক্লিপবোর্ডে কপি করুন।

---

## 🎯 Overlay কীভাবে কাজ করে

```
┌─────────────────────────────────────┐
│  আপনার অন্যান্য অ্যাপ              │
│  (হোয়াটসঅ্যাপ, ব্রাউজার, ইত্যাদি) │
│                              ┌──────┐
│                              │  🔐  │ ← Floating Button
│                              └──────┘
└─────────────────────────────────────┘

বাটন ক্লিক করুন → খুলবে সম্পূর্ণ ইন্টারফেস
এবং সব কিছু ডানার মতো ড্র্যাগ করতে পারবেন!
```

### Floating Button কন্ট্রোল:
- **সিঙ্গেল ট্যাপ**: ইন্টারফেস খুলুন/বন্ধ করুন
- **ড্র্যাগ**: যেকোনো জায়গায় সরান

---

## 🧪 টেস্ট করার উপায়

### বিনা ডেটায় টেস্ট করুন:

```
1. "Generate Test Code" বাটন ক্লিক করুন
2. র্যান্ডম 6-digit কোড তৈরি হবে
3. "Copy Code" দিয়ে কপি করুন
```

### বাস্তব ডেটা দিয়ে:

```
টেস্ট ডেটা ফরম্যাট:
user@hotmail.com|password123|token_abc|123456|id_123

কোড এক্সট্র্যাক্ট হবে: 123456
```

---

## ⚙️ কাস্টমাইজেশন

### থিম পরিবর্তন করুন

**res/values/colors.xml এ:**
```xml
<color name="primary">#0078d4</color>  ← প্রাথমিক রঙ
<color name="accent">#ff6b35</color>   ← হাইলাইট রঙ
<color name="success">#10b981</color>  ← সফলতার রঙ
```

### ফন্ট সাইজ পরিবর্তন:

```java
// MainActivity.java এ
resultText.setTextSize(18);  // ২৪ করলে বড় দেখাবে
```

---

## 🐛 সাধারণ সমস্যা এবং সমাধান

### ❌ Overlay দেখা যাচ্ছে না

**সমাধান:**
```
Settings → Apps → HotmailCodeExtractor → Permissions
→ "Appear on top" enable করুন
```

### ❌ কোড এক্সট্র্যাক্ট হচ্ছে না

**সমাধান:**
```
1. ডেটা ফরম্যাট চেক করুন
2. "Generate Test Code" দিয়ে টেস্ট করুন
3. ডেটাতে ৬-ডিজিট সংখ্যা আছে কিনা দেখুন
```

### ❌ অ্যাপ ক্র্যাশ হচ্ছে

**সমাধান:**
```bash
# Logcat দেখুন:
adb logcat | grep HotmailOverlay

# Clean rebuild করুন:
./gradlew clean
./gradlew assembleDebug
```

### ❌ Clipboard কপি কাজ করছে না

**সমাধান:**
```
Permissions → CLIPBOARD_READ enable করুন
OR ম্যানুয়ালি কপি করুন (দীর্ঘ প্রেস)
```

---

## 📊 কোড এক্সট্র্যাকশন প্যাটার্নস

অ্যাপ এই সব ফরম্যাট সাপোর্ট করে:

```
✅ 123456 (শুধু সংখ্যা)
✅ code=123456
✅ verification=123456
✅ verification: 123456
✅ email|pass|token|123456|id (pipe-separated)
✅ email,pass,token,123456,id (comma-separated)
```

---

## 🚀 অ্যাডভান্সড সেটিংস

### Android Studio SDK সেটআপ

```
Tools → SDK Manager → Install:
- API Level 21 (Android 5.0)
- API Level 33 (Android 13)
- Build Tools
- Emulator
```

### Gradle Build File (app/build.gradle)

প্রয়োজনীয় লাইনগুলি যোগ করুন:

```gradle
android {
    compileSdkVersion 33
    defaultConfig {
        minSdkVersion 21
        targetSdkVersion 33
    }
    compileOptions {
        sourceCompatibility JavaVersion.VERSION_11
        targetCompatibility JavaVersion.VERSION_11
    }
}

dependencies {
    implementation 'androidx.appcompat:appcompat:1.5.1'
}
```

---

## 📚 ডকুমেন্টেশন ফাইলসমূহ

এই প্যাকেজে অন্তর্ভুক্ত:

| ফাইল | বর্ণনা |
|------|--------|
| `HotmailCodeExtractor.html` | Standalone ওয়েব ভার্সন |
| `MainActivity.java` | Main UI Activity |
| `HotmailOverlayService.java` | Overlay floating service |
| `AndroidManifest.xml` | App config & permissions |
| `README.md` | সম্পূর্ণ ডকুমেন্টেশন |
| `QUICKSTART.md` | এই ফাইল |

---

## 🎓 শেখার সম্পদ

প্রয়োজনীয় সম্পদসমূহ:

- [Android Developer Guide](https://developer.android.com/guide)
- [Overlay Services](https://developer.android.com/training/system-ui/system-windows)
- [Permissions Guide](https://developer.android.com/training/permissions)

---

## ✅ চেকলিস্ট

নিশ্চিত করুন যে:

- [ ] Android Studio ইনস্টল করেছেন
- [ ] Android SDK 21+ ইনস্টল করেছেন
- [ ] প্রজেক্ট তৈরি করেছেন
- [ ] ফাইলগুলি সঠিক ফোল্ডারে রেখেছেন
- [ ] AndroidManifest.xml সঠিক
- [ ] Build এবং Run করেছেন
- [ ] Overlay permission দিয়েছেন
- [ ] Test কোড দিয়ে চেক করেছেন

---

## 💡 টিপস এবং ট্রিকস

```javascript
// Keyboard Shortcuts (Web version):
Ctrl+Enter   → Extract Code
Ctrl+Shift+C → Copy Code

// Android App:
Long Press Button → Full Menu
Double Tap → Auto-Expand
Drag While Expanded → Move Window
```

---

## 🔗 লিঙ্কগুলি

- 📖 [Full Documentation](README.md)
- 🎨 [Source Code](https://github.com/your-repo)
- 📱 [Android Developer Site](https://developer.android.com)

---

## 🎉 সাফল্য!

এখন আপনি প্রস্তুত! অ্যাপ রান করুন এবং উপভোগ করুন।

```
┌──────────────────────────────┐
│  🎊 Ready to Extract Codes! 🎊  │
│                              │
│  ✅ App Installed           │
│  ✅ Permissions Granted     │
│  ✅ Overlay Working         │
│  ✅ Ready to Use            │
└──────────────────────────────┘
```

**কোনো সমস্যা? README.md দেখুন অথবা Logcat চেক করুন।**

---

*Version 1.0 | Educational Purpose Only*
