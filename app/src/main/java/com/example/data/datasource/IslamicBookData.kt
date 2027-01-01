package com.example.data.datasource

import com.example.data.model.BookChapter
import com.example.data.model.IslamicBook

object IslamicBookData {

    val categories = listOf(
        "সকল গ্রন্থ",
        "সীরাত ও ইতিহাস",
        "আক্বীদা ও তাওহীদ",
        "ফিকহ ও মাসায়েল",
        "আত্মশুদ্ধি ও আখলাক",
        "কুরআন ও তাফসীর",
        "দো'আ ও যিকর"
    )

    val books: List<IslamicBook> = listOf(
        IslamicBook(
            id = "raheeq",
            titleBengali = "আর-রাহীকুল মাখতূম",
            titleEnglish = "Ar-Raheeq Al-Makhtum (The Sealed Nectar)",
            titleArabic = "الرحيق المختوم",
            author = "আল্লামা শফিউর রহমান মুবারকপুরী (রহ.)",
            publisher = "রাবেতায়ে আলমে ইসলামী পুরস্কারপ্রাপ্ত",
            category = "সীরাত ও ইতিহাস",
            description = "রাসূলুল্লাহ (সাঃ)-এর বিশুদ্ধ ও সর্বজনস্বীকৃত প্রামাণ্য জীবনীগ্রন্থ, যা মক্কায় অনুষ্ঠিত আন্তর্জাতিক সীরাত প্রতিযোগিতায় প্রথম স্থান অর্জন করে।",
            chapters = listOf(
                BookChapter(
                    1,
                    "ইসলাম পূর্ব আরবের ভৌগোলিক ও সামাজিক অবস্থা",
                    "Geographical and Social Location of Pre-Islamic Arabia",
                    "আরব উপদ্বীপের অবস্থান এশিয়া মহাদেশের দক্ষিণ-পশ্চিমে। এর চারপাশের প্রাকৃতিক মরুভূমি এবং পাহাড়িয়া অবস্থান এই অঞ্চলকে বহিরাগত সাম্রাজ্যবাদী আগ্রাসন থেকে নিরাপদ রেখেছিল। জাহেলিয়াতের যুগে মানুষ চরম পৌত্তলিকতা, অন্যায় রক্তপাত, জুয়া, মদ্যপান ও কন্যা সন্তানকে জীবন্ত সমাহিত করার মতো কুসংস্কারে নিমজ্জিত ছিল। এমন ঘোর অমানিশার মধ্যে আগমন ঘটে রহমাতুল্লিল আলামিন হযরত মুহাম্মদ (সাঃ)-এর।",
                    "Pre-Islamic Arabia was shrouded in moral and spiritual degradation, tribal blood feuds, and widespread idolatry, awaiting the prophetic dawn of the final Messenger."
                ),
                BookChapter(
                    2,
                    "রাসূলুল্লাহ (সাঃ)-এর পবিত্র জন্ম ও বাল্যকাল",
                    "The Blessed Birth and Childhood of the Prophet",
                    "আমুল ফীল (হস্তীবর্ষে) রবিউল আউয়াল মাসের সোমবার সুবহে সাদেকের পর কুরাইশ বংশের সম্ভ্রান্ত হাশেমী পরিবারে হযরত মুহাম্মদ (সাঃ) জন্মগ্রহণ করেন। জন্মের পূর্বেই তাঁর পিতা আব্দুল্লাহ ইন্তেকাল করেন। দাদা আব্দুল মুত্তালিব তাঁর নাম রাখেন 'মুহাম্মদ' (প্রশংসিত)। শৈশবে বনু সা'দ গোত্রে মা হালীমার ঘরে তাঁর লালন-পালন হয়। শৈশব থেকেই তিনি ছিলেন সত্যবাদী, আমানতদার এবং অন্যায়ের ঘোর বিরোধী।",
                    "Born in Makkah as an orphan into the noble Hashimite clan, the Prophet was nurtured with divine protection, earning the title Al-Amin (the trustworthy)."
                ),
                BookChapter(
                    3,
                    "হেরা গুহায় নবুওয়াত লাভ ও ওহী অবতরণ",
                    "The Dawn of Prophethood in the Cave of Hira",
                    "চল্লিশ বছর বয়সে রাসূলুল্লাহ (সাঃ) মক্কার অদূরে অবস্থিত জাবালে নূরের হেরা গুহায় গভীর ধ্যানে নিমগ্ন হতেন। রমজান মাসের এক মহিমান্বিত রাতে জিবরীল (আঃ) আগমন করে বলেন: 'ইকরা' (পাঠ করুন)! রাসূলুল্লাহ (সাঃ) বললেন: 'আমি তো পাঠকারী নই।' জিবরীল (আঃ) তাঁকে বক্ষে জড়িয়ে ধরে পুনরায় বললেন: 'পাঠ করুন আপনার রবের নামে যিনি সৃষ্টি করেছেন।' এভাবে শুরু হলো মানবজাতির মুক্তির মহাবাণী মহাগ্রন্থ আল-কুরআনের চিরন্তন আলোকবর্তিকা।",
                    "At the age of forty, in the solitude of Cave Hira, the first rays of divine revelation broke through with Surah Al-Alaq, declaring knowledge and devotion."
                )
            )
        ),
        IslamicBook(
            id = "tawheed",
            titleBengali = "কিতাবুত তাওহীদ",
            titleEnglish = "Kitab at-Tawheed (The Book of Monotheism)",
            titleArabic = "كتاب التوحيد",
            author = "শাইখুল ইসলাম মুহাম্মদ ইবনে আব্দুল ওয়াহহাব (রহ.)",
            publisher = "দারুসসালাম প্রকাশনী",
            category = "আক্বীদা ও তাওহীদ",
            description = "বিশুদ্ধ ইসলামি তাওহীদের স্বরূপ, শিরকের প্রকারভেদ ও তা থেকে আত্মরক্ষার প্রামাণ্য শাস্ত্রীয় গ্রন্থ। এতে কুরআন ও সহীহ হাদীসের সুস্পষ্ট দলীল সন্নিবেশিত হয়েছে।",
            chapters = listOf(
                BookChapter(
                    1,
                    "তাওহীদের অর্থ ও বান্দার ওপর আল্লাহর হক",
                    "The Meaning of Tawheed and Allah's Right Over Servants",
                    "তাওহীদ শব্দের অর্থ আল্লাহকে তাঁর রবুবিয়্যাত (সৃষ্টি ও পরিচালনা), উলুহিয়্যাত (একক ইবাদত) এবং আসমা ওয়াস সিফাত (সুন্দর নাম ও গুণাবলি)-তে একমাত্র অদ্বিতীয় হিসেবে বিশ্বাস করা ও মান্য করা। মু'আয ইবনে জাবাল (রাঃ) বর্ণিত হাদীসে রাসূল (সাঃ) বলেছেন: বান্দার ওপর আল্লাহর হক হলো তারা কেবল তাঁরই ইবাদত করবে এবং তাঁর সাথে কোনো কিছুকে শরিক করবে না।",
                    "Tawheed is the bedrock of Islam: worshiping Allah exclusively without associating partners in His sovereignty, divinity, and divine attributes."
                ),
                BookChapter(
                    2,
                    "শিরকের ভয়াবহতা ও প্রকারভেদ",
                    "The Peril of Shirk and Its Classifications",
                    "শিরক হলো সর্বাপেক্ষা নিকৃষ্টতম জুলুম ও কবিরা গুনাহ। মহান আল্লাহ ঘোষণা করেছেন: নিশ্চয় আল্লাহ তাঁর সাথে শরিক করাকে ক্ষমা করেন না, এছাড়া অন্যান্য পাপ যাকে ইচ্ছা ক্ষমা করেন (সূরা নিসা: ৪৮)। শিরক দুই প্রকার: ১. শিরকে আকবর (বড় শিরক), যা মানুষকে ইসলাম থেকে বের করে দেয়; ২. শিরকে আসগর (ছোট শিরক), যেমন লোকদেখানো আমল বা রিয়া।",
                    "Shirk, associating partners with the Divine, is the gravest injustice and unpardonable if unrepented before death."
                )
            )
        ),
        IslamicBook(
            id = "tazkiyah",
            titleBengali = "আত্মশুদ্ধি ও হৃদয়ের পবিত্রতা (তাযকিয়াতুন নুফুস)",
            titleEnglish = "Purification of the Soul (Tazkiyatun Nufoos)",
            titleArabic = "تزكية النفوس",
            author = "ইবনুল কাইয়্যিম আল-জাওযিয়্যাহ ও ইবনে কুদামা (রহ.)",
            publisher = "ইসলামিক রিসার্চ ফাউন্ডেশন",
            category = "আত্মশুদ্ধি ও আখলাক",
            description = "কলবের রোগব্যাধি, রিয়া, অহংকার, হিংসা দূর করে অন্তরে তাকওয়া, ইখলাস ও আল্লাহর সন্তুষ্টি অর্জনের আধ্যাত্মিক দিকনির্দেশনা।",
            chapters = listOf(
                BookChapter(
                    1,
                    "অন্তরের প্রকারভেদ ও আমলের প্রাণ",
                    "Categories of the Heart and the Essence of Actions",
                    "কুরআনের দৃষ্টিতে মানুষের অন্তর তিন প্রকার: ১. কালবে সালীম (সুস্থ ও প্রশান্ত অন্তর), ২. কালবে মাইয়্যিত (মৃত ও অহংকারী অন্তর), ৩. কালবে মারীদ্ব (রোগাক্রান্ত ও দ্বিধাদ্বন্দ্বে ভরা অন্তর)। বিচার দিবসে কেবল সুস্থ অন্তরই আল্লাহর নিকট সফল হবে। আমলের বাহ্যিক কাঠামোর ভেতর প্রাণ সঞ্চার করে অন্তরের বিশুদ্ধতা।",
                    "The human heart is either sound, diseased, or dead. Eternal success on the Day of Judgment belongs only to those who bring a sound heart (Qalb Saleem)."
                ),
                BookChapter(
                    2,
                    "অহংকার ও আত্মম্ভরিতার চিকিৎসা",
                    "Curing Pride, Arrogance and Vanity",
                    "রাসূলুল্লাহ (সাঃ) ইরশাদ করেছেন: যার অন্তরে সরিষার দানা পরিমাণ অহংকার থাকবে সে জান্নাতে প্রবেশ করতে পারবে না। অহংকারের মূল লক্ষণ হলো সত্য প্রত্যাখ্যান করা এবং মানুষকে অবজ্ঞা করা। এর একমাত্র প্রতিকার হলো নিজের ক্ষুদ্রতা ও আল্লাহর অপরিসীম মহত্ত্বের কথা সার্বক্ষণিক স্মরণে রাখা।",
                    "Pride blinds the inner eye from perceiving reality. Humility before truth and gentleness with fellow creatures cure the soul of spiritual malice."
                )
            )
        ),
        IslamicBook(
            id = "fiqh_summary",
            titleBengali = "সহজ ফিকহুস সুন্নাহ (দৈনন্দিন মাসায়েল)",
            titleEnglish = "Simplified Fiqh of Sunnah",
            titleArabic = "فقه السنة الميسر",
            author = "সাইয়্যিদ সাবেক (রহ.) / সংকলক পরিষদ",
            publisher = "মাকতাবাতুল ইসলামিয়্যাহ",
            category = "ফিকহ ও মাসায়েল",
            description = "সহীহ দলীলভিত্তিক ওযূ, গোসল, সালাত, সাওম, যাকাত ও হজের প্রামাণ্য ব্যবহারিক নিয়মাবলী।",
            chapters = listOf(
                BookChapter(
                    1,
                    "তাহারাত ও সালাতের পূর্বশর্তসমূহ",
                    "Purification and Prerequisites of Prayer",
                    "সালাতের চাবি হলো পবিত্রতা। ওযূর ফরজ ৪টি: ১. সমস্ত মুখমণ্ডল ধৌত করা, ২. দুই হাতের কনুইসহ ধৌত করা, ৩. মাথার চারভাগের একভাগ বা সম্পূর্ণ মাথা মাসাহ করা, ৪. উভয় পায়ের টাখনুসহ ধৌত করা। সুন্নাত তরীকায় মেসওয়াক করা ও ধারাবাহিকতা রক্ষা করা অত্যন্ত সওয়াবের কাজ।",
                    "Ritual cleanliness is the gateway to communication with Allah. Mastering proper wudu and taharah validates the prayer."
                ),
                BookChapter(
                    2,
                    "রাসূলুল্লাহ (সাঃ)-এর সালাত আদায়ের বিশুদ্ধ পদ্ধতি",
                    "The Prophet's Manner of Performing Prayer",
                    "রাসূল (সাঃ) বলেছেন: 'তোমরা সেভাবে সালাত আদায় করো যেভাবে আমাকে সালাত আদায় করতে দেখেছ।' কিবলামুখী হয়ে তাকবীরে তাহরীমার মাধ্যমে সালাত শুরু করা, ধীরস্থিরভাবে রুকু-সিজদা আদায় করা এবং সালাতে বিনম্র একাগ্রতা (খুশু-খুজু) বজায় রাখা সালাতের প্রাণ।",
                    "Observing prayer exactly in accordance with the demonstrated Sunnah of the Prophet guarantees serenity and divine reward."
                )
            )
        )
    )
}
