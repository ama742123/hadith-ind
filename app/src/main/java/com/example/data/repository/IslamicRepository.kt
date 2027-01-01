package com.example.data.repository

import com.example.data.datasource.DuaData
import com.example.data.datasource.HadithData
import com.example.data.datasource.IslamicBookData
import com.example.data.datasource.IslamicFeaturesData
import com.example.data.datasource.QuranData
import com.example.data.model.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class IslamicRepository {

    // Bookmarks and Favorites state
    private val _bookmarks = MutableStateFlow<List<Bookmark>>(
        listOf(
            Bookmark(
                id = "b1",
                type = BookmarkType.AYAH,
                title = "সূরা আল-ফাতিহা: ১",
                reference = "কুরআন ১:১",
                excerpt = "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ - পরম করুণাময়, অসীম দয়ালু আল্লাহর নামে।",
                note = "প্রতিটি শুভ কাজের প্রারম্ভের মূল ভিত্তি।"
            ),
            Bookmark(
                id = "b2",
                type = BookmarkType.HADITH,
                title = "সহীহুল বুখারী: ১",
                reference = "সহীহ বুখারী ১",
                excerpt = "إِنَّمَا الأَعْمَالُ بِالنِّيَّاتِ - সমস্ত কাজ নিয়তের ওপর নির্ভরশীল।",
                note = "ইখলাস ও আন্তরিকতার পরম শিক্ষা।"
            ),
            Bookmark(
                id = "b3",
                type = BookmarkType.DUA,
                title = "সাইয়্যিদুল ইস্তিগফার",
                reference = "সহীহ বুখারী ৬৩০৬",
                excerpt = "اللَّهُمَّ أَنْتَ رَبِّي لاَ إِلَهَ إِلاَّ أَنْتَ...",
                note = "সকাল ও সন্ধ্যার দৈনন্দিন প্রধান যিকর।"
            )
        )
    )
    val bookmarks: StateFlow<List<Bookmark>> = _bookmarks.asStateFlow()

    // Last read tracker
    private val _lastReadSurah = MutableStateFlow(1)
    val lastReadSurah: StateFlow<Int> = _lastReadSurah.asStateFlow()

    private val _lastReadAyah = MutableStateFlow(1)
    val lastReadAyah: StateFlow<Int> = _lastReadAyah.asStateFlow()

    // Hifz Memorization Records
    private val _hifzRecords = MutableStateFlow<Map<Int, HifzRecord>>(
        mapOf(
            1 to HifzRecord(1, 7, 7, System.currentTimeMillis(), "Memorized"),
            112 to HifzRecord(112, 4, 4, System.currentTimeMillis(), "Memorized"),
            113 to HifzRecord(113, 5, 5, System.currentTimeMillis(), "Memorized"),
            114 to HifzRecord(114, 6, 6, System.currentTimeMillis(), "Memorized"),
            67 to HifzRecord(67, 12, 30, System.currentTimeMillis(), "In Progress")
        )
    )
    val hifzRecords: StateFlow<Map<Int, HifzRecord>> = _hifzRecords.asStateFlow()

    fun updateLastRead(surahNumber: Int, ayahNumber: Int) {
        _lastReadSurah.value = surahNumber
        _lastReadAyah.value = ayahNumber
    }

    fun addBookmark(bookmark: Bookmark) {
        val current = _bookmarks.value.toMutableList()
        current.removeAll { it.reference == bookmark.reference }
        current.add(0, bookmark)
        _bookmarks.value = current
    }

    fun removeBookmark(id: String) {
        _bookmarks.value = _bookmarks.value.filter { it.id != id }
    }

    fun isBookmarked(reference: String): Boolean {
        return _bookmarks.value.any { it.reference == reference }
    }

    fun updateHifzProgress(surahNumber: Int, ayahsMemorized: Int, totalAyahs: Int) {
        val current = _hifzRecords.value.toMutableMap()
        val status = if (ayahsMemorized >= totalAyahs) "Memorized" else "In Progress"
        current[surahNumber] = HifzRecord(
            surahNumber = surahNumber,
            ayahsMemorized = ayahsMemorized,
            totalAyahs = totalAyahs,
            lastRevisedTimestamp = System.currentTimeMillis(),
            status = status
        )
        _hifzRecords.value = current
    }

    // Unified global search
    fun searchAll(query: String): SearchResults {
        if (query.isBlank()) return SearchResults()
        val q = query.trim().lowercase()

        val matchingSurahs = QuranData.allSurahs.filter {
            it.arabicName.contains(q, ignoreCase = true) ||
            it.bengaliName.contains(q, ignoreCase = true) ||
            it.englishName.contains(q, ignoreCase = true) ||
            it.bengaliMeaning.contains(q, ignoreCase = true) ||
            it.number.toString() == q
        }

        val matchingAyahs = mutableListOf<Ayah>()
        QuranData.surahAyahsMap.values.forEach { ayahs ->
            ayahs.forEach { ayah ->
                if (ayah.arabicText.contains(q) ||
                    ayah.bengaliTranslation.contains(q, ignoreCase = true) ||
                    ayah.englishTranslation.contains(q, ignoreCase = true)
                ) {
                    matchingAyahs.add(ayah)
                }
            }
        }

        val matchingHadiths = HadithData.sampleHadiths.filter {
            it.arabicText.contains(q) ||
            it.bengaliTranslation.contains(q, ignoreCase = true) ||
            it.englishTranslation.contains(q, ignoreCase = true) ||
            it.narrator.contains(q, ignoreCase = true) ||
            it.collectionName.contains(q, ignoreCase = true) ||
            it.reference.contains(q, ignoreCase = true) ||
            it.topicTags.any { tag -> tag.contains(q, ignoreCase = true) }
        }

        val matchingBooks = IslamicBookData.books.filter {
            it.titleBengali.contains(q, ignoreCase = true) ||
            it.titleEnglish.contains(q, ignoreCase = true) ||
            it.author.contains(q, ignoreCase = true) ||
            it.category.contains(q, ignoreCase = true)
        }

        val matchingDuas = DuaData.duas.filter {
            it.titleBengali.contains(q, ignoreCase = true) ||
            it.arabicText.contains(q) ||
            it.transliteration.contains(q, ignoreCase = true) ||
            it.bengaliMeaning.contains(q, ignoreCase = true) ||
            it.category.contains(q, ignoreCase = true)
        }

        val matchingTerms = IslamicFeaturesData.islamicTerms.filter {
            it.term.contains(q, ignoreCase = true) ||
            it.arabic.contains(q) ||
            it.definitionBengali.contains(q, ignoreCase = true)
        }

        return SearchResults(
            surahs = matchingSurahs,
            ayahs = matchingAyahs,
            hadiths = matchingHadiths,
            books = matchingBooks,
            duas = matchingDuas,
            terms = matchingTerms
        )
    }
}

data class SearchResults(
    val surahs: List<Surah> = emptyList(),
    val ayahs: List<Ayah> = emptyList(),
    val hadiths: List<Hadith> = emptyList(),
    val books: List<IslamicBook> = emptyList(),
    val duas: List<DuaItem> = emptyList(),
    val terms: List<IslamicTerm> = emptyList()
) {
    val totalCount: Int
        get() = surahs.size + ayahs.size + hadiths.size + books.size + duas.size + terms.size
}
