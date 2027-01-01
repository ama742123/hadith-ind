package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.datasource.HadithData
import com.example.data.datasource.IslamicBookData
import com.example.data.datasource.QuranData
import com.example.data.model.*
import com.example.data.repository.IslamicRepository
import com.example.data.repository.SearchResults
import com.example.service.AudioPlayerManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

enum class QuranReadingMode(val label: String, val titleBengali: String) {
    ARABIC_BENGALI("Arabic + Bengali", "আরবি + বাংলা অনুবাদ"),
    ARABIC_ONLY("Arabic Only", "শুধুমাত্র আরবি তিলাওয়াত"),
    ARABIC_ENGLISH("Arabic + English", "আরবি + ইংরেজি অনুবাদ"),
    WORD_BY_WORD("Word by Word", "শব্দার্থে কুরআন বিশ্লেষণ")
}

enum class ReadingTheme(val label: String) {
    LIGHT("আইভরি লাইট"),
    DARK("ডার্ক নাইট"),
    SEPIA("সেপিয়া পেপার")
}

class MainViewModel(application: Application) : AndroidViewModel(application) {

    val repository = IslamicRepository()
    val audioPlayer = AudioPlayerManager(application.applicationContext)

    // Reading Settings
    private val preferences = application.getSharedPreferences("hadith_ind_settings", Application.MODE_PRIVATE)

    private val _readingMode = MutableStateFlow(
        runCatching { QuranReadingMode.valueOf(preferences.getString("reading_mode", QuranReadingMode.ARABIC_BENGALI.name)!!) }
            .getOrDefault(QuranReadingMode.ARABIC_BENGALI)
    )
    val readingMode: StateFlow<QuranReadingMode> = _readingMode.asStateFlow()

    private val _readingTheme = MutableStateFlow(
        runCatching { ReadingTheme.valueOf(preferences.getString("reading_theme", ReadingTheme.LIGHT.name)!!) }
            .getOrDefault(ReadingTheme.LIGHT)
    )
    val readingTheme: StateFlow<ReadingTheme> = _readingTheme.asStateFlow()

    private val _arabicFontSize = MutableStateFlow(preferences.getFloat("arabic_font_size", 28f).coerceIn(18f, 48f))
    val arabicFontSize: StateFlow<Float> = _arabicFontSize.asStateFlow()

    private val _translationFontSize = MutableStateFlow(preferences.getFloat("translation_font_size", 16f).coerceIn(12f, 32f))
    val translationFontSize: StateFlow<Float> = _translationFontSize.asStateFlow()

    private val _appLanguage = MutableStateFlow(preferences.getString("app_language", "বাংলা") ?: "বাংলা")
    val appLanguage: StateFlow<String> = _appLanguage.asStateFlow()

    data class ReciterOption(val name: String, val folder: String)

    val availableReciters = listOf(
        ReciterOption("মিশারী রাশিদ আল-আফাসী (Mishary Rashid Alafasy)", "Alafasy_128kbps"),
        ReciterOption("আব্দুর রহমান আস-সুদাইস (Abdurrahmaan As-Sudais)", "Abdurrahmaan_As-Sudais_192kbps"),
        ReciterOption("মাহের আল-মুয়াইকলী (Maher Al Muaiqly)", "MaherAlMuaiqly128kbps"),
        ReciterOption("আব্দুল বাসিত আবদুস সামাদ (Abdul Basit)", "Abdul_Basit_Murattal_192kbps"),
        ReciterOption("হানি আর-রিফাই (Hani Rifai)", "Hani_Rifai_192kbps")
    )
    private val defaultReciterName = availableReciters.first().name
    private val savedReciterName = preferences.getString("default_reciter", defaultReciterName) ?: defaultReciterName
    private val _defaultReciter = MutableStateFlow(
        availableReciters.firstOrNull { it.name == savedReciterName }?.name ?: defaultReciterName
    )
    val defaultReciter: StateFlow<String> = _defaultReciter.asStateFlow()

    fun setDefaultReciter(name: String) {
        val selected = availableReciters.firstOrNull { it.name == name } ?: availableReciters.first()
        _defaultReciter.value = selected.name
        audioPlayer.setReciterName(selected.name)
        preferences.edit().putString("default_reciter", selected.name).apply()
    }

    fun audioUrlFor(surahNumber: Int, ayahNumber: Int): String {
        val folder = availableReciters.firstOrNull { it.name == _defaultReciter.value }?.folder
            ?: availableReciters.first().folder
        return "https://everyayah.com/data/$folder/${String.format("%03d%03d", surahNumber, ayahNumber)}.mp3"
    }

    // Navigation and Active Selection State
    private val _selectedSurah = MutableStateFlow<Surah>(QuranData.allSurahs.first())
    val selectedSurah: StateFlow<Surah> = _selectedSurah.asStateFlow()

    private val _selectedSurahAyahs = MutableStateFlow<List<Ayah>>(QuranData.getAyahsForSurah(1))
    val selectedSurahAyahs: StateFlow<List<Ayah>> = _selectedSurahAyahs.asStateFlow()

    private val _selectedHadithCollection = MutableStateFlow<HadithCollection>(HadithData.collections.first())
    val selectedHadithCollection: StateFlow<HadithCollection> = _selectedHadithCollection.asStateFlow()

    private val _selectedHadith = MutableStateFlow<Hadith>(HadithData.sampleHadiths.first())
    val selectedHadith: StateFlow<Hadith> = _selectedHadith.asStateFlow()

    private val _selectedBook = MutableStateFlow<IslamicBook>(IslamicBookData.books.first())
    val selectedBook: StateFlow<IslamicBook> = _selectedBook.asStateFlow()

    private val _selectedBookChapterIndex = MutableStateFlow(0)
    val selectedBookChapterIndex: StateFlow<Int> = _selectedBookChapterIndex.asStateFlow()

    // Tasbih counters for Duas
    private val _tasbihCounts = MutableStateFlow<Map<String, Int>>(emptyMap())
    val tasbihCounts: StateFlow<Map<String, Int>> = _tasbihCounts.asStateFlow()

    // Search state
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _searchResults = MutableStateFlow(SearchResults())
    val searchResults: StateFlow<SearchResults> = _searchResults.asStateFlow()

    init {
        audioPlayer.setReciterName(_defaultReciter.value)
        audioPlayer.setOnAyahCompletedListener { surahNum, ayahNum ->
            val ayahs = _selectedSurahAyahs.value
            val nextIndex = ayahs.indexOfFirst { it.ayahNumber == ayahNum } + 1
            if (nextIndex in ayahs.indices) {
                val nextAyah = ayahs[nextIndex]
                audioPlayer.playAyah(
                    surahNumber = nextAyah.surahNumber,
                    ayahNumber = nextAyah.ayahNumber,
                    surahName = _selectedSurah.value.bengaliName,
                    audioUrl = audioUrlFor(nextAyah.surahNumber, nextAyah.ayahNumber)
                )
            }
        }
    }

    fun setReadingMode(mode: QuranReadingMode) {
        _readingMode.value = mode
        preferences.edit().putString("reading_mode", mode.name).apply()
    }

    fun setReadingTheme(theme: ReadingTheme) {
        _readingTheme.value = theme
        preferences.edit().putString("reading_theme", theme.name).apply()
    }

    fun setArabicFontSize(size: Float) {
        val safeSize = size.coerceIn(18f, 48f)
        _arabicFontSize.value = safeSize
        preferences.edit().putFloat("arabic_font_size", safeSize).apply()
    }

    fun setTranslationFontSize(size: Float) {
        val safeSize = size.coerceIn(12f, 32f)
        _translationFontSize.value = safeSize
        preferences.edit().putFloat("translation_font_size", safeSize).apply()
    }

    fun setAppLanguage(lang: String) {
        _appLanguage.value = lang
        preferences.edit().putString("app_language", lang).apply()
    }

    fun selectSurah(surah: Surah) {
        _selectedSurah.value = surah
        _selectedSurahAyahs.value = QuranData.getAyahsForSurah(surah.number)
        repository.updateLastRead(surah.number, 1)
    }

    fun selectSurahByNumber(number: Int) {
        val surah = QuranData.allSurahs.find { it.number == number } ?: QuranData.allSurahs.first()
        selectSurah(surah)
    }

    fun selectHadithCollection(collection: HadithCollection) {
        _selectedHadithCollection.value = collection
    }

    fun selectHadith(hadith: Hadith) {
        _selectedHadith.value = hadith
    }

    fun selectBook(book: IslamicBook) {
        _selectedBook.value = book
        _selectedBookChapterIndex.value = 0
    }

    fun selectBookChapter(index: Int) {
        _selectedBookChapterIndex.value = index
    }

    fun incrementTasbih(duaId: String, targetCount: Int) {
        val current = _tasbihCounts.value.toMutableMap()
        val count = current.getOrDefault(duaId, 0) + 1
        current[duaId] = if (count > targetCount && targetCount > 1) 1 else count
        _tasbihCounts.value = current
    }

    fun resetTasbih(duaId: String) {
        val current = _tasbihCounts.value.toMutableMap()
        current[duaId] = 0
        _tasbihCounts.value = current
    }

    fun performSearch(query: String) {
        _searchQuery.value = query
        viewModelScope.launch {
            _searchResults.value = repository.searchAll(query)
        }
    }

    fun toggleBookmark(
        type: BookmarkType,
        title: String,
        reference: String,
        excerpt: String,
        note: String = ""
    ) {
        if (repository.isBookmarked(reference)) {
            val item = repository.bookmarks.value.find { it.reference == reference }
            if (item != null) repository.removeBookmark(item.id)
        } else {
            repository.addBookmark(
                Bookmark(
                    id = "bm_${System.currentTimeMillis()}",
                    type = type,
                    title = title,
                    reference = reference,
                    excerpt = excerpt,
                    note = note
                )
            )
        }
    }

    override fun onCleared() {
        super.onCleared()
        audioPlayer.release()
    }
}
