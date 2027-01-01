package com.example.data.datasource

import com.example.data.model.DuaItem

object DuaData {

    val categories = listOf(
        "সকল দো'আ",
        "সকাল ও সন্ধ্যার যিকর",
        "কুরআনিক দো'আ (রাব্বানা)",
        "সালাত ও তাহাজ্জুদ",
        "দৈনন্দিন জীবনের দো'আ",
        "রোগমুক্তি ও বিপদাপদ",
        "ক্ষমা ও তওবা"
    )

    val duas: List<DuaItem> = listOf(
        DuaItem(
            id = "sayyidul_istighfar",
            category = "সকাল ও সন্ধ্যার যিকর",
            titleBengali = "সাইয়্যিদুল ইস্তিগফার (শ্রেষ্ঠ ক্ষমা প্রার্থনার দো'আ)",
            titleEnglish = "Sayyidul Istighfar (The Master Supplication for Forgiveness)",
            arabicText = "اللَّهُمَّ أَنْتَ رَبِّي لاَ إِلَهَ إِلاَّ أَنْتَ، خَلَقْتَنِي وَأَنَا عَبْدُكَ، وَأَنَا عَلَى عَهْدِكَ وَوَعْدِكَ مَا اسْتَطَعْتُ، أَعُوذُ بِكَ مِنْ شَرِّ مَا صَنَعْتُ، أَبُوءُ لَكَ بِنِعْمَتِكَ عَلَيَّ، وَأَبُوءُ بِذَنْبِي فَاغْفِرْ لِي، فَإِنَّهُ لاَ يَغْفِرُ الذُّنُوبَ إِلاَّ أَنْتَ.",
            transliteration = "আল্লাহুম্মা আনতা রব্বী লা ইলাহা ইল্লা আনতা, খালাক্বতানী ওয়া আনা 'আবদুকা, ওয়া আনা 'আলা 'আহদিকা ওয়া ওয়া'দিকা মাসতাত্বা'তু, আ'উযু বিকা মিন শাররি মা সনা'তু, আবূউ লাকা বিনি'মাতিকা 'আলাইয়্যা, ওয়া আবূউ বিযানবী ফাগফিরলী, ফাইন্নাহূ লা ইয়াগফিরুয যুনূবা ইল্লা আনতা।",
            bengaliMeaning = "হে আল্লাহ! আপনিই আমার প্রতিপালক। আপনি ব্যতীত সত্য কোনো উপাস্য নেই। আপনি আমাকে সৃষ্টি করেছেন এবং আমি আপনার বান্দা। আমি আমার সাধ্যানুযায়ী আপনার প্রতিশ্রুতি ও অঙ্গীকারের ওপর প্রতিষ্ঠিত আছি। আমি আমার কৃতকর্মের অনিষ্ট থেকে আপনার আশ্রয় চাই। আমার ওপর আপনার যে নিয়ামত রয়েছে তা আমি স্বীকার করছি এবং আমার অপরাধও স্বীকার করছি। অতএব আমাকে ক্ষমা করে দিন; কারণ আপনি ছাড়া গুনাহ ক্ষমা করার আর কেউ নেই।",
            englishMeaning = "O Allah, You are my Lord; there is no deity except You. You created me, and I am Your servant, abiding by Your covenant and promise as best I can. I seek refuge in You from the evil of what I have done. I acknowledge Your favor upon me, and I acknowledge my sin, so forgive me; none forgives sins except You.",
            reference = "সহীহুল বুখারী, হাদীস নং ৬৩০৬ (ফজিলত: যে ব্যক্তি বিশ্বাস নিয়ে সকালে পাঠ করবে আর সন্ধ্যায় মারা যাবে বা সন্ধ্যায় পাঠ করে সকালে মারা যাবে সে জান্নাতী হবে)",
            targetCount = 1,
            virtue = "যে ব্যক্তি সুদৃঢ় বিশ্বাসের সাথে সকালে এটি পাঠ করে এবং সন্ধ্যার পূর্বেই মারা যায়, সে জান্নাতে প্রবেশ করবে।"
        ),
        DuaItem(
            id = "ayatul_kursi",
            category = "সকাল ও সন্ধ্যার যিকর",
            titleBengali = "আয়াতুল কুরসী (কুরআনের শ্রেষ্ঠতম আয়াত)",
            titleEnglish = "Ayat al-Kursi (The Throne Verse)",
            arabicText = "اللَّهُ لَا إِلَٰهَ إِلَّا هُوَ الْحَيُّ الْقَيُّومُ ۚ لَا تَأْخُذُهُ سِنَةٌ وَلَا نَوْمٌ ۚ لَّهُ مَا فِي السَّمَاوَاتِ وَمَا فِي الْأَرْضِ ۗ مَن ذَا الَّذِي يَشْفَعُ عِندَهُ إِلَّا بِإِذْنِهِ ۚ يَعْلَمُ مَا بَيْنَ أَيْدِيهِمْ وَمَا خَلْفَهُمْ ۖ وَلَا يُحِيطُونَ بِشَيْءٍ مِّنْ عِلْمِهِ إِلَّا بِمَا شَاءَ ۚ وَسِعَ كُرْسِيُّهُ السَّمَاوَاتِ وَالْأَرْضَ ۖ وَلَا يَئُودُهُ حِفْظُهُمَا ۚ وَهُوَ الْعَلِيُّ الْعَظِيمُ.",
            transliteration = "আল্লাহু লা ইলাহা ইল্লা হুয়াল হাইয়্যুল ক্বাইয়্যূম। লা তা'খুযুহু সিনাতুঁও ওয়ালা নাওম। লাহূ মা ফিস সামাওয়াতি ওয়ামা ফিল আরদ্ব। মান যাল্লাযী ইয়াসফাউ 'ইনদাহূ ইল্লা বিইযনিহ। ইয়া'লামু মা বাইনা আইদীহিম ওয়ামা খালফাহুম, ওয়ালা ইউহীতূনা বিশাইয়িম মিন 'ইলমিহী ইল্লা বিমা শাআ। ওয়াসি'আ কুরসিয়্যূহুস সামাওয়াতি ওয়াল আরদ্ব, ওয়ালা ইয়াউদুহু হিফযুহুমা, ওয়াহুয়াল 'আলিয়্যুল 'আজীম।",
            bengaliMeaning = "আল্লাহ, তিনি ছাড়া কোনো সত্য উপাস্য নেই; তিনি চিরঞ্জীব, সবকিছুর ধারক। তন্দ্রা ও ঘুম তাঁকে স্পর্শ করে না। আকাশমণ্ডলে ও পৃথিবীতে যা কিছু আছে সবই তাঁর। কে আছে যে তাঁর অনুমতি ছাড়া তাঁর কাছে সুপারিশ করবে? তাদের সম্মুখে ও পেছনে যা কিছু আছে তা তিনি অবগত। আর তারা তাঁর জ্ঞানের কোনো কিছুই আয়ত্ত করতে পারে না, তবে তিনি যতটুকু ইচ্ছা করেন। তাঁর কুরসী সমস্ত আসমান ও জমিন পরিবেষ্টন করে আছে, আর এ দু'টির রক্ষণাবেক্ষণ তাঁকে বিন্দুমাত্র ক্লান্ত করে না। তিনি পরম উচ্চ, সর্বশ্রেষ্ঠ।",
            englishMeaning = "Allah - there is no deity except Him, the Ever-Living, the Sustainer of all existence. Neither drowsiness overtakes Him nor sleep. To Him belongs whatever is in the heavens and whatever is on the earth...",
            reference = "সূরা আল-বাক্বারাহ: ২৫৫; সহীহ বুখারী ২৩১১",
            targetCount = 1,
            virtue = "প্রতি ওয়াক্ত ফরজ সালাত শেষে এবং ঘুমানোর পূর্বে পাঠ করলে জান্নাতে প্রবেশে মৃত্যু ছাড়া কোনো বাধা থাকে না।"
        ),
        DuaItem(
            id = "subhanallah_bihamdihi",
            category = "সকাল ও সন্ধ্যার যিকর",
            titleBengali = "সুবহানাল্লাহি ওয়া বিহামদিহী (১০০ বার যিকর)",
            titleEnglish = "Subhan Allahi wa bihamdihi (100 Times)",
            arabicText = "سُبْحَانَ اللَّهِ وَبِحَمْدِهِ، سُبْحَانَ اللَّهِ الْعَظِيمِ.",
            transliteration = "সুবহানাল্লাহি ওয়া বিহামদিহী, সুবহানাল্লাহিল 'আজীম।",
            bengaliMeaning = "পবিত্রতা ও যাবতীয় প্রশংসা আল্লাহর জন্য। পরম মহান আল্লাহ তায়ালা অতি পবিত্র।",
            englishMeaning = "Glory be to Allah and all praise is due to Him; glory be to Allah the Most Magnificent.",
            reference = "সহীহুল বুখারী, হাদীস নং ৬৬৮২; সহীহ মুসলিম নং ২৬৯১",
            targetCount = 100,
            virtue = "যে ব্যক্তি দিনে ১০০ বার 'সুবহানাল্লাহি ওয়া বিহামদিহি' পাঠ করবে, তার সমস্ত গুনাহ সমুদ্রের ফেনা পরিমাণ হলেও মাফ করে দেওয়া হবে।"
        ),
        DuaItem(
            id = "rabbana_atina",
            category = "কুরআনিক দো'আ (রাব্বানা)",
            titleBengali = "দুনিয়া ও আখিরাতে কল্যাণের দো'আ",
            titleEnglish = "Supplication for Good in This World and the Hereafter",
            arabicText = "رَبَّنَا آتِنَا فِي الدُّنْيَا حَسَنَةً وَفِي الْآخِرَةِ حَسَنَةً وَقِنَا عَذَابَ النَّارِ.",
            transliteration = "রব্বানা আতিনা ফিদ-দুনইয়া হাসানাতাওঁ ওয়াফিল আখিরাতি হাসানাতাওঁ ওয়াক্বিনা 'আযাবান নার।",
            bengaliMeaning = "হে আমাদের প্রতিপালক! আমাদের দুনিয়াতে কল্যাণ দান করুন, আখিরাতেও কল্যাণ দান করুন এবং আমাদেরকে জাহান্নামের ভয়াবহ আজাব থেকে রক্ষা করুন।",
            englishMeaning = "Our Lord, give us in this world that which is good and in the Hereafter that which is good and protect us from the punishment of the Fire.",
            reference = "সূরা আল-বাক্বারাহ: ২০১ (রাসূলুল্লাহ সাঃ সর্বাধিক এই দো'আ পাঠ করতেন)",
            targetCount = 3,
            virtue = "মানব জীবনের সার্বিক সৌভাগ্য ও মুক্তির পূর্ণাঙ্গতম কুরআনিক প্রার্থনা।"
        ),
        DuaItem(
            id = "rabbana_hablana",
            category = "কুরআনিক দো'আ (রাব্বানা)",
            titleBengali = "উত্তম জীবনসঙ্গী ও নেক সন্তানের দো'আ",
            titleEnglish = "Supplication for Righteous Family and Offspring",
            arabicText = "رَبَّنَا هَبْ لَنَا مِنْ أَزْوَاجِنَا وَذُرِّيَّاتِنَا قُرَّةَ أَعْيُنٍ وَاجْعَلْنَا لِلْمُتَّقِينَ إِمَامًا.",
            transliteration = "রব্বানা হাব লানা মিন আযওয়াজিনা ওয়া যুররিয়্যাতিনা ক্বুররাতা আ'ইয়ুনিওঁ ওয়াজ'আলনা লিল মুত্তাক্বীনা ইমামা।",
            bengaliMeaning = "হে আমাদের রব! আমাদের স্ত্রীদের ও সন্তানদের আমাদের জন্য নয়নপ্রীতিময় ও আনন্দের উৎস বানিয়ে দিন এবং আমাদের মুত্তাকীদের আদর্শ নেতা বানিয়ে দিন।",
            englishMeaning = "Our Lord, grant us from among our wives and offspring comfort to our eyes and make us an example for the righteous.",
            reference = "সূরা আল-ফুরকান: ৭৪",
            targetCount = 3,
            virtue = "পারিবারিক শান্তি ও সৎ সন্তান কামনার সর্বশ্রেষ্ঠ প্রার্থনা।"
        ),
        DuaItem(
            id = "bismillahillazi",
            category = "রোগমুক্তি ও বিপদাপদ",
            titleBengali = "যেকোনো অনিষ্ট ও বিষাক্ত ক্ষতি থেকে রক্ষার দো'আ",
            titleEnglish = "Protection Against Harm in Heaven and Earth",
            arabicText = "بِسْمِ اللَّهِ الَّذِي لَا يَضُرُّ مَعَ اسْمِهِ شَيْءٌ فِي الْأَرْضِ وَلَا فِي السَّمَاءِ وَهُوَ السَّمِيعُ الْعَلِيمُ.",
            transliteration = "বিসমিল্লাহিল্লাযী লা ইয়াদুররু মা'আসমিহী শাইউন ফিল আরদ্বি ওয়ালা ফিস সামা-ই, ওয়াহুয়াস সামী'উল 'আলীম।",
            bengaliMeaning = "আল্লাহর নামে (আশ্রয় চাই), যাঁর নামের বরকতে আসমান ও জমিনের কোনো কিছুই কোনো ক্ষতি করতে পারে না; আর তিনি সর্বশ্রোতা, সর্বজ্ঞানী।",
            englishMeaning = "In the name of Allah, with whose name nothing can cause harm in the earth or in heaven, and He is the Hearing, the Knowing.",
            reference = "সুনান আত-তিরমিযী, হাদীস নং ৩৩০০; সুনান আবু দাউদ নং ৫০৮৮ (সহীহ)",
            targetCount = 3,
            virtue = "যে ব্যক্তি সকাল ও সন্ধ্যায় ৩ বার এটি পাঠ করবে, কোনো কিছুই তার ক্ষতি করতে পারবে না।"
        ),
        DuaItem(
            id = "sleeping_dua",
            category = "দৈনন্দিন জীবনের দো'আ",
            titleBengali = "ঘুমানোর সময় পাঠের দো'আ",
            titleEnglish = "Supplication Before Sleeping",
            arabicText = "بِاسْمِكَ اللَّهُمَّ أَمُوتُ وَأَحْيَا.",
            transliteration = "বিসমিকাল্লাহুম্মা আমূতু ওয়া আহইয়া।",
            bengaliMeaning = "হে আল্লাহ! আপনারই নামে আমি মৃত্যুবরণ করি (ঘুমাই) এবং আপনারই হুকুমে পুনরুজ্জীবিত হই।",
            englishMeaning = "In Your name, O Allah, I die and I live.",
            reference = "সহীহুল বুখারী, হাদীস নং ৬৩১২",
            targetCount = 1,
            virtue = "ঘুমের পূর্বে জীবন ও মৃত্যুর স্মরণ এবং আল্লাহর হাতে নিজের জীবন সঁপে দেওয়া।"
        ),
        DuaItem(
            id = "waking_dua",
            category = "দৈনন্দিন জীবনের দো'আ",
            titleBengali = "ঘুম থেকে জাগ্রত হওয়ার দো'আ",
            titleEnglish = "Supplication Upon Waking Up",
            arabicText = "الْحَمْدُ لِلَّهِ الَّذِي أَحْيَانَا بَعْدَ مَا أَمَاتَنَا وَإِلَيْهِ النُّشُورُ.",
            transliteration = "আলহামদু লিল্লাহিল্লাযী আহইয়ানা বা'দা মা আমাতানা ওয়া ইলাইহিন নুশূর।",
            bengaliMeaning = "সকল প্রশংসা সেই আল্লাহর জন্য, যিনি আমাদেরকে মৃত্যু (ঘুম) দেওয়ার পর পুনরায় জীবিত করলেন, আর তাঁরই কাছে আমাদের পুনরুত্থান।",
            englishMeaning = "Praise is to Allah who gave us life after having taken it from us, and unto Him is the resurrection.",
            reference = "সহীহুল বুখারী, হাদীস নং ৬৩১৪",
            targetCount = 1,
            virtue = "ঘুম ভাঙার সঙ্গে সঙ্গে মহান সৃষ্টিকর্তার কৃতজ্ঞতা জ্ঞাপন।"
        )
    )
}
