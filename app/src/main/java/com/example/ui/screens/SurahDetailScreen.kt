package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.Ayah
import com.example.data.model.BookmarkType
import com.example.ui.components.AppTopBar
import com.example.ui.theme.*
import com.example.viewmodel.MainViewModel
import com.example.viewmodel.QuranReadingMode
import com.example.viewmodel.ReadingTheme

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun SurahDetailScreen(
    viewModel: MainViewModel,
    onBack: () -> Unit
) {
    BackHandler { onBack() }

    val context = LocalContext.current
    val surah by viewModel.selectedSurah.collectAsState()
    val ayahs by viewModel.selectedSurahAyahs.collectAsState()
    val readingMode by viewModel.readingMode.collectAsState()
    val readingTheme by viewModel.readingTheme.collectAsState()
    val arabicFontSize by viewModel.arabicFontSize.collectAsState()
    val translationFontSize by viewModel.translationFontSize.collectAsState()
    val playerState by viewModel.audioPlayer.playerState.collectAsState()
    val bookmarks by viewModel.repository.bookmarks.collectAsState()

    var showSettingsSheet by remember { mutableStateOf(false) }
    var selectedAyahForTafsir by remember { mutableStateOf<Ayah?>(null) }

    // Theme background and text colors
    val (screenBg, cardBg, textColor) = when (readingTheme) {
        ReadingTheme.LIGHT -> Triple(IvoryBackground, IvorySurface, TextPrimary)
        ReadingTheme.DARK -> Triple(DarkBackground, DarkSurface, DarkTextPrimary)
        ReadingTheme.SEPIA -> Triple(SepiaBackground, SepiaSurface, SepiaText)
    }

    Scaffold(
        topBar = {
            AppTopBar(
                title = "${surah.bengaliName} (${surah.arabicName})",
                subtitle = "${surah.englishName} • ${surah.totalAyahs} আয়াত • ${if (surah.revelationType == "Makki") "মাক্কী" else "মাদানী"}",
                showBackButton = true,
                onBackClick = onBack,
                onSettingsClick = { showSettingsSheet = true }
            )
        },
        containerColor = screenBg,
        modifier = Modifier.testTag("surah_detail_screen")
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Reading Mode Quick Selector Pills
            ScrollableTabRow(
                selectedTabIndex = readingMode.ordinal,
                edgePadding = 12.dp,
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = EmeraldPrimary,
                divider = {}
            ) {
                QuranReadingMode.values().forEach { mode ->
                    Tab(
                        selected = readingMode == mode,
                        onClick = { viewModel.setReadingMode(mode) },
                        text = {
                            Text(
                                text = mode.titleBengali,
                                fontSize = 12.sp,
                                fontWeight = if (readingMode == mode) FontWeight.Bold else FontWeight.Normal
                            )
                        }
                    )
                }
            }

            // Surah Audio & Header Bar
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 6.dp),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = EmeraldPrimary.copy(alpha = 0.08f))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = {
                                if (ayahs.isNotEmpty()) {
                                    viewModel.audioPlayer.playAyah(
                                        surahNumber = surah.number,
                                        ayahNumber = 1,
                                        surahName = surah.bengaliName,
                                        audioUrl = viewModel.audioUrlFor(surah.number, 1)
                                    )
                                }
                            },
                            modifier = Modifier.size(36.dp)
                        ) {
                            Icon(
                                imageVector = if (playerState.isPlaying && playerState.currentSurahNumber == surah.number) Icons.Default.PauseCircle else Icons.Default.PlayCircle,
                                contentDescription = "Play Surah Audio",
                                tint = EmeraldPrimary,
                                modifier = Modifier.size(32.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(
                                text = "সূরা তিলাওয়াত শুনুন",
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold, color = EmeraldPrimary)
                            )
                            Text(
                                text = "ক্বারী: মিশারী রাশিদ আল-আফাসী",
                                style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            )
                        }
                    }

                    Row {
                        IconButton(
                            onClick = { viewModel.audioPlayer.toggleRepeatAyah() },
                            modifier = Modifier.size(32.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.RepeatOne,
                                contentDescription = "Repeat Ayah",
                                tint = if (playerState.isRepeatAyah) EmeraldPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        IconButton(
                            onClick = { showSettingsSheet = true },
                            modifier = Modifier.size(32.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.FormatSize,
                                contentDescription = "Reading Settings",
                                tint = EmeraldPrimary
                            )
                        }
                    }
                }
            }

            // Verses Content
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 14.dp),
                contentPadding = PaddingValues(top = 8.dp, bottom = 96.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Surah Introduction Card
                if (surah.introductionBengali.isNotBlank()) {
                    item {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(containerColor = cardBg)
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text(
                                    text = "সূরার পরিচিতি ও ফজিলত",
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold, color = EmeraldPrimary)
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = surah.introductionBengali,
                                    style = MaterialTheme.typography.bodySmall.copy(lineHeight = 18.sp, color = textColor)
                                )
                            }
                        }
                    }
                }

                // Bismillah Banner (unless Surah At-Tawbah 9)
                if (surah.number != 9) {
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 12.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ",
                                fontFamily = ArabicQuranFontFamily,
                                fontSize = (arabicFontSize + 2).sp,
                                color = EmeraldPrimary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                // Verses according to reading mode
                if (readingMode == QuranReadingMode.ARABIC_ONLY) {
                    // Continuous Arabic text with elegant Tajweed verse markers
                    item {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(containerColor = cardBg),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                ayahs.forEach { ayah ->
                                    val isCurrentPlaying = playerState.isPlaying && playerState.currentAyahNumber == ayah.ayahNumber && playerState.currentSurahNumber == surah.number

                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(if (isCurrentPlaying) EmeraldContainer.copy(alpha = 0.5f) else Color.Transparent)
                                            .clickable {
                                                viewModel.audioPlayer.playAyah(
                                                    surahNumber = surah.number,
                                                    ayahNumber = ayah.ayahNumber,
                                                    surahName = surah.bengaliName,
                                                    audioUrl = viewModel.audioUrlFor(surah.number, ayah.ayahNumber)
                                                )
                                            }
                                            .padding(vertical = 8.dp, horizontal = 6.dp),
                                        horizontalArrangement = Arrangement.End,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = ayah.arabicText,
                                            fontFamily = ArabicQuranFontFamily,
                                            fontSize = arabicFontSize.sp,
                                            lineHeight = (arabicFontSize * 1.6f).sp,
                                            textAlign = TextAlign.End,
                                            color = if (isCurrentPlaying) EmeraldDark else textColor,
                                            modifier = Modifier.weight(1f)
                                        )

                                        Spacer(modifier = Modifier.width(8.dp))

                                        // Verse Number Ornament
                                        Box(
                                            modifier = Modifier
                                                .size(28.dp)
                                                .clip(CircleShape)
                                                .border(1.dp, GoldDark, CircleShape),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                text = "${ayah.ayahNumber}",
                                                fontSize = 11.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = GoldDark
                                            )
                                        }
                                    }
                                    Divider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f))
                                }
                            }
                        }
                    }
                } else {
                    // Verse by Verse Card (Arabic + Bengali, Arabic + English, or Word-by-Word)
                    items(ayahs, key = { it.ayahNumber }) { ayah ->
                        val isPlaying = playerState.isPlaying && playerState.currentAyahNumber == ayah.ayahNumber && playerState.currentSurahNumber == surah.number
                        val reference = "কুরআন ${surah.number}:${ayah.ayahNumber}"
                        val isSaved = bookmarks.any { it.reference == reference }

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(
                                    width = if (isPlaying) 1.5.dp else 0.dp,
                                    color = if (isPlaying) GoldAccent else Color.Transparent,
                                    shape = RoundedCornerShape(14.dp)
                                ),
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (isPlaying) EmeraldContainer.copy(alpha = 0.35f) else cardBg
                            ),
                            elevation = CardDefaults.cardElevation(defaultElevation = 1.5.dp)
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                // Top Verse Action Bar
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Surface(
                                        color = EmeraldContainer,
                                        shape = RoundedCornerShape(8.dp)
                                    ) {
                                        Text(
                                            text = "${surah.number}:${ayah.ayahNumber}",
                                            style = MaterialTheme.typography.labelSmall.copy(
                                                fontWeight = FontWeight.Bold,
                                                color = EmeraldPrimary
                                            ),
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }

                                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                        // Play Ayah
                                        IconButton(
                                            onClick = {
                                                viewModel.audioPlayer.playAyah(
                                                    surahNumber = surah.number,
                                                    ayahNumber = ayah.ayahNumber,
                                                    surahName = surah.bengaliName,
                                                    audioUrl = viewModel.audioUrlFor(surah.number, ayah.ayahNumber)
                                                )
                                            },
                                            modifier = Modifier.size(32.dp)
                                        ) {
                                            Icon(
                                                imageVector = if (isPlaying) Icons.Default.PauseCircle else Icons.Default.PlayCircleOutline,
                                                contentDescription = "Play Verse",
                                                tint = EmeraldPrimary,
                                                modifier = Modifier.size(20.dp)
                                            )
                                        }

                                        // Tafsir Dialog
                                        IconButton(
                                            onClick = { selectedAyahForTafsir = ayah },
                                            modifier = Modifier.size(32.dp)
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.MenuBook,
                                                contentDescription = "Tafsir",
                                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                                modifier = Modifier.size(18.dp)
                                            )
                                        }

                                        // Bookmark
                                        IconButton(
                                            onClick = {
                                                viewModel.toggleBookmark(
                                                    type = BookmarkType.AYAH,
                                                    title = "${surah.bengaliName}: ${ayah.ayahNumber}",
                                                    reference = reference,
                                                    excerpt = ayah.bengaliTranslation
                                                )
                                                Toast.makeText(context, if (isSaved) "বুকমার্ক থেকে সরানো হয়েছে" else "বুকমার্কে সংরক্ষিত হয়েছে", Toast.LENGTH_SHORT).show()
                                            },
                                            modifier = Modifier.size(32.dp)
                                        ) {
                                            Icon(
                                                imageVector = if (isSaved) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                                                contentDescription = "Bookmark",
                                                tint = if (isSaved) GoldDark else MaterialTheme.colorScheme.onSurfaceVariant,
                                                modifier = Modifier.size(18.dp)
                                            )
                                        }

                                        // Copy
                                        IconButton(
                                            onClick = {
                                                val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                                                val textToCopy = "${ayah.arabicText}\n${ayah.bengaliTranslation}\n(${surah.bengaliName}: ${ayah.ayahNumber})"
                                                clipboard.setPrimaryClip(ClipData.newPlainText("Ayah", textToCopy))
                                                Toast.makeText(context, "আয়াত কপি করা হয়েছে", Toast.LENGTH_SHORT).show()
                                            },
                                            modifier = Modifier.size(32.dp)
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.ContentCopy,
                                                contentDescription = "Copy Ayah",
                                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                                modifier = Modifier.size(18.dp)
                                            )
                                        }
                                    }
                                }

                                Spacer(modifier = Modifier.height(10.dp))

                                // Arabic Ayah Text
                                Text(
                                    text = ayah.arabicText,
                                    fontFamily = ArabicQuranFontFamily,
                                    fontSize = arabicFontSize.sp,
                                    lineHeight = (arabicFontSize * 1.55f).sp,
                                    textAlign = TextAlign.End,
                                    modifier = Modifier.fillMaxWidth(),
                                    color = textColor
                                )

                                Spacer(modifier = Modifier.height(10.dp))

                                // Word by Word Breakdown (if Mode is WORD_BY_WORD)
                                if (readingMode == QuranReadingMode.WORD_BY_WORD && ayah.words.isNotEmpty()) {
                                    Text(
                                        text = "শব্দ বিশ্লেষণ ও ব্যাকরণ:",
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, color = EmeraldPrimary),
                                        modifier = Modifier.padding(bottom = 6.dp)
                                    )

                                    FlowRow(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                        verticalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        ayah.words.forEach { word ->
                                            Surface(
                                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
                                                shape = RoundedCornerShape(8.dp)
                                            ) {
                                                Column(
                                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
                                                    horizontalAlignment = Alignment.CenterHorizontally
                                                ) {
                                                    Text(
                                                        text = word.arabic,
                                                        fontFamily = ArabicQuranFontFamily,
                                                        fontSize = 18.sp,
                                                        fontWeight = FontWeight.Bold,
                                                        color = EmeraldDark
                                                    )
                                                    Text(
                                                        text = word.bengali,
                                                        fontSize = 12.sp,
                                                        fontWeight = FontWeight.Medium,
                                                        color = textColor
                                                    )
                                                    Text(
                                                        text = word.english,
                                                        fontSize = 10.sp,
                                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                                    )
                                                }
                                            }
                                        }
                                    }
                                    Spacer(modifier = Modifier.height(8.dp))
                                }

                                // Bengali Translation
                                if (readingMode == QuranReadingMode.ARABIC_BENGALI || readingMode == QuranReadingMode.WORD_BY_WORD) {
                                    Text(
                                        text = ayah.bengaliTranslation,
                                        style = MaterialTheme.typography.bodyMedium.copy(
                                            fontSize = translationFontSize.sp,
                                            lineHeight = (translationFontSize * 1.5f).sp,
                                            fontWeight = FontWeight.Normal,
                                            color = textColor
                                        )
                                    )
                                }

                                // English Translation
                                if (readingMode == QuranReadingMode.ARABIC_ENGLISH || readingMode == QuranReadingMode.WORD_BY_WORD) {
                                    if (readingMode == QuranReadingMode.WORD_BY_WORD) Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = ayah.englishTranslation,
                                        style = MaterialTheme.typography.bodySmall.copy(
                                            fontSize = (translationFontSize - 2f).sp,
                                            lineHeight = ((translationFontSize - 2f) * 1.4f).sp,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    // Reading Settings Bottom Sheet
    if (showSettingsSheet) {
        ModalBottomSheet(
            onDismissRequest = { showSettingsSheet = false },
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 12.dp)
            ) {
                Text(
                    text = "পঠন ও ফন্ট সেটিংস (Reading Settings)",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = EmeraldPrimary)
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Theme Mode Selector
                Text(text = "থিম মুড:", style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    ReadingTheme.values().forEach { theme ->
                        val selected = readingTheme == theme
                        OutlinedButton(
                            onClick = { viewModel.setReadingTheme(theme) },
                            colors = ButtonDefaults.outlinedButtonColors(
                                containerColor = if (selected) EmeraldPrimary else Color.Transparent,
                                contentColor = if (selected) Color.White else MaterialTheme.colorScheme.onSurface
                            ),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(text = theme.label, fontSize = 11.sp, maxLines = 1)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Arabic Font Size
                Text(
                    text = "আরবি ফন্ট সাইজ: ${arabicFontSize.toInt()}sp",
                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium)
                )
                Slider(
                    value = arabicFontSize,
                    onValueChange = { viewModel.setArabicFontSize(it) },
                    valueRange = 20f..44f,
                    colors = SliderDefaults.colors(thumbColor = EmeraldPrimary, activeTrackColor = EmeraldPrimary)
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Translation Font Size
                Text(
                    text = "অনুবাদ ফন্ট সাইজ: ${translationFontSize.toInt()}sp",
                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium)
                )
                Slider(
                    value = translationFontSize,
                    onValueChange = { viewModel.setTranslationFontSize(it) },
                    valueRange = 13f..24f,
                    colors = SliderDefaults.colors(thumbColor = EmeraldPrimary, activeTrackColor = EmeraldPrimary)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = { showSettingsSheet = false },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("সম্পন্ন")
                }

                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }

    // Tafsir Dialog
    if (selectedAyahForTafsir != null) {
        val ayah = selectedAyahForTafsir!!
        AlertDialog(
            onDismissRequest = { selectedAyahForTafsir = null },
            title = {
                Text(
                    text = "তাফসীর ও শানে নুযূল (${surah.bengaliName}: ${ayah.ayahNumber})",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = EmeraldPrimary)
                )
            },
            text = {
                Column {
                    Text(
                        text = ayah.arabicText,
                        fontFamily = ArabicQuranFontFamily,
                        fontSize = 20.sp,
                        textAlign = TextAlign.End,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = ayah.bengaliTranslation,
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = ayah.tafsirBengali.ifEmpty { "এই আয়াতের বিশদ নির্ভরযোগ্য তাফসীর শীঘ্রই সংরক্ষিত অফলাইন ডেটাবেসে সংযুক্ত হবে ইনশাআল্লাহ।" },
                        style = MaterialTheme.typography.bodySmall.copy(lineHeight = 20.sp)
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = { selectedAyahForTafsir = null }) {
                    Text("বন্ধ করুন", color = EmeraldPrimary, fontWeight = FontWeight.Bold)
                }
            }
        )
    }
}
