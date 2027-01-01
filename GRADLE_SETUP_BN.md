# Gradle সেটআপ (বাংলা)

এই সোর্স এক্সপোর্টে `gradle-wrapper.jar` এবং প্রচলিত Wrapper launcher script ছিল না। তাই `gradlew` ও `gradlew.bat` নামে ছোট bootstrap script যোগ করা হয়েছে। এগুলো `gradle/wrapper/gradle-wrapper.properties`-এ নির্ধারিত Gradle সংস্করণ (বর্তমানে 9.3.1) ডাউনলোড করে চালায়।

## GitHub Codespaces (Linux)
প্রজেক্টের root folder-এ চালান:

```bash
chmod +x gradlew
./gradlew --version
./gradlew :app:assembleDebug
```

প্রথমবার চালানোর সময় ইন্টারনেট লাগবে; Gradle distribution ডাউনলোড হবে। Android SDK ও প্রয়োজনীয় SDK platform ইনস্টল/উপলভ্য থাকতে হবে।

## গুরুত্বপূর্ণ
- এটি অফিসিয়াল Gradle Wrapper JAR-সহ প্যাকেজ নয়; নেটওয়ার্কে Gradle distribution bootstrap করে।
- এই পরিবেশে নেটওয়ার্ক/DNS বন্ধ থাকায় এখানে Gradle distribution ডাউনলোড করে APK build যাচাই করা সম্ভব হয়নি।
- `gradle-wrapper.jar` বানানো বা ভুয়া JAR যোগ করা হয়নি।
- Release signing key বা পাসওয়ার্ড ZIP-এ অন্তর্ভুক্ত নয়।
