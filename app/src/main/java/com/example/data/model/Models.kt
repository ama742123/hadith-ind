package com.example.data.model

data class Surah(
    val number: Int,
    val arabicName: String,
    val englishName: String,
    val bengaliName: String,
    val englishMeaning: String,
    val bengaliMeaning: String,
    val totalAyahs: Int,
    val revelationType: String, // "Makki" or "Madani"
    val revelationOrder: Int,
    val rukus: Int = 1,
    val introductionBengali: String = "",
    val introductionEnglish: String = ""
)

data class WordDetail(
    val arabic: String,
    val bengali: String,
    val english: String,
    val grammar: String = ""
)

data class Ayah(
    val surahNumber: Int,
    val ayahNumber: Int,
    val arabicText: String,
    val bengaliTranslation: String,
    val englishTranslation: String,
    val audioUrl: String = "",
    val tafsirBengali: String = "",
    val tafsirEnglish: String = "",
    val words: List<WordDetail> = emptyList()
)

data class HadithCollection(
    val id: String,
    val nameEnglish: String,
    val nameBengali: String,
    val nameArabic: String,
    val compiler: String,
    val compilerDeathYear: String,
    val totalHadiths: Int,
    val description: String,
    val authenticGradeRate: String
)

enum class HadithGrade(val label: String, val bengaliLabel: String) {
    SAHIH("Sahih (Authentic)", "সহীহ (বিশুদ্ধ)"),
    HASAN("Hasan (Good)", "হাসান (উত্তম)"),
    DAIF("Da'if (Weak)", "যইফ (দুর্বল)"),
    MUTAWATIR("Mutawatir", "মুতাওয়াতির")
}

data class Hadith(
    val id: String,
    val collectionId: String,
    val collectionName: String,
    val bookNumber: Int,
    val bookName: String,
    val chapterName: String,
    val hadithNumber: Int,
    val narrator: String,
    val arabicText: String,
    val bengaliTranslation: String,
    val englishTranslation: String,
    val grade: HadithGrade,
    val gradingAuthority: String,
    val reference: String,
    val commentaryBengali: String = "",
    val topicTags: List<String> = emptyList()
)

data class BookChapter(
    val chapterNumber: Int,
    val titleBengali: String,
    val titleEnglish: String,
    val contentBengali: String,
    val contentEnglish: String
)

data class IslamicBook(
    val id: String,
    val titleBengali: String,
    val titleEnglish: String,
    val titleArabic: String,
    val author: String,
    val publisher: String,
    val category: String,
    val description: String,
    val chapters: List<BookChapter>
)

data class DuaItem(
    val id: String,
    val category: String,
    val titleBengali: String,
    val titleEnglish: String,
    val arabicText: String,
    val transliteration: String,
    val bengaliMeaning: String,
    val englishMeaning: String,
    val reference: String,
    val targetCount: Int = 1,
    val virtue: String = ""
)

data class NameOfAllah(
    val number: Int,
    val arabic: String,
    val transliteration: String,
    val bengaliMeaning: String,
    val englishMeaning: String,
    val explanation: String
)

data class IslamicTerm(
    val term: String,
    val arabic: String,
    val category: String,
    val definitionBengali: String,
    val definitionEnglish: String
)

data class Bookmark(
    val id: String,
    val type: BookmarkType,
    val title: String,
    val reference: String,
    val excerpt: String,
    val timestamp: Long = System.currentTimeMillis(),
    val note: String = ""
)

enum class BookmarkType(val label: String) {
    AYAH("Ayah"),
    HADITH("Hadith"),
    BOOK("Book"),
    DUA("Dua")
}

data class HifzRecord(
    val surahNumber: Int,
    val ayahsMemorized: Int,
    val totalAyahs: Int,
    val lastRevisedTimestamp: Long = System.currentTimeMillis(),
    val status: String = "In Progress" // "Memorized", "In Progress", "Needs Revision"
)
