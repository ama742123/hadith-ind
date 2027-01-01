package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.AppScreen
import com.example.ui.theme.*

@Composable
fun MoreScreen(
    onNavigate: (AppScreen) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .testTag("more_screen"),
        contentPadding = PaddingValues(top = 16.dp, bottom = 96.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            Text(
                text = "অন্যান্য ইসলামিক সেবা ও টুলস",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                ),
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
            )
        }

        item {
            MoreMenuCard(
                title = "নামাজের সময়সূচী ও কিবলা কম্পাস",
                subtitle = "দৈনিক ৫ ওয়াক্তের সময় ও কিবলা দিকনির্দেশনা",
                icon = Icons.Default.AccessTime,
                iconBg = Color(0xFFE0F2F1),
                iconTint = Color(0xFF00796B),
                onClick = { onNavigate(AppScreen.PRAYER_TIMES) }
            )
        }

        item {
            MoreMenuCard(
                title = "আসমাউল হুসনা (আল্লাহর ৯৯টি গুণবাচক নাম)",
                subtitle = "আরবি, বাংলা অর্থ, ইংরেজি ও ফজিলত",
                icon = Icons.Default.Star,
                iconBg = Color(0xFFFFF8E1),
                iconTint = Color(0xFFFFA000),
                onClick = { onNavigate(AppScreen.NAMES_OF_ALLAH) }
            )
        }

        item {
            MoreMenuCard(
                title = "হিফয ট্র্যাকার ও রিভিশন প্ল্যানার",
                subtitle = "কুরআন মুখস্থ করার দৈনিক অগ্রগতি ও লক্ষ্যমাত্রা",
                icon = Icons.Default.CheckCircle,
                iconBg = Color(0xFFE8F5E9),
                iconTint = Color(0xFF2E7D32),
                onClick = { onNavigate(AppScreen.HIFZ_TRACKER) }
            )
        }

        item {
            MoreMenuCard(
                title = "বুকমার্ক ও সংরক্ষিত তালিকা",
                subtitle = "সংরক্ষিত আয়াত, হাদীস, কিতাব ও ব্যক্তিগত নোট",
                icon = Icons.Default.Bookmark,
                iconBg = Color(0xFFEDE7F6),
                iconTint = Color(0xFF512DA8),
                onClick = { onNavigate(AppScreen.BOOKMARKS) }
            )
        }

        item {
            MoreMenuCard(
                title = "অ্যাপ সেটিংস ও কাস্টমাইজেশন",
                subtitle = "ভাষা, ফন্ট সাইজ, থিম ও সহায়তা",
                icon = Icons.Default.Settings,
                iconBg = Color(0xFFECEFF1),
                iconTint = Color(0xFF455A64),
                onClick = { onNavigate(AppScreen.SETTINGS) }
            )
        }
    }
}

@Composable
fun MoreMenuCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    iconBg: Color,
    iconTint: Color,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.5.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(iconBg),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = iconTint,
                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                )
            }

            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = "Open",
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
