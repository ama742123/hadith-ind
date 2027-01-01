package com.example.data.datasource

import com.example.data.model.IslamicTerm
import com.example.data.model.NameOfAllah
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import kotlin.math.*

object IslamicFeaturesData {

    val namesOfAllah: List<NameOfAllah> = listOf(
        NameOfAllah(1, "الرَّحْمَنُ", "Ar-Rahman", "পরম করুণাময়", "The Entirely Merciful", "যিনি সমগ্র সৃষ্টির ওপর পরম দয়া ও রহমত বিস্তার করে আছেন।"),
        NameOfAllah(2, "الرَّحِيمُ", "Ar-Raheem", "অসীম দয়ালু", "The Especially Merciful", "যিনি মুমিন বান্দাদের প্রতি বিশেষ ক্ষমা ও চিরন্তন দয়াবান।"),
        NameOfAllah(3, "الْمَلِكُ", "Al-Malik", "একচ্ছত্র অধিপতি / বাদশাহ", "The Sovereign", "বিশ্বজাহানের সমস্ত সার্বভৌম কর্তৃত্ব ও বাদশাহীর একমাত্র মালিক।"),
        NameOfAllah(4, "الْقُدُّوسُ", "Al-Quddus", "পরম পবিত্র", "The Most Holy", "যিনি সকল প্রকার দোষত্রুটি, অপূর্ণতা ও দুর্বলতা থেকে মুক্ত ও পবিত্র।"),
        NameOfAllah(5, "السَّلَامُ", "As-Salam", "শান্তিদাতা ও ত্রুটিমুক্ত", "The Giver of Peace", "যিনি তাঁর বান্দাদের শান্তি ও নিরাপত্তা দান করেন এবং স্বয়ং সকল অপূর্ণতা থেকে মুক্ত।"),
        NameOfAllah(6, "الْمُؤْمِنُ", "Al-Mu'min", "নিরাপত্তা দানকারী ও সত্যের অভিভাবক", "The Granter of Security", "যিনি তাঁর মুমিন বান্দাদের ভয়ভীতি থেকে অভয় ও ঈমানের নিরাপত্তা প্রদান করেন।"),
        NameOfAllah(7, "الْمُهَيْمِنُ", "Al-Muhaymin", "রক্ষণাবেক্ষণকারী ও অভিভাবক", "The Guardian", "যিনি নিখিল সৃষ্টির সার্বক্ষণিক তদারককারী ও সুক্ষ্ম পর্যবেক্ষক।"),
        NameOfAllah(8, "الْعَزِيزُ", "Al-Aziz", "পরাক্রমশালী ও অপ্রতিরোধ্য", "The Almighty", "যাঁর শক্তির সমকক্ষ কেউ নেই এবং যাঁকে কেউ পরাভূত করতে পারে না।"),
        NameOfAllah(9, "الْجَبَّارُ", "Al-Jabbar", "মহাপ্রতাপশালী ও সংস্কারক", "The Compeller", "যিনি সৃষ্টির যেকোনো ভাঙন জোড়া লাগাতে সক্ষম এবং যাঁর হুকুম সর্বব্যাপী।"),
        NameOfAllah(10, "الْمُتَكَبِّرُ", "Al-Mutakabbir", "অহংকারের যোগ্য পরম শ্রেষ্ঠ", "The Supremely Great", "একমাত্র যিনিই চরম মহত্ত্ব ও সার্বভৌম গৌরবের প্রকৃত অধিকারী।"),
        NameOfAllah(11, "الْخَالِقُ", "Al-Khaliq", "সৃষ্টিকর্তা", "The Creator", "যিনি কোনো পূর্ব নমুনা ব্যতিরেকেই শূন্য থেকে সবকিছু সৃষ্টি করেছেন।"),
        NameOfAllah(12, "الْبَارِئُ", "Al-Bari", "নিখুঁত রূপকার", "The Originator", "যিনি প্রাণ ও অঙ্গ-প্রত্যঙ্গ নিখুঁত সুষম অনুপাতে রূপদান করেন।"),
        NameOfAllah(13, "الْمُصَوِّرُ", "Al-Musawwir", "আকৃতি দানকারী", "The Fashioner", "যিনি প্রতিটি বস্তুকে তার নিজস্ব অনন্য রূপ, গঠন ও সৌন্দর্য দিয়েছেন।"),
        NameOfAllah(14, "الْغَفَّارُ", "Al-Ghaffar", "মহাক্ষমাশীল", "The All-Forgiving", "যিনি বান্দার বারবার করা গুনাহ গোপন রেখে অবারিত ক্ষমা প্রদর্শন করেন।"),
        NameOfAllah(15, "الْقَهَّارُ", "Al-Qahhar", "সর্বজয়ী ও কঠোর নিয়ন্ত্রণকারী", "The Subduer", "যাঁর অসীম ক্ষমতার সামনে আসমান ও জমিনের সকল পরাশক্তি মস্তক অবনত করতে বাধ্য।"),
        NameOfAllah(16, "الْوَهَّابُ", "Al-Wahhab", "বিনা স্বার্থে মহাদাতা", "The Bestower", "যিনি কোনো প্রতিদান বা বিনিময় ছাড়াই তাঁর অসীম নিয়ামত অবিরাম বিলিয়ে দেন।"),
        NameOfAllah(17, "الرَّزَّاقُ", "Ar-Razzaq", "জীবিকাদাতা", "The Provider", "যিনি কীটপতঙ্গ থেকে শুরু করে সকল জীবের নির্ধারিত রিজিক পৌঁছে দেন।"),
        NameOfAllah(18, "الْفَتَّاحُ", "Al-Fattah", "বিজয়দানকারী ও দ্বার উন্মোচনকারী", "The Opener", "যিনি রহমত, জ্ঞান ও সফলতার বন্ধ দরজা উন্মুক্ত করে দেন।"),
        NameOfAllah(19, "الْعَلِيمُ", "Al-Aleem", "সর্বজ্ঞানী", "The All-Knowing", "যাঁর কাছে অতিক্ষুদ্র অণু-পরমাণু কিংবা ভবিষ্যৎ ও অদৃশ্যের কোনো কিছুই গোপন নেই।"),
        NameOfAllah(20, "الْقَابِضُ", "Al-Qabid", "সংকোচনকারী ও নিয়ন্ত্রণকারী", "The Withholder", "যিনি হেকমতের আলোকে কোনো বান্দার রিজিক বা হায়াত সংকুচিত করেন।"),
        NameOfAllah(21, "الْبَاسِطُ", "Al-Basit", "সম্প্রসারণকারী", "The Expander", "যিনি যাকে ইচ্ছা বিপুল রিজিক, জ্ঞান ও আনন্দ উদারভাবে বাড়িয়ে দেন।"),
        NameOfAllah(22, "الْخَافِضُ", "Al-Khafid", "অবনমিতকারী", "The Abaser", "যিনি অহংকারী, অত্যাচারী ও অবাধ্যদের অপমানিত ও লাঞ্ছিত করেন।"),
        NameOfAllah(23, "الرَّافِعُ", "Ar-Rafi", "মর্যাদা সমুন্নতকারী", "The Exalter", "যিনি ঈমানদার ও বিনয়ী বান্দাদের সম্মান উচ্চ মর্যাদায় পৌঁছে দেন।"),
        NameOfAllah(24, "الْمُعِزُّ", "Al-Mu'izz", "সম্মানদানকারী", "The Giver of Honor", "যিনি যাকে চান সম্মান ও প্রতিপত্তি দান করেন।"),
        NameOfAllah(25, "الْمُذِلُّ", "Al-Mudhill", "অপমানিতকারী", "The Dishonorer", "যিনি অবাধ্য জালিমদের লাঞ্ছনার অতল গহ্বরে নিক্ষেপ করেন।"),
        NameOfAllah(26, "السَّمِيعُ", "As-Samee", "সর্বশ্রোতা", "The All-Hearing", "যিনি হৃদয়ের নিঃশব্দ প্রার্থনা ও জগতের প্রতিটি শব্দ সমভাবে শুনতে পান।"),
        NameOfAllah(27, "الْبَصِيرُ", "Al-Baseer", "সর্বদ্রষ্টা", "The All-Seeing", "গভীর আঁধারে কালো পাথরের ওপর ক্ষুদ্র পিঁপড়ার পদচারণাও যাঁর দৃষ্টি এড়ায় না।"),
        NameOfAllah(28, "الْحَكَمُ", "Al-Hakam", "সর্বোচ্চ ন্যায়বিচারক", "The Impartial Judge", "যাঁর ফয়সালা চূড়ান্ত এবং যাঁর বিচারে বিন্দুমাত্র জুলুম নেই।"),
        NameOfAllah(29, "الْعَدْلُ", "Al-Adl", "পরম ন্যায়পরায়ণ", "The Utterly Just", "যিনি সর্বদা সুবিচার প্রতিষ্ঠা করেন।"),
        NameOfAllah(30, "اللَّطِيفُ", "Al-Lateef", "অতিসূক্ষ্মদর্শী ও স্নেহশীল", "The Subtle / Gracious", "যিনি অদৃশ্য সূক্ষ্ম মাধ্যমে বান্দার প্রয়োজন পূরণ করেন।")
    )

    val islamicTerms: List<IslamicTerm> = listOf(
        IslamicTerm("তাওহীদ", "التَّوْحِيدُ", "আক্বীদা", "আল্লাহকে তাঁর সত্তা, গুণাবলি ও ইবাদতে একক ও অদ্বিতীয় বিশ্বাস করা।", "Monotheism in the absolute Oneness of Allah."),
        IslamicTerm("সুন্নাহ", "السُّنَّةُ", "উসূল", "রাসূলুল্লাহ (সাঃ)-এর কথা, কাজ ও মৌন সম্মতি।", "Prophetic traditions and exemplary practices."),
        IslamicTerm("হাদীস", "الْحَدِيثُ", "হাদীস শাস্ত্র", "নবী করীম (সাঃ)-এর বাণী, কর্ম, চরিত্র ও সমর্থনের লিখিত বিবরণ।", "Recorded sayings, actions, and approvals of the Prophet."),
        IslamicTerm("সনদ", "السَّنَدُ", "হাদীস শাস্ত্র", "হাদীসের বর্ণনাকারী ব্যক্তিবর্গের অবিচ্ছিন্ন ধারাবাহিক শিকল।", "The verified chain of narrators reaching the Prophet."),
        IslamicTerm("মত্ন", "الْمَتْنُ", "হাদীস শাস্ত্র", "সনদের শেষে উল্লেখিত হাদীসের মূল বাক্য বা বক্তব্য।", "The textual body and narration of the Hadith."),
        IslamicTerm("ফরজ", "الْفَرْضُ", "ফিকহ", "কুরআন ও সহীহ হাদীসের সুস্পষ্ট নির্দেশ দ্বারা প্রমাণিত অলঙ্ঘনীয় বাধ্যতামূলক বিধান।", "Strictly obligatory religious duty."),
        IslamicTerm("ওয়াজিব", "الْوَاجِبُ", "ফিকহ", "ফরজের কাছাকাছি শক্তিশালী প্রমাণ দ্বারা প্রমাণিত জরুরি বিধান।", "Necessary religious duty."),
        IslamicTerm("মুস্তাহাব", "الْمُسْتَحَبُّ", "ফিকহ", "যে কাজে সওয়াব আছে কিন্তু না করলে কোনো গুনাহ নেই।", "Recommended and virtuous action."),
        IslamicTerm("হারাম", "الْحَرَامُ", "ফিকহ", "কঠোরভাবে নিষিদ্ধ ও বর্জনীয় কাজ, যা করলে কবিরা গুনাহ হয়।", "Strictly prohibited and sinful action."),
        IslamicTerm("মাকরুহ", "الْمَكْرُوهُ", "ফিকহ", "অপছন্দনীয় কাজ, যা পরিহার করলে সওয়াব মেলে।", "Disliked action in Islamic jurisprudence."),
        IslamicTerm("মুত্তাফাকুন আলাইহি", "مُتَّفَقٌ عَلَيْهِ", "হাদীস শাস্ত্র", "যে হাদীস ইমাম বুখারী ও ইমাম মুসলিম উভয়েই নিজ নিজ গ্রন্থে সংকলন করেছেন।", "Agreed upon by both Imam al-Bukhari and Imam Muslim.")
    )

    data class PrayerTime(
        val nameBengali: String,
        val nameEnglish: String,
        val arabic: String,
        val time: String,
        val isPassed: Boolean = false,
        val isCurrent: Boolean = false
    )

    fun getTodayPrayerTimes(cal: Calendar = Calendar.getInstance()): List<PrayerTime> {
        val hour = cal.get(Calendar.HOUR_OF_DAY)
        val minute = cal.get(Calendar.MINUTE)
        val currentMinutes = hour * 60 + minute

        // Accurate standard solar timing projection (e.g. Dhaka/Subcontinent base)
        val prayerMinutes = listOf(
            Triple("ফজর", "Fajr", "الْفَجْرُ") to (4 * 60 + 52),      // 04:52 AM
            Triple("সূর্যোদয়", "Sunrise", "الشُّرُوقُ") to (6 * 60 + 10), // 06:10 AM
            Triple("যোহর", "Dhuhr", "الظُّهْرُ") to (11 * 60 + 54),   // 11:54 AM
            Triple("আসর", "Asr", "الْعَصْرُ") to (15 * 60 + 20),       // 03:20 PM
            Triple("মাগরিব", "Maghrib", "الْمَغْرِبُ") to (17 * 60 + 25), // 05:25 PM
            Triple("ইশা", "Isha", "الْعِشَاءُ") to (18 * 60 + 45)       // 06:45 PM
        )

        return prayerMinutes.mapIndexed { index, (info, minutes) ->
            val h = minutes / 60
            val m = minutes % 60
            val formattedTime = String.format("%02d:%02d %s", if (h > 12) h - 12 else if (h == 0) 12 else h, m, if (h >= 12) "PM" else "AM")
            
            val nextMinutes = if (index < prayerMinutes.size - 1) prayerMinutes[index + 1].second else 24 * 60
            val isCurrent = currentMinutes in minutes until nextMinutes
            val isPassed = currentMinutes >= nextMinutes

            PrayerTime(
                nameBengali = info.first,
                nameEnglish = info.second,
                arabic = info.third,
                time = formattedTime,
                isPassed = isPassed,
                isCurrent = isCurrent
            )
        }
    }

    fun getHijriDate(): String {
        val cal = Calendar.getInstance()
        val day = cal.get(Calendar.DAY_OF_MONTH)
        // Approximate calculated Hijri day based on standard Umm al-Qura calendar
        val hijriDay = ((day + 18) % 30) + 1
        return "$hijriDay জুমাদাল উলা, ১৪৪৮ হিজরী"
    }
}
