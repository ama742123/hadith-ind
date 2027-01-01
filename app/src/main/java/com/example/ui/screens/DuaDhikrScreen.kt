package com.example.ui.screens

import android.content.Context
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.widget.Toast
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
import com.example.data.datasource.DuaData
import com.example.data.model.BookmarkType
import com.example.data.model.DuaItem
import com.example.ui.components.AppScreen
import com.example.ui.theme.*
import com.example.viewmodel.MainViewModel

@Composable
fun DuaDhikrScreen(
    viewModel: MainViewModel,
    onNavigate: (AppScreen) -> Unit
) {
    val context = LocalContext.current
    var selectedCategoryIndex by remember { mutableStateOf(0) }
    val categories = DuaData.categories

    val filteredDuas = remember(selectedCategoryIndex) {
        if (selectedCategoryIndex == 0) {
            DuaData.duas
        } else {
            val selectedCat = categories[selectedCategoryIndex]
            DuaData.duas.filter { it.category == selectedCat }
        }
    }

    val tasbihCounts by viewModel.tasbihCounts.collectAsState()
    val bookmarks by viewModel.repository.bookmarks.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .testTag("dua_dhikr_screen")
    ) {
        // Category Filter Tabs
        ScrollableTabRow(
            selectedTabIndex = selectedCategoryIndex,
            edgePadding = 16.dp,
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = EmeraldPrimary,
            divider = {}
        ) {
            categories.forEachIndexed { index, cat ->
                Tab(
                    selected = selectedCategoryIndex == index,
                    onClick = { selectedCategoryIndex = index },
                    text = {
                        Text(
                            text = cat,
                            fontSize = 13.sp,
                            fontWeight = if (selectedCategoryIndex == index) FontWeight.Bold else FontWeight.Normal
                        )
                    }
                )
            }
        }

        // Dua List
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(top = 10.dp, bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(filteredDuas, key = { it.id }) { dua ->
                val count = tasbihCounts.getOrDefault(dua.id, 0)
                val isBookmarked = bookmarks.any { it.reference == dua.reference }

                DuaItemCard(
                    dua = dua,
                    currentCount = count,
                    isBookmarked = isBookmarked,
                    onCountClick = {
                        viewModel.incrementTasbih(dua.id, dua.targetCount)
                        // Trigger light haptic vibration
                        try {
                            val vibrator = context.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
                            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                                vibrator.vibrate(VibrationEffect.createOneShot(30, VibrationEffect.DEFAULT_AMPLITUDE))
                            } else {
                                @Suppress("DEPRECATION")
                                vibrator.vibrate(30)
                            }
                        } catch (_: Exception) {}
                    },
                    onResetCount = { viewModel.resetTasbih(dua.id) },
                    onBookmarkClick = {
                        viewModel.toggleBookmark(
                            type = BookmarkType.DUA,
                            title = dua.titleBengali,
                            reference = dua.reference,
                            excerpt = dua.arabicText
                        )
                        Toast.makeText(context, if (isBookmarked) "বুকমার্ক সরানো হয়েছে" else "সংরক্ষিত হয়েছে", Toast.LENGTH_SHORT).show()
                    }
                )
            }
        }
    }
}

@Composable
fun DuaItemCard(
    dua: DuaItem,
    currentCount: Int,
    isBookmarked: Boolean,
    onCountClick: () -> Unit,
    onResetCount: () -> Unit,
    onBookmarkClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("dua_item_${dua.id}"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Header: Category & Bookmark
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
                        text = dua.category,
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = EmeraldPrimary
                        ),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }

                IconButton(
                    onClick = onBookmarkClick,
                    modifier = Modifier.size(32.dp)
                ) {
                    Icon(
                        imageVector = if (isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                        contentDescription = "Bookmark",
                        tint = if (isBookmarked) GoldDark else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Title
            Text(
                text = dua.titleBengali,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Arabic Text
            Text(
                text = dua.arabicText,
                fontFamily = ArabicQuranFontFamily,
                fontSize = 22.sp,
                lineHeight = 36.sp,
                textAlign = TextAlign.End,
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Pronunciation
            Text(
                text = "উচ্চারণ: ${dua.transliteration}",
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = GoldDark,
                    fontWeight = FontWeight.Medium,
                    lineHeight = 22.sp
                )
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Bengali Meaning
            Text(
                text = "অর্থ: ${dua.bengaliMeaning}",
                style = MaterialTheme.typography.bodyMedium.copy(
                    lineHeight = 22.sp,
                    color = MaterialTheme.colorScheme.onSurface
                )
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Reference & Virtue
            Text(
                text = "উৎস: ${dua.reference}",
                style = MaterialTheme.typography.labelSmall.copy(
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            )

            if (dua.virtue.isNotBlank()) {
                Spacer(modifier = Modifier.height(6.dp))
                Surface(
                    color = GoldAccent.copy(alpha = 0.15f),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "ফজিলত: ${dua.virtue}",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = GoldDark,
                            fontWeight = FontWeight.Medium
                        ),
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))
            Divider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
            Spacer(modifier = Modifier.height(12.dp))

            // Interactive Tasbih Tap Counter Bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "পাঠ লক্ষ্যমাত্রা: ${dua.targetCount} বার",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )
                    if (currentCount > 0) {
                        IconButton(
                            onClick = onResetCount,
                            modifier = Modifier
                                .padding(start = 6.dp)
                                .size(24.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Refresh,
                                contentDescription = "Reset Counter",
                                tint = MaterialTheme.colorScheme.error,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }

                // Interactive Tap Pill / Button
                Button(
                    onClick = onCountClick,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (currentCount >= dua.targetCount && dua.targetCount > 1) SahihGreen else EmeraldPrimary
                    ),
                    modifier = Modifier.testTag("tasbih_counter_${dua.id}")
                ) {
                    Icon(
                        imageVector = Icons.Default.TouchApp,
                        contentDescription = "Count",
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "গণনা: $currentCount / ${dua.targetCount}",
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }
            }
        }
    }
}
