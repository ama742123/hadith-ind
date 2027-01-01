# Hadith IND — কনটেন্ট উৎস ও পরবর্তী কাজ

## নির্ধারিত কুরআন অনুবাদ
- পছন্দের উৎস: Bayaan Foundation — Rawai Al-Bayan (বাংলা)।
- Quran Foundation Content API-এর resource catalogue-এ Bangla `Rawai Al-bayan` resource ID `162` হিসেবে তালিকাভুক্ত।
- API দিয়ে ডেটা আনার আগে API Developer Terms, অনুবাদের নিজস্ব copyright/redistribution শর্ত এবং offline cache/download অনুমতি যাচাই করতে হবে। API বিনামূল্যে হওয়া মানে অনুবাদটি unrestricted redistribution-এর জন্য উন্মুক্ত—এমন নয়।
- অনুবাদ অপরিবর্তিত রাখতে হবে এবং অ্যাপের About/Credits অংশে Quran Foundation ও অনুবাদ/প্রকাশকের পরিচয় দিতে হবে, প্রযোজ্য শর্ত অনুযায়ী।

## বর্তমান কোডে ইতিমধ্যে থাকা Reading Mode
- কুরআন: Arabic + Bengali, Arabic Only, Arabic + English, Word by Word মোডের UI আছে।
- কুরআন: আরবি/অনুবাদের ফন্ট সাইজ ও Light/Dark/Sepia থিমের নিয়ন্ত্রণ আছে।
- ইসলামিক বই: BookReaderScreen-এ বাংলা পাঠ, ফন্ট সাইজ ও ইংরেজি সারাংশ দেখানোর নিয়ন্ত্রণ আছে।
- এই আপডেটে Quran reading mode, theme, font size ও app language SharedPreferences-এ সংরক্ষণ করা হয়েছে, যাতে অ্যাপ পুনরায় খুললেও সেটিংস থাকে।
- হাদিসের জন্য একই রকম পূর্ণাঙ্গ reading controls এখনো আলাদা করে যাচাই/যুক্ত করতে হবে।

## এই আপডেটের পরবর্তী বাধ্যতামূলক কাজ
1. Quran Foundation API থেকে Rawai Al-Bayan resource `162`-এর সম্পূর্ণ 114 সূরার ডেটা নিয়ে staging-এ যাচাই।
2. Arabic text, ayah count, ayah numbering ও বাংলা অনুবাদ cross-check; placeholder ayah সরিয়ে ফেলা।
3. API attribution, translation rights ও offline cache permission লিখিতভাবে যাচাই।
4. Hadith data source, collection mapping, Arabic/Bengali translation provenance ও grading authority যাচাই; synthetic fallback hadith সরানো।
5. Reading controls Hadith detail ও Book reader-এ সামঞ্জস্যপূর্ণভাবে যোগ করা, UI redesign ছাড়া।
6. Download manager, local database, checksum, pause/resume এবং offline playback পরে যুক্ত করা।

## Build/QA নোট
- এই সোর্স আপডেটে Android APK build বা বাস্তব ডিভাইসে playback পরীক্ষা করা হয়নি।
- আপলোড করা মূল ZIP-এ signing key ও APK ছিল; এই cloud-ready ZIP-এ ব্যক্তিগত signing key, APK ও `.idsig` রাখা হয়নি। নিজের signing key নিরাপদে আলাদা রাখুন।
- মূল ZIP-এ Gradle wrapper scripts/JAR অনুপস্থিত ছিল; Codespaces/CI-তে build-এর আগে Gradle wrapper পুনরুদ্ধার বা Gradle installation configure করতে হবে।
