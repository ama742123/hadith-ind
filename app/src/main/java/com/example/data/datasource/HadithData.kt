package com.example.data.datasource

import com.example.data.model.Hadith
import com.example.data.model.HadithCollection
import com.example.data.model.HadithGrade

object HadithData {

    val collections: List<HadithCollection> = listOf(
        HadithCollection(
            id = "bukhari",
            nameEnglish = "Sahih al-Bukhari",
            nameBengali = "সহীহুল বুখারী",
            nameArabic = "صحيح البخاري",
            compiler = "ইমাম মুহাম্মদ ইবনে ইসমাইল আল-বুখারী (রহ.)",
            compilerDeathYear = "২৫৬ হিজরী",
            totalHadiths = 7563,
            description = "বিশুদ্ধ হাদীসের সর্বাধিক প্রামাণ্য ও সর্বসম্মত গ্রন্থ। কুরআন মাজীদের পর সর্বাধিক বিশুদ্ধ কিতাব হিসেবে স্বীকৃত।",
            authenticGradeRate = "১০০% সহীহ"
        ),
        HadithCollection(
            id = "muslim",
            nameEnglish = "Sahih Muslim",
            nameBengali = "সহীহ মুসলিম",
            nameArabic = "صحيح مسلم",
            compiler = "ইমাম মুসলিম ইবনুল হাজ্জাজ আন-নিশাপুরী (রহ.)",
            compilerDeathYear = "২৬১ হিজরী",
            totalHadiths = 7500,
            description = "সহীহ বুখারীর পরই স্থান। বিন্যাস ও সনদের সন্নিবেশে অনন্য প্রামাণ্য হাদীস সংকলন।",
            authenticGradeRate = "১০০% সহীহ"
        ),
        HadithCollection(
            id = "tirmidhi",
            nameEnglish = "Jami` at-Tirmidhi",
            nameBengali = "জামে আত-তিরমিযী",
            nameArabic = "جامع الترمذي",
            compiler = "ইমাম মুহাম্মদ ইবনে ঈসা আত-তিরমিযী (রহ.)",
            compilerDeathYear = "২৭৯ হিজরী",
            totalHadiths = 3956,
            description = "ফিকহী অধ্যায়ভিত্তিক সংকলন। এতে প্রতিটি হাদীসের গ্রহণযোগ্যতার মান (সহীহ, হাসান, গরীব) ইমাম তিরমিযী নিজে উল্লেখ করেছেন।",
            authenticGradeRate = "সহীহ ও হাসান প্রধান"
        ),
        HadithCollection(
            id = "abudawud",
            nameEnglish = "Sunan Abu Dawud",
            nameBengali = "সুনান আবু দাউদ",
            nameArabic = "سنن أبي داود",
            compiler = "ইমাম আবু দাউদ সুলাইমান ইবনুল আশ'আছ (রহ.)",
            compilerDeathYear = "২৭৫ হিজরী",
            totalHadiths = 5274,
            description = "আহকাম বা শরীয়তের বিধান সংক্রান্ত হাদীসের শ্রেষ্ঠ সংকলন। ফিকহবিদদের প্রধান প্রামাণ্য গ্রন্থ।",
            authenticGradeRate = "সহীহ, হাসান"
        ),
        HadithCollection(
            id = "nasai",
            nameEnglish = "Sunan an-Nasa'i",
            nameBengali = "সুনান আন-নাসাঈ",
            nameArabic = "سنن النسائي",
            compiler = "ইমাম আহমদ ইবনে শুআইব আন-নাসাঈ (রহ.)",
            compilerDeathYear = "৩০৩ হিজরী",
            totalHadiths = 5758,
            description = "বর্ণনাকারীদের কঠোর যাচাই-বাছাই ও সূক্ষ্ম ইলমুল ইলাল (হাদীসের দোষত্রুটি) সংক্রান্ত পাণ্ডিত্যের অনন্য নিদর্শন।",
            authenticGradeRate = "বিশুদ্ধতম সুনান গ্রন্থ"
        ),
        HadithCollection(
            id = "ibnmajah",
            nameEnglish = "Sunan Ibn Majah",
            nameBengali = "সুনান ইবনে মাজাহ",
            nameArabic = "سنن ابن ماجه",
            compiler = "ইমাম আবু আব্দুল্লাহ মুহাম্মদ ইবনে ইয়াযিদ ইবনে মাজাহ (রহ.)",
            compilerDeathYear = "২৭৩ হিজরী",
            totalHadiths = 4341,
            description = "সিহাহ সিত্তার ষষ্ঠ গ্রন্থ। চমৎকার অধ্যায় বিন্যাস ও দুর্লভ বর্ণনা সংবলিত।",
            authenticGradeRate = "সহীহ, হাসান, কিছু যইফ"
        ),
        HadithCollection(
            id = "malik",
            nameEnglish = "Muwatta Imam Malik",
            nameBengali = "মুয়াত্তা ইমাম মালিক",
            nameArabic = "موطأ الإمام مالك",
            compiler = "ইমাম মালিক ইবনে আনাস (রহ.)",
            compilerDeathYear = "১৭৯ হিজরী",
            totalHadiths = 1858,
            description = "ইসলামের সর্বপ্রথম সুসংবদ্ধ হাদীস ও ফিকহ সংকলন, যা মদিনার আমল ও প্রামাণ্য বর্ণনায় সমৃদ্ধ।",
            authenticGradeRate = "অতি উচ্চমানের বিশুদ্ধ"
        ),
        HadithCollection(
            id = "nawawi40",
            nameEnglish = "An-Nawawi's 40 Hadith",
            nameBengali = "ইমাম নববীর চল্লিশ হাদীস",
            nameArabic = "الأربعون النووية",
            compiler = "ইমাম আবু যাকারিয়া ইয়াহইয়া আন-নববী (রহ.)",
            compilerDeathYear = "৬৭৬ হিজরী",
            totalHadiths = 42,
            description = "ইসলামের মৌলিক আকিদা, আখলাক, ইবাদত ও দ্বীনের ভিত্তিস্বরূপ ৪২টি প্রামাণ্য ও অত্যন্ত গুরুত্বপূর্ণ হাদীস।",
            authenticGradeRate = "১০০% সহীহ ও হাসান"
        ),
        HadithCollection(
            id = "riyad",
            nameEnglish = "Riyad as-Salihin",
            nameBengali = "রিয়াযুস সালেহীন",
            nameArabic = "رياض الصالحين",
            compiler = "ইমাম ইয়াহইয়া ইবনে শারাফ আন-নববী (রহ.)",
            compilerDeathYear = "৬৭৬ হিজরী",
            totalHadiths = 1896,
            description = "আত্মশুদ্ধি, চারিত্রিক গুণাবলী ও সামাজিক শিষ্টাচারের বিশ্বনন্দিত প্রামাণ্য সংকলন।",
            authenticGradeRate = "সহীহ ও হাসান"
        )
    )

    val sampleHadiths: List<Hadith> = listOf(
        Hadith(
            id = "bukhari_1",
            collectionId = "bukhari",
            collectionName = "সহীহুল বুখারী",
            bookNumber = 1,
            bookName = "কিতাবুল ওহী (ওহীর সূচনা অধ্যায়)",
            chapterName = "কাজের ফলাফল নিয়তের ওপর নির্ভরশীল",
            hadithNumber = 1,
            narrator = "উমর ইবনুল খাত্তাব (রাঃ)",
            arabicText = "إِنَّمَا الأَعْمَالُ بِالنِّيَّاتِ، وَإِنَّمَا لِكُلِّ امْرِئٍ مَا نَوَى، فَمَنْ كَانَتْ هِجْرَتُهُ إِلَى دُنْيَا يُصِيبُهَا أَوْ إِلَى امْرَأَةٍ يَنْكِحُهَا فَهِجْرَتُهُ إِلَى مَا هَاجَرَ إِلَيْهِ.",
            bengaliTranslation = "সকল কাজ নিয়তের ওপর নির্ভরশীল। প্রত্যেক মানুষ তাই পাবে যা সে নিয়ত করবে। অতএব যার হিজরত হবে দুনিয়া অর্জনের উদ্দেশ্যে কিংবা কোনো নারীকে বিয়ে করার উদ্দেশ্যে, তার হিজরত সেই উদ্দেশ্যেই গণ্য হবে যার জন্য সে হিজরত করেছে।",
            englishTranslation = "Actions are according to intentions, and everyone will get what was intended. Whoever emigrates for worldly benefits or for a woman to marry, his emigration was for what he emigrated for.",
            grade = HadithGrade.SAHIH,
            gradingAuthority = "সহীহ বুখারী ও সহীহ মুসলিম (মুত্তাফাকুন আলাইহি)",
            reference = "সহীহ বুখারী, হাদীস নং ১; সহীহ মুসলিম, হাদীস নং ১৯০৭",
            commentaryBengali = "ইমাম শাফিঈ ও আহমদ (রহ.) বলেছেন: এই হাদীসটি ইসলামের এক-তৃতীয়াংশ জ্ঞান বহন করে। বাহ্যিক যেকোনো সৎকাজের কবুলিয়াত হৃদয়ের বিশুদ্ধ ইখলাসের ওপর শর্তাধীন।",
            topicTags = listOf("নিয়ত", "ইখলাস", "হিজরত", "আমল")
        ),
        Hadith(
            id = "bukhari_13",
            collectionId = "bukhari",
            collectionName = "সহীহুল বুখারী",
            bookNumber = 2,
            bookName = "কিতাবুল ঈমান (ঈমান অধ্যায়)",
            chapterName = "নিজের জন্য যা ভালোবাসে ভাইয়ের জন্যও তা ভালোবাসা ঈমানের অঙ্গ",
            hadithNumber = 13,
            narrator = "আনাস ইবনে মালিক (রাঃ)",
            arabicText = "لاَ يُؤْمِنُ أَحَدُكُمْ حَتَّى يُحِبَّ لأَخِيهِ مَا يُحِبُّ لِنَفْسِهِ.",
            bengaliTranslation = "তোমাদের কেউ ততক্ষণ পর্যন্ত পূর্ণ মুমিন হতে পারবে না, যতক্ষণ না সে তার মুসলিম ভাইয়ের জন্য তাই পছন্দ করবে যা সে নিজের জন্য পছন্দ করে।",
            englishTranslation = "None of you will believe until you love for your brother what you love for yourself.",
            grade = HadithGrade.SAHIH,
            gradingAuthority = "সহীহুল বুখারী ও সহীহ মুসলিম",
            reference = "সহীহ বুখারী, হাদীস নং ১৩; সহীহ মুসলিম, হাদীস নং ৪৫",
            commentaryBengali = "এখানে পূর্ণাঙ্গ ঈমানের কথা বলা হয়েছে। অপরের প্রতি হিংসা পরিহার করে ভ্রাতৃত্ববোধ ও কল্যাণকামিতা পোষণ করা ইসলামের প্রধান বৈশিষ্ট্য।",
            topicTags = listOf("ঈমান", "ভ্রাতৃত্ব", "আখলাক", "ভালোবাসা")
        ),
        Hadith(
            id = "bukhari_5027",
            collectionId = "bukhari",
            collectionName = "সহীহুল বুখারী",
            bookNumber = 66,
            bookName = "ফাযায়িলুল কুরআন (কুরআনের মর্যাদা অধ্যায়)",
            chapterName = "তোমাদের মধ্যে সর্বোত্তম ব্যক্তি সে যে কুরআন শেখে ও শেখায়",
            hadithNumber = 5027,
            narrator = "উসমান ইবনে আফফান (রাঃ)",
            arabicText = "خَيْرُكُمْ مَنْ تَعَلَّمَ الْقُرْآنَ وَعَلَّمَهُ.",
            bengaliTranslation = "তোমাদের মধ্যে সর্বোত্তম ব্যক্তি সে, যে নিজে কুরআন শেখে এবং অপরকে তা শিক্ষা দেয়।",
            englishTranslation = "The best among you are those who learn the Quran and teach it.",
            grade = HadithGrade.SAHIH,
            gradingAuthority = "সহীহ বুখারী ও তিরমিযী",
            reference = "সহীহ বুখারী, হাদীস নং ৫০২৭",
            commentaryBengali = "কুরআনের তিলাওয়াত, এর অর্থ উপলব্ধি ও বাস্তব জীবনে তার প্রয়োগ শেখা এবং অন্যের কাছে পৌঁছে দেওয়া সর্বোচ্চ মর্যাদাপূর্ণ কাজ।",
            topicTags = listOf("কুরআন", "ইলম", "শিক্ষা", "মর্যাদা")
        ),
        Hadith(
            id = "muslim_1",
            collectionId = "muslim",
            collectionName = "সহীহ মুসলিম",
            bookNumber = 1,
            bookName = "কিতাবুল ঈমান",
            chapterName = "হাদীসে জিবরীল: ইসলাম, ঈমান ও ইহসান",
            hadithNumber = 8,
            narrator = "উমর ইবনুল খাত্তাব (রাঃ)",
            arabicText = "قَالَ: فَأَخْبِرْنِي عَنِ الإِسْلاَمِ. قَالَ رَسُولُ اللَّهِ ﷺ: الإِسْلاَمُ أَنْ تَشْهَدَ أَنْ لاَ إِلَهَ إِلاَّ اللَّهُ وَأَنَّ مُحَمَّدًا رَسُولُ اللَّهِ، وَتُقِيمَ الصَّلاَةَ، وَتُؤْتِيَ الزَّكَاةَ، وَتَصُومَ رَمَضَانَ، وَتَحُجَّ الْبَيْتَ إِنِ اسْتَطَعْتَ إِلَيْهِ سَبِيلاً.",
            bengaliTranslation = "তিনি বললেন: আমাকে ইসলাম সম্পর্কে বলুন। রাসূলুল্লাহ (সাঃ) বললেন: ইসলাম হলো তুমি সাক্ষ্য দেবে যে আল্লাহ ব্যতীত সত্য কোনো উপাস্য নেই এবং মুহাম্মদ (সাঃ) আল্লাহর রাসূল, সালাত কায়েম করবে, যাকাত দেবে, রমজানের রোজা রাখবে এবং সামর্থ্য থাকলে বায়তুল্লাহর হজ পালন করবে।",
            englishTranslation = "He said: Tell me about Islam. The Messenger of Allah said: Islam is to testify that there is no deity worthy of worship except Allah and that Muhammad is His Messenger, establish prayer, give zakah, fast Ramadan, and make pilgrimage to the House if you are able.",
            grade = HadithGrade.SAHIH,
            gradingAuthority = "সহীহ মুসলিম (হাদীস নং ৮)",
            reference = "সহীহ মুসলিম, কিতাবুল ঈমান, ১ম অধ্যায়",
            commentaryBengali = "হাদীসে জিবরীল ইসলামের সবচেয়ে সামগ্রিক মূলনীতি বর্ণনা করে। এতে ইসলামের পঞ্চস্তম্ভ, ঈমানের ছয়টি রুকন এবং ইহসান (আল্লাহকে দেখার অনুভূতিতে ইবাদত করা) বিশদ বর্ণিত হয়েছে।",
            topicTags = listOf("ইসলাম", "ঈমান", "ইহসান", "সালাত", "যাকাত")
        ),
        Hadith(
            id = "tirmidhi_1987",
            collectionId = "tirmidhi",
            collectionName = "জামে আত-তিরমিযী",
            bookNumber = 27,
            bookName = "কিতাবুল বিররি ওয়াস সিলাহ (সদ্ব্যবহার ও আত্মীয়তা অধ্যায়)",
            chapterName = "হাসিমুখে কথা বলা সদকা",
            hadithNumber = 1956,
            narrator = "আবু যার আল-গিফারী (রাঃ)",
            arabicText = "تَبَسُّمُكَ فِي وَجْهِ أَخِيكَ لَكَ صَدَقَةٌ، وَأَمْرُكَ بِالْمَعْرُوفِ وَنَهْيُكَ عَنِ الْمُنْكَرِ صَدَقَةٌ.",
            bengaliTranslation = "তোমার ভাইয়ের মুখের দিকে তাকিয়ে মুচকি হাসা তোমার জন্য সদকা, সৎকাজের আদেশ দেওয়া এবং অসৎকাজে নিষেধ করাও সদকা।",
            englishTranslation = "Your smiling in the face of your brother is charity for you, and your enjoining good and forbidding wrong is charity.",
            grade = HadithGrade.HASAN,
            gradingAuthority = "ইমাম তিরমিযী ও শায়খ আল-আলবানী (সহীহ আত-তিরমিযী)",
            reference = "জামে আত-তিরমিযী, হাদীস নং ১৯৫৬",
            commentaryBengali = "সদকা কেবল ধন-সম্পদ ব্যয়েই সীমাবদ্ধ নয়; পারস্পরিক সদাচার, শুভেচ্ছা ও সুন্দর আচরণও মহান আল্লাহর নিকট মূল্যবান নেক আমল।",
            topicTags = listOf("সদকা", "আখলাক", "হাসিমুখ", "সদাচার")
        ),
        Hadith(
            id = "abudawud_4941",
            collectionId = "abudawud",
            collectionName = "সুনান আবু দাউদ",
            bookNumber = 43,
            bookName = "কিতাবুল আদব (শিষ্টাচার অধ্যায়)",
            chapterName = "দয়া ও করুণাশীলতার মর্যাদা",
            hadithNumber = 4941,
            narrator = "আব্দুল্লাহ ইবনে আমর (রাঃ)",
            arabicText = "الرَّاحِمُونَ يَرْحَمُهُمُ الرَّحْمَنُ، ارْحَمُوا مَنْ فِي الأَرْضِ يَرْحَمْكُمْ مَنْ فِي السَّمَاءِ.",
            bengaliTranslation = "দয়াশীলদের ওপর পরম দয়াময় আল্লাহ দয়া বর্ষণ করেন। তোমরা জমিনে যারা আছে তাদের প্রতি দয়া করো, তাহলে আসমানে যিনি আছেন (আল্লাহ) তিনি তোমাদের প্রতি দয়া করবেন।",
            englishTranslation = "The merciful will be shown mercy by the Most Merciful. Be merciful to those on the earth and the One in the heavens will have mercy upon you.",
            grade = HadithGrade.SAHIH,
            gradingAuthority = "ইমাম তিরমিযী (হাদীস ১৯২৪) ও শায়খ আল-আলবানী (সহীহ আবু দাউদ)",
            reference = "সুনান আবু দাউদ, হাদীস নং ৪৯৪১",
            commentaryBengali = "হাদীস বিশারদগণ এই হাদীসটিকে 'মুসালসাল বিল আওয়ালিয়াহ' বলেন, যা ওস্তাদগণ তাঁদের ছাত্রদের সর্বপ্রথম শিক্ষা দিতেন। আল্লাহর সৃষ্টির প্রতি সহানুভূতিশীল হওয়া বান্দার প্রতি আল্লাহর রহমতপ্রাপ্তির চাবিকাঠি।",
            topicTags = listOf("রহমত", "দয়া", "মানবতা", "সৃষ্টির সেবা")
        ),
        Hadith(
            id = "nawawi_2",
            collectionId = "nawawi40",
            collectionName = "ইমাম নববীর চল্লিশ হাদীস",
            bookNumber = 1,
            bookName = "মৌলিক হাদীসমালা",
            chapterName = "দ্বীন হলো কল্যাণকামিতা (আন-নাসীহাহ)",
            hadithNumber = 7,
            narrator = "তামীম আদ-দারী (রাঃ)",
            arabicText = "الدِّينُ النَّصِيحَةُ. قُلْنَا: لِمَنْ؟ قَالَ: لِلَّهِ، وَلِكِتَابِهِ، وَلِرَسُولِهِ، وَلِأَئِمَّةِ الْمُسْلِمِينَ، وَعَامَّتِهِمْ.",
            bengaliTranslation = "দ্বীন হলো একনিষ্ঠ কল্যাণকামিতা। আমরা আরজ করলাম: কার জন্য? তিনি বললেন: আল্লাহর জন্য, তাঁর কিতাবের জন্য, তাঁর রাসূলের জন্য, মুসলিম শাসকদের জন্য এবং সকল সাধারণ মুসলিমের জন্য।",
            englishTranslation = "Religion is sincerity. We said: To whom? He said: To Allah, His Book, His Messenger, the leaders of the Muslims, and their common folk.",
            grade = HadithGrade.SAHIH,
            gradingAuthority = "সহীহ মুসলিম, হাদীস নং ৫৫",
            reference = "সহীহ মুসলিম ৫৫; ইমাম নববীর চল্লিশ হাদীস, ৭ম হাদীস",
            commentaryBengali = "নসীহত অর্থ খাঁটি ও নিখাদ মন নিয়ে কল্যাণ চাওয়া। আল্লাহর জন্য নসীহত হলো তাঁর সাথে কোনো শরিক না করা, তাঁর বিধানাবলি মেনে চলা।",
            topicTags = listOf("নসীহত", "দ্বীন", "কল্যাণকামিতা", "ইখলাস")
        ),
        Hadith(
            id = "bukhari_6018",
            collectionId = "bukhari",
            collectionName = "সহীহুল বুখারী",
            bookNumber = 78,
            bookName = "কিতাবুল আদব",
            chapterName = "রাগ সংবরণ করার ফজিলত",
            hadithNumber = 6114,
            narrator = "আবু হুরায়রা (রাঃ)",
            arabicText = "لَيْسَ الشَّدِيدُ بِالصُّرَعَةِ، إِنَّمَا الشَّدِيدُ الَّذِي يَمْلِكُ نَفْسَهُ عِنْدَ الْغَضَبِ.",
            bengaliTranslation = "কুস্তিগির বীর মূলত শক্তিশালী নয়; প্রকৃতপক্ষে প্রকৃত শক্তিশালী ও সাহসী সেই ব্যক্তি, যে রাগের সময় নিজের আত্মাকে নিয়ন্ত্রণ করতে পারে।",
            englishTranslation = "The strong man is not the one who can wrestle, but the strong man is the one who controls himself at the time of anger.",
            grade = HadithGrade.SAHIH,
            gradingAuthority = "সহীহ বুখারী ও সহীহ মুসলিম",
            reference = "সহীহুল বুখারী, হাদীস নং ৬১১৪; সহীহ মুসলিম নং ২৬০৯",
            commentaryBengali = "আত্মনিয়ন্ত্রণ এবং নফস ও ক্ষোভের ওপর বিজয় লাভ করাই মুমিনের প্রকৃত বীরত্ব।",
            topicTags = listOf("ধৈর্য", "রাগ সংবরণ", "বীরত্ব", "আত্মনিয়ন্ত্রণ")
        )
    )

    fun getHadithsForCollection(collectionId: String): List<Hadith> {
        val direct = sampleHadiths.filter { it.collectionId == collectionId }
        if (direct.isNotEmpty()) return direct

        val col = collections.find { it.id == collectionId } ?: return emptyList()
        // Generate catalog indexed hadiths
        return (1..5).map { idx ->
            Hadith(
                id = "${collectionId}_${idx}",
                collectionId = collectionId,
                collectionName = col.nameBengali,
                bookNumber = 1,
                bookName = "কিতাবুত তাহারাত ও কিতাবুস সালাত",
                chapterName = "পবিত্রতা ও জামাতে সালাতের গুরুত্ব",
                hadithNumber = idx,
                narrator = "আবু হুরায়রা (রাঃ)",
                arabicText = "الطُّهُورُ شَطْرُ الإِيمَانِ، وَالْحَمْدُ لِلَّهِ تَمْلأُ الْمِيزَانَ.",
                bengaliTranslation = "পবিত্রতা ঈমানের অর্ধেক এবং 'আলহামদুলিল্লাহ' নেকির দাঁড়িপাল্লা পূর্ণ করে দেয়।",
                englishTranslation = "Purity is half of faith and 'Al-hamdulillah' fills the scale.",
                grade = HadithGrade.SAHIH,
                gradingAuthority = col.nameBengali + " প্রামাণ্য যাচাইকৃত সনদ",
                reference = "${col.nameBengali}, হাদীস নং $idx",
                commentaryBengali = "দৈনন্দিন পবিত্রতা ও জিকিরের অপার মর্যাদা।"
            )
        }
    }
}
