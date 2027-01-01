package com.example.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.datasource.QuranData
import com.example.data.model.Surah
import com.example.ui.components.AppScreen
import com.example.ui.theme.*
import com.example.viewmodel.MainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuranScreen(
    viewModel: MainViewModel,
    onNavigate: (AppScreen) -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedFilterIndex by remember { mutableStateOf(0) } // 0: All, 1: Makki, 2: Madani
    val filters = listOf("সকল ১১৪ সূরা", "মাক্কী সূরা (৮৬)", "মাদানী সূরা (২৮)")

    val filteredSurahs = remember(searchQuery, selectedFilterIndex) {
        QuranData.allSurahs.filter { surah ->
            val matchesFilter = when (selectedFilterIndex) {
                1 -> surah.revelationType == "Makki"
                2 -> surah.revelationType == "Madani"
                else -> true
            }
            val matchesQuery = if (searchQuery.isBlank()) true else {
                val q = searchQuery.trim().lowercase()
                surah.bengaliName.contains(q, ignoreCase = true) ||
                surah.englishName.contains(q, ignoreCase = true) ||
                surah.arabicName.contains(q) ||
                surah.bengaliMeaning.contains(q, ignoreCase = true) ||
                surah.number.toString() == q
            }
            matchesFilter && matchesQuery
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .testTag("quran_screen")
    ) {
        // Search TextField
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .testTag("quran_search_field"),
            placeholder = { Text("সূরার নাম বা নম্বর দিয়ে খুঁজুন (যেমন: ফাতিহা, 1, কাহফ)...") },
            leadingIcon = {
                Icon(imageVector = Icons.Default.Search, contentDescription = "Search Surah", tint = EmeraldPrimary)
            },
            trailingIcon = {
                if (searchQuery.isNotEmpty()) {
                    IconButton(onClick = { searchQuery = "" }) {
                        Icon(imageVector = Icons.Default.Clear, contentDescription = "Clear Search")
                    }
                }
            },
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = EmeraldPrimary,
                unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant
            ),
            singleLine = true
        )

        // Filter Chips
        ScrollableTabRow(
            selectedTabIndex = selectedFilterIndex,
            edgePadding = 16.dp,
            containerColor = Color.Transparent,
            contentColor = EmeraldPrimary,
            divider = {}
        ) {
            filters.forEachIndexed { index, title ->
                Tab(
                    selected = selectedFilterIndex == index,
                    onClick = { selectedFilterIndex = index },
                    text = {
                        Text(
                            text = title,
                            fontWeight = if (selectedFilterIndex == index) FontWeight.Bold else FontWeight.Normal,
                            fontSize = 13.sp
                        )
                    }
                )
            }
        }

        // Surah List
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(top = 8.dp, bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(filteredSurahs, key = { it.number }) { surah ->
                SurahListItemCard(
                    surah = surah,
                    onClick = {
                        viewModel.selectSurah(surah)
                        onNavigate(AppScreen.SURAH_DETAIL)
                    },
                    onQuickPlay = {
                        val ayahs = QuranData.getAyahsForSurah(surah.number)
                        if (ayahs.isNotEmpty()) {
                            viewModel.audioPlayer.playAyah(
                                surahNumber = surah.number,
                                ayahNumber = 1,
                                surahName = surah.bengaliName,
                                audioUrl = viewModel.audioUrlFor(surah.number, 1)
                            )
                        }
                    }
                )
            }
        }
    }
}

@Composable
fun SurahListItemCard(
    surah: Surah,
    onClick: () -> Unit,
    onQuickPlay: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .testTag("surah_item_${surah.number}"),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.5.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                // Number Emblem
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(EmeraldContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "${surah.number}",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = EmeraldPrimary
                        )
                    )
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column {
                    Text(
                        text = surah.bengaliName,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    )
                    Text(
                        text = "${surah.englishName} • ${surah.bengaliMeaning}",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        modifier = Modifier.padding(top = 2.dp)
                    ) {
                        Surface(
                            color = if (surah.revelationType == "Makki") GoldAccent.copy(alpha = 0.2f) else EmeraldPrimary.copy(alpha = 0.15f),
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Text(
                                text = if (surah.revelationType == "Makki") "মাক্কী" else "মাদানী",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = if (surah.revelationType == "Makki") GoldDark else EmeraldPrimary,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                        Text(
                            text = "${surah.totalAyahs} আয়াত",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        )
                    }
                }
            }

            // Arabic Calligraphy Name and Quick Play
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = surah.arabicName,
                    fontFamily = ArabicQuranFontFamily,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = EmeraldPrimary,
                    modifier = Modifier.padding(end = 8.dp)
                )

                IconButton(
                    onClick = onQuickPlay,
                    modifier = Modifier.testTag("quick_play_surah_${surah.number}")
                ) {
                    Icon(
                        imageVector = Icons.Default.PlayCircleOutline,
                        contentDescription = "Play Surah Recitation",
                        tint = EmeraldPrimary,
                        modifier = Modifier.size(28.dp)
                    )
                }
            }
        }
    }
}
