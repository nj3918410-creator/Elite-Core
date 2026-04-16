# 📋 সাপোর্টেড কোড ফরম্যাটস

এই অ্যাপ **4-8 সংখ্যার যেকোনো Hotmail/Outlook verification কোড** এক্সট্র্যাক্ট করতে পারে।

---

## ✅ সব ধরনের কোড ধরা যায়

| ফরম্যাট | উদাহরণ | সাপোর্টেড |
|---------|--------|-----------|
| **5-digit** | `12345` | ✓ |
| **6-digit** | `123456` | ✓ |
| **7-digit** | `1234567` | ✓ |
| **8-digit** | `12345678` | ✓ |

---

## 🔍 Detection Patterns (সনাক্তকরণ প্যাটার্ন)

অ্যাপ এই প্যাটার্নগুলিতে কোড খোঁজে:

### Pattern 1: `code=` or `code:`
```
✓ code=12345
✓ code: 123456
✓ code = 1234567
✓ Code=12345678
```

### Pattern 2: `verification=` or `verification:`
```
✓ verification=12345
✓ verification: 123456
✓ Verification=1234567
✓ VERIFICATION = 12345678
```

### Pattern 3: `otp=`, `token=`, `pin=`, `pass=`
```
✓ otp=12345
✓ token:123456
✓ pin = 1234567
✓ pass: 12345678
✓ passwd=12345
```

### Pattern 4: Standalone কোড (শব্দের সীমানায়)
```
✓ 12345 (আলাদা)
✓ 123456 (মাঝে)
✓ 1234567 (শেষে)
✓ 12345678 (যেকোনো জায়গায়)
```

### Pattern 5: Pipe/Comma/Semicolon সেপারেটেড ডেটা
```
✓ user@hotmail.com|password123|token_abc|12345|id_123
✓ email,pass,token,123456,id
✓ user; pass; 1234567
✓ email:pass:token:12345678:id
```

---

## 📝 রিয়েল-ওয়ার্ল্ড উদাহরণ

### উদাহরণ ১: সরল 5-digit কোড
```
পেস্ট করুন:
12345

ফলাফল: 12345 ✓
```

### উদাহরণ ২: Labeled কোড
```
পেস্ট করুন:
verification_code: 123456

ফলাফল: 123456 ✓
```

### উদাহরণ ৩: JSON ডেটা
```
পেস্ট করুন:
{
  "email": "user@hotmail.com",
  "otp": 1234567,
  "timestamp": "2024-04-15"
}

ফলাফল: 1234567 ✓
```

### উদাহরণ ৪: Pipe-separated ডেটা
```
পেস্ট করুন:
user@hotmail.com|SecurePass123|oauth_token_xyz|12345|account_id

ফলাফল: 12345 ✓
```

### উদাহরণ ৫: মাল্টিলাইন ডেটা
```
পেস্ট করুন:
Email: user@hotmail.com
Password: pass123
Token: token_abc
Verification Code: 123456
Account ID: acc_123

ফলাফল: 123456 ✓
```

### উদাহরণ ৬: ৭-digit কোড (Microsoft নতুন ফরম্যাট)
```
পেস্ট করুন:
code: 1234567

ফলাফল: 1234567 ✓
```

### উদাহরণ ৭: ৮-digit কোড
```
পেস্ট করুন:
authentication_code=12345678

ফলাফল: 12345678 ✓
```

---

## ❌ অসাপোর্টেড ফরম্যাট (কিন্তু কাজ করতে পারে)

| ফরম্যাট | উদাহরণ | সমাধান |
|---------|--------|--------|
| **শুধু অক্ষর** | `ABCDEF` | শুধু সংখ্যা সাপোর্ট করি |
| **3-digit কোড** | `123` | ৪+ সংখ্যা প্রয়োজন |
| **মিশ্র** | `ABC123` | শুধু সংখ্যা এক্সট্র্যাক্ট করি |

---

## 🧪 টেস্ট করুন

### স্বয়ংক্রিয় টেস্ট
```
"Generate Test Code" বাটন ক্লিক করুন
→ র্যান্ডম 5-8 সংখ্যার কোড তৈরি হবে
```

### ম্যানুয়াল টেস্ট
```
এই ডেটা পেস্ট করুন:
code: 54321

এক্সপেক্টেড: 54321 ✓
```

---

## ⚡ দ্রুত রেফারেন্স

**সবচেয়ে সাধারণ ফরম্যাটস:**
```
1. code=123456
2. verification=123456
3. 123456 (আলাদা সংখ্যা)
4. email|pass|token|123456|id
5. otp: 123456
```

---

## 🔧 Advanced Patterns

যদি আপনার কোড এই ফরম্যাটে থাকে তাহলে কাজ করবে:

```regex
// Pattern 1: Labeled
code[=:\s]+(4-8 digits)
verification[=:\s]+(4-8 digits)
otp[=:\s]+(4-8 digits)
token[=:\s]+(4-8 digits)
pin[=:\s]+(4-8 digits)
pass[=:\s]+(4-8 digits)

// Pattern 2: Standalone
\b(4-8 digits)\b

// Pattern 3: Delimited
(email|pass|other|4-8 digits|other)
```

---

## 📱 রিয়েল Hotmail/Outlook স্ক্রিনশট

### Screen 1: ইমেইল ভেরিফিকেশন
```
"আপনার যাচাইকরণ কোড: 123456"
↓
Paste করুন "123456"
↓
Extract → 123456 ✓
```

### Screen 2: Account Recovery
```
"Your recovery code: 1234567"
↓
Paste করুন "1234567"
↓
Extract → 1234567 ✓
```

### Screen 3: Sign-in Verification
```
"Enter your verification code: 12345"
↓
Paste করুন "12345"
↓
Extract → 12345 ✓
```

---

## 🎯 সমস্যা সমাধান

**প্রশ্ন: কোড ডিটেক্ট হচ্ছে না?**

**সমাধান:**
1. ডেটা কপি-পেস্ট করেছেন কিনা চেক করুন
2. সংখ্যা ৪+ অক্ষর হওয়া উচিত
3. "Generate Test Code" দিয়ে টেস্ট করুন
4. Logcat চেক করুন (Android): `adb logcat | grep HotmailOverlay`

---

## 💡 টিপস

✓ সবচেয়ে সাধারণ: **standalone সংখ্যা** (যেমন `123456`)
✓ দ্বিতীয় সাধারণ: **`code=` বা `verification=` labeled**
✓ তৃতীয় সাধারণ: **pipe-separated ডেটা**

---

## 📞 এক্সটেনশন

কাস্টম ফরম্যাট যোগ করতে:

**MainActivity.java এ:**
```java
// Pattern 7 যোগ করুন (আপনার কাস্টম ফরম্যাটের জন্য)
java.util.regex.Pattern pattern7 = 
    java.util.regex.Pattern.compile("custom_pattern[=:\\s]+(\\d{4,8})");
java.util.regex.Matcher matcher7 = pattern7.matcher(data);
if (matcher7.find()) {
    return matcher7.group(1);
}
```

---

## ✨ সাপোর্টেড এ সব

| প্রোডাক্ট | সাপোর্ট |
|----------|---------|
| Hotmail | ✓ |
| Outlook | ✓ |
| Live.com | ✓ |
| Microsoft 365 | ✓ |
| Azure AD | ✓ |
| Custom OTP | ✓ |

---

**সর্বশেষ আপডেট:** April 2024
**Version:** 2.0 (4-8 digit support)
