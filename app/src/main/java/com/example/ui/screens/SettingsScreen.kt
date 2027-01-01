package com.example.ui.screens

import android.content.Intent
import android.net.Uri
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
import com.example.ui.components.AppTopBar
import com.example.ui.theme.*
import com.example.viewmodel.MainViewModel
import com.example.viewmodel.ReadingTheme

@Composable
fun SettingsScreen(
    viewModel: MainViewModel,
    onBack: () -> Unit
) {
    BackHandler { onBack() }

    val context = LocalContext.current
    val appLanguage by viewModel.appLanguage.collectAsState()
    val readingTheme by viewModel.readingTheme.collectAsState()
    val arabicFontSize by viewModel.arabicFontSize.collectAsState()
    val translationFontSize by viewModel.translationFontSize.collectAsState()
    val defaultReciter by viewModel.defaultReciter.collectAsState()

    var dailyReminderEnabled by remember { mutableStateOf(true) }
    var showAboutDialog by remember { mutableStateOf(false) }
    var showLicensesDialog by remember { mutableStateOf(false) }
    var reciterMenuExpanded by remember { mutableStateOf(false) }

    val languages = listOf("বাংলা", "English", "العربية (Arabic)", "हिन्दी (Hindi)", "ଓଡ଼ିଆ (Odia)", "मराठी (Marathi)")

    Scaffold(
        topBar = {
            AppTopBar(
                title = "সেটিংস ও তথ্য",
                subtitle = "হাদিস ইন্দ • সংস্করণ ১.০.০",
                showBackButton = true,
                onBackClick = onBack
            )
        },
        containerColor = MaterialTheme.colorScheme.background,
        modifier = Modifier.testTag("settings_screen")
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(top = 12.dp, bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Language Selection
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.5.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(imageVector = Icons.Default.Language, contentDescription = "Language", tint = EmeraldPrimary)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "অ্যাপের ভাষা (Language): $appLanguage",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            languages.take(3).forEach { lang ->
                                OutlinedButton(
                                    onClick = { viewModel.setAppLanguage(lang) },
                                    colors = ButtonDefaults.outlinedButtonColors(
                                        containerColor = if (appLanguage == lang) EmeraldPrimary else Color.Transparent,
                                        contentColor = if (appLanguage == lang) Color.White else MaterialTheme.colorScheme.onSurface
                                    ),
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text(text = lang, fontSize = 11.sp, maxLines = 1)
                                }
                            }
                        }
                    }
                }
            }

            // Theme Mode
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.5.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(imageVector = Icons.Default.Palette, contentDescription = "Theme", tint = EmeraldPrimary)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "পঠন থিম মুড (Theme Mode)",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            ReadingTheme.values().forEach { theme ->
                                val isSelected = readingTheme == theme
                                OutlinedButton(
                                    onClick = { viewModel.setReadingTheme(theme) },
                                    colors = ButtonDefaults.outlinedButtonColors(
                                        containerColor = if (isSelected) EmeraldPrimary else Color.Transparent,
                                        contentColor = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface
                                    ),
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text(text = theme.label, fontSize = 11.sp, maxLines = 1)
                                }
                            }
                        }
                    }
                }
            }

            // Font Sizes
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.5.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(imageVector = Icons.Default.FormatSize, contentDescription = "Font Sizes", tint = EmeraldPrimary)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "ফন্ট সাইজ সমন্বয় (Typography)",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                            )
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "আরবি তিলাওয়াত ফন্ট: ${arabicFontSize.toInt()}sp",
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium)
                        )
                        Slider(
                            value = arabicFontSize,
                            onValueChange = { viewModel.setArabicFontSize(it) },
                            valueRange = 20f..44f,
                            colors = SliderDefaults.colors(thumbColor = EmeraldPrimary, activeTrackColor = EmeraldPrimary)
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "অনুবাদ ফন্ট: ${translationFontSize.toInt()}sp",
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium)
                        )
                        Slider(
                            value = translationFontSize,
                            onValueChange = { viewModel.setTranslationFontSize(it) },
                            valueRange = 13f..24f,
                            colors = SliderDefaults.colors(thumbColor = EmeraldPrimary, activeTrackColor = EmeraldPrimary)
                        )
                    }
                }
            }

            // Default Reciter Audio
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.5.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(imageVector = Icons.Default.RecordVoiceOver, contentDescription = "Reciter", tint = EmeraldPrimary)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "ডিফল্ট কুরআন ক্বারী (Default Reciter)",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Box {
                            OutlinedButton(
                                onClick = { reciterMenuExpanded = true },
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(10.dp),
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = GoldDark)
                            ) {
                                Text(
                                    text = defaultReciter,
                                    modifier = Modifier.weight(1f),
                                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold)
                                )
                                Icon(imageVector = Icons.Default.ArrowDropDown, contentDescription = "ক্বারী নির্বাচন")
                            }
                            DropdownMenu(
                                expanded = reciterMenuExpanded,
                                onDismissRequest = { reciterMenuExpanded = false },
                                modifier = Modifier.fillMaxWidth(0.92f)
                            ) {
                                viewModel.availableReciters.forEach { reciter ->
                                    DropdownMenuItem(
                                        text = { Text(reciter.name) },
                                        onClick = {
                                            viewModel.setDefaultReciter(reciter.name)
                                            reciterMenuExpanded = false
                                        },
                                        trailingIcon = {
                                            if (defaultReciter == reciter.name) {
                                                Icon(Icons.Default.Check, contentDescription = "নির্বাচিত")
                                            }
                                        }
                                    )
                                }
                            }
                        }
                        Text(
                            text = "তেলাওয়াতের কারী নির্বাচন করুন। আপনার পছন্দ সংরক্ষিত থাকবে।",
                            style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.onSurfaceVariant)
                        )
                    }
                }
            }

            // Notification / Daily Reminder
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.5.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                            Icon(imageVector = Icons.Default.NotificationsActive, contentDescription = "Notifications", tint = EmeraldPrimary)
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = "দৈনিক কুরআন ও হাদীস অনুস্মারক",
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold)
                                )
                                Text(
                                    text = "নিয়মিত অধ্যয়নের আধ্যাত্মিক প্রেরণা",
                                    style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.onSurfaceVariant)
                                )
                            }
                        }
                        Switch(
                            checked = dailyReminderEnabled,
                            onCheckedChange = { dailyReminderEnabled = it }
                        )
                    }
                }
            }

            // Contact Support (MANDATORY: support.hadith@gmail.com)
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            val intent = Intent(Intent.ACTION_SENDTO).apply {
                                data = Uri.parse("mailto:support.hadith@gmail.com")
                                putExtra(Intent.EXTRA_SUBJECT, "Hadith Ind Support")
                                putExtra(Intent.EXTRA_TEXT, "আসসালামু আলাইকুম,\n\nহাদিস ইন্দ অ্যাপ সম্পর্কিত আমার মতামত/পরামর্শ:\n")
                            }
                            try {
                                context.startActivity(Intent.createChooser(intent, "হাদিস ইন্দ সহায়তায় ইমেইল করুন"))
                            } catch (e: Exception) {
                                Toast.makeText(
                                    context,
                                    "আপনার ডিভাইসে কোনো উপযুক্ত ইমেইল অ্যাপ পাওয়া যায়নি। অনুগ্রহ করে support.hadith@gmail.com এ ইমেইল পাঠান।",
                                    Toast.LENGTH_LONG
                                ).show()
                            }
                        }
                        .testTag("contact_support_card"),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = EmeraldPrimary.copy(alpha = 0.08f)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(imageVector = Icons.Default.Email, contentDescription = "Support", tint = EmeraldPrimary)
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "যোগাযোগ ও পরামর্শ (Contact Support)",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = EmeraldPrimary)
                            )
                            Text(
                                text = "support.hadith@gmail.com • যেকোনো সংশোধন বা পরামর্শ পাঠাতে স্পর্শ করুন",
                                style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.onSurfaceVariant)
                            )
                        }
                        Icon(imageVector = Icons.Default.ChevronRight, contentDescription = "Send Email", tint = EmeraldPrimary)
                    }
                }
            }

            // About Hadith Ind & Open Source Licenses
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = { showAboutDialog = true },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(imageVector = Icons.Default.Info, contentDescription = "About", modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("অ্যাপ পরিচিতি", fontSize = 12.sp)
                    }

                    OutlinedButton(
                        onClick = { showLicensesDialog = true },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(imageVector = Icons.Default.Security, contentDescription = "License", modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("উৎস ও লাইসেন্স", fontSize = 12.sp)
                    }
                }
            }
        }
    }

    if (showAboutDialog) {
        AlertDialog(
            onDismissRequest = { showAboutDialog = false },
            title = {
                Text(
                    text = "হাদিস ইন্দ (Hadith Ind)",
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold, color = EmeraldPrimary)
                )
            },
            text = {
                Column {
                    Text(
                        text = "Hadith Ind একটি পূর্ণাঙ্গ, আধুনিক ও প্রামাণ্য ইসলামিক ডিজিটাল লাইব্রেরি। এতে পবিত্র কুরআনের ১১৪টি সূরা, আরবি তিলাওয়াত, বিশুদ্ধ বাংলা ও ইংরেজি অনুবাদ, সহীহ হাদীসের প্রধান সংকলনসমূহ, ইসলামিক কিতাব এবং দৈনন্দিন দো'আ-দরূদ সন্নিবেশিত রয়েছে।",
                        style = MaterialTheme.typography.bodyMedium.copy(lineHeight = 22.sp)
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "সংস্করণ: ১.০.০\nসাপোর্ট: support.hadith@gmail.com",
                        style = MaterialTheme.typography.labelSmall.copy(color = GoldDark, fontWeight = FontWeight.Bold)
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = { showAboutDialog = false },
                    colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary)
                ) {
                    Text("ঠিক আছে")
                }
            }
        )
    }

    if (showLicensesDialog) {
        AlertDialog(
            onDismissRequest = { showLicensesDialog = false },
            title = {
                Text(
                    text = "উৎস, কপিরাইট ও লাইসেন্সিং নীতি",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = EmeraldPrimary)
                )
            },
            text = {
                Column {
                    Text(
                        text = "১. পবিত্র কুরআন আরবি পাঠ: King Fahd Quran Complex / Tanzil.net Uthmani Script (Public Domain).\n\n২. বাংলা অনুবাদ: ইসলামিক ফাউন্ডেশন বাংলাদেশ ও মাওলানা মহিউদ্দীন খান (রহ.)।\n\n৩. ইংরেজি অনুবাদ: Saheeh International.\n\n৪. অডিও তিলাওয়াত: EveryAyah ওপেন অডিও ডেটাবেস (ক্বারী মিশারী রাশিদ আল-আফাসী)।\n\n৫. হাদীস রেফারেন্স ও মান: দারুসসালাম প্রকাশনী, শায়খ নাসিরুদ্দীন আল-আলবানী (রহ.) ও প্রামাণ্য হাদীস গ্রন্থসমূহ।",
                        style = MaterialTheme.typography.bodySmall.copy(lineHeight = 18.sp)
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = { showLicensesDialog = false },
                    colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary)
                ) {
                    Text("বুঝেছি")
                }
            }
        )
    }
}
