# Hadith IND — কারী নির্বাচন আপডেট

এই আপডেটে Settings-এর বিদ্যমান Default Reciter কার্ডে একটি dropdown যুক্ত করা হয়েছে। নতুন পেজ বা নতুন navigation যোগ করা হয়নি।

## যুক্ত কারী ও EveryAyah ফোল্ডার
- Mishary Rashid Alafasy — `Alafasy_128kbps` (ডিফল্ট)
- Abdurrahmaan As-Sudais — `Abdurrahmaan_As-Sudais_192kbps`
- Maher Al Muaiqly — `MaherAlMuaiqly128kbps`
- Abdul Basit Murattal — `Abdul_Basit_Murattal_192kbps`
- Hani Rifai — `Hani_Rifai_192kbps`

## কোড পরিবর্তন
- নির্বাচিত কারী SharedPreferences-এ সংরক্ষিত হয়।
- Quran screen, Surah detail, Home quick-play এবং পরবর্তী আয়াতের autoplay নির্বাচিত কারীর URL ব্যবহার করে।
- Mini audio player-এও নির্বাচিত কারীর নাম দেখানো হয়।
- URL ফরম্যাট: `https://everyayah.com/data/{reciter-folder}/{SSS}{AAA}.mp3`

## গুরুত্বপূর্ণ
- এটি প্রথম পর্যায়ের source-code পরিবর্তন। এই পরিবেশে Android SDK/Gradle executable না থাকায় APK build ও device playback পরীক্ষা করা যায়নি।
- EveryAyah-এর ফাইল-তালিকায় কারীদের ডিরেক্টরি আছে; তবুও প্রকাশের আগে সব ৬,২৩৬+ আয়াতের অডিও availability, attribution এবং ব্যবহারের শর্ত যাচাই করতে হবে।
- ZIP-এ ব্যক্তিগত signing keystore ও আগের APK অন্তর্ভুক্ত করা হয়নি। মূল keystore নিরাপদে আলাদা রাখুন; কাউকে পাঠাবেন না।
