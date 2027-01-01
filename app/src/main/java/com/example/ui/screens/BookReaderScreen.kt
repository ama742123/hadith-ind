package com.example.ui.screens

import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.BookmarkType
import com.example.ui.components.AppTopBar
import com.example.ui.theme.*
import com.example.viewmodel.MainViewModel

@Composable
fun BookReaderScreen(
    viewModel: MainViewModel,
    onBack: () -> Unit
) {
    BackHandler { onBack() }

    val context = LocalContext.current
    val book by viewModel.selectedBook.collectAsState()
    val currentChapterIndex by viewModel.selectedBookChapterIndex.collectAsState()
    val chapters = book.chapters
    val currentChapter = if (currentChapterIndex in chapters.indices) chapters[currentChapterIndex] else chapters.first()

    var fontSize by remember { mutableStateOf(16f) }
    var showEnglishContent by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            AppTopBar(
                title = book.titleBengali,
                subtitle = "অধ্যায় ${currentChapter.chapterNumber}: ${currentChapter.titleBengali}",
                showBackButton = true,
                onBackClick = onBack,
                onBookmarkClick = {
                    viewModel.toggleBookmark(
                        type = BookmarkType.BOOK,
                        title = "${book.titleBengali} - অধ্যায় ${currentChapter.chapterNumber}",
                        reference = "${book.titleBengali}: অধ্যায় ${currentChapter.chapterNumber}",
                        excerpt = currentChapter.titleBengali
                    )
                    Toast.makeText(context, "বুকমার্কে সংরক্ষিত হয়েছে", Toast.LENGTH_SHORT).show()
                }
            )
        },
        containerColor = IvoryBackground,
        modifier = Modifier.testTag("book_reader_screen")
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Chapter Selector Tabs
            ScrollableTabRow(
                selectedTabIndex = currentChapterIndex,
                edgePadding = 16.dp,
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = EmeraldPrimary,
                divider = {}
            ) {
                chapters.forEachIndexed { index, chapter ->
                    Tab(
                        selected = currentChapterIndex == index,
                        onClick = { viewModel.selectBookChapter(index) },
                        text = {
                            Text(
                                text = "অধ্যায় ${chapter.chapterNumber}",
                                fontWeight = if (currentChapterIndex == index) FontWeight.Bold else FontWeight.Normal,
                                fontSize = 12.sp
                            )
                        }
                    )
                }
            }

            // Reader Controls Bar
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 6.dp),
                shape = RoundedCornerShape(10.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("ফন্ট সাইজ:", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        IconButton(onClick = { if (fontSize > 13f) fontSize -= 1f }) {
                            Icon(imageVector = Icons.Default.Remove, contentDescription = "Smaller", modifier = Modifier.size(16.dp))
                        }
                        Text("${fontSize.toInt()}sp", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        IconButton(onClick = { if (fontSize < 24f) fontSize += 1f }) {
                            Icon(imageVector = Icons.Default.Add, contentDescription = "Larger", modifier = Modifier.size(16.dp))
                        }
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("ইংরেজি সারসংক্ষেপ", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Switch(
                            checked = showEnglishContent,
                            onCheckedChange = { showEnglishContent = it },
                            modifier = Modifier.padding(start = 6.dp)
                        )
                    }
                }
            }

            // Chapter Content
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                contentPadding = PaddingValues(top = 8.dp, bottom = 96.dp)
            ) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = IvorySurface),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(modifier = Modifier.padding(18.dp)) {
                            Surface(
                                color = EmeraldContainer,
                                shape = RoundedCornerShape(6.dp)
                            ) {
                                Text(
                                    text = "অধ্যায় ${currentChapter.chapterNumber}",
                                    color = EmeraldPrimary,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 11.sp,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = currentChapter.titleBengali,
                                style = MaterialTheme.typography.titleLarge.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = TextPrimary
                                )
                            )

                            if (currentChapter.titleEnglish.isNotBlank()) {
                                Text(
                                    text = currentChapter.titleEnglish,
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = TextSecondary
                                    )
                                )
                            }

                            Spacer(modifier = Modifier.height(14.dp))
                            Divider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                            Spacer(modifier = Modifier.height(14.dp))

                            // Main Bengali Text
                            Text(
                                text = currentChapter.contentBengali,
                                style = MaterialTheme.typography.bodyLarge.copy(
                                    fontSize = fontSize.sp,
                                    lineHeight = (fontSize * 1.6f).sp,
                                    color = TextPrimary
                                )
                            )

                            // Optional English Content
                            if (showEnglishContent && currentChapter.contentEnglish.isNotBlank()) {
                                Spacer(modifier = Modifier.height(16.dp))
                                Card(
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = CardDefaults.cardColors(containerColor = EmeraldContainer.copy(alpha = 0.4f)),
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Column(modifier = Modifier.padding(12.dp)) {
                                        Text(
                                            text = "English Summary:",
                                            style = MaterialTheme.typography.labelMedium.copy(
                                                fontWeight = FontWeight.Bold,
                                                color = EmeraldDark
                                            )
                                        )
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = currentChapter.contentEnglish,
                                            style = MaterialTheme.typography.bodyMedium.copy(
                                                fontSize = (fontSize - 2f).sp,
                                                lineHeight = ((fontSize - 2f) * 1.4f).sp,
                                                color = TextPrimary
                                            )
                                        )
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(20.dp))
                            Divider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                            Spacer(modifier = Modifier.height(16.dp))

                            // Prev / Next Chapter Buttons
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Button(
                                    onClick = {
                                        if (currentChapterIndex > 0) {
                                            viewModel.selectBookChapter(currentChapterIndex - 1)
                                        }
                                    },
                                    enabled = currentChapterIndex > 0,
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Previous")
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("পূর্ববর্তী অধ্যায়")
                                }

                                Button(
                                    onClick = {
                                        if (currentChapterIndex < chapters.size - 1) {
                                            viewModel.selectBookChapter(currentChapterIndex + 1)
                                        }
                                    },
                                    enabled = currentChapterIndex < chapters.size - 1,
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Text("পরবর্তী অধ্যায়")
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Icon(imageVector = Icons.Default.ArrowForward, contentDescription = "Next")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
