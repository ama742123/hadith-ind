package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.datasource.IslamicFeaturesData
import com.example.ui.components.AppTopBar
import com.example.ui.theme.*
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun PrayerTimesScreen(
    onBack: () -> Unit
) {
    BackHandler { onBack() }

    val prayerTimes = remember { IslamicFeaturesData.getTodayPrayerTimes() }
    val hijriDate = remember { IslamicFeaturesData.getHijriDate() }
    var selectedMethod by remember { mutableStateOf("University of Islamic Sciences, Karachi (হানাফী/সাবকন্টিনেন্ট)") }

    Scaffold(
        topBar = {
            AppTopBar(
                title = "নামাজের সময়সূচী ও কিবলা",
                subtitle = hijriDate,
                showBackButton = true,
                onBackClick = onBack
            )
        },
        containerColor = MaterialTheme.colorScheme.background,
        modifier = Modifier.testTag("prayer_times_screen")
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(top = 12.dp, bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Visual Qibla Direction Compass Card
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "কিবলা কম্পাস (পবিত্র কা'বা অভিমুখ)",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = EmeraldPrimary
                            )
                        )
                        Text(
                            text = "কাবার আনুমানিক কোণ: ২৭৫° পশ্চিম (ভারত-বাংলাদেশ অঞ্চল)",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        // Custom Canvas Compass Dial
                        Box(
                            modifier = Modifier
                                .size(160.dp)
                                .clip(CircleShape)
                                .background(EmeraldContainer.copy(alpha = 0.4f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Canvas(modifier = Modifier.fillMaxSize().padding(12.dp)) {
                                val center = Offset(size.width / 2, size.height / 2)
                                val radius = size.width / 2

                                // Compass circle
                                drawCircle(
                                    color = EmeraldPrimary,
                                    radius = radius,
                                    style = Stroke(width = 3.dp.toPx())
                                )

                                // Qibla Angle (~275 degrees, West-North-West)
                                val qiblaAngleRad = Math.toRadians(275.0 - 90.0)
                                val arrowEnd = Offset(
                                    x = (center.x + (radius - 16.dp.toPx()) * cos(qiblaAngleRad)).toFloat(),
                                    y = (center.y + (radius - 16.dp.toPx()) * sin(qiblaAngleRad)).toFloat()
                                )

                                // Draw needle to Qibla
                                drawLine(
                                    color = GoldDark,
                                    start = center,
                                    end = arrowEnd,
                                    strokeWidth = 6.dp.toPx()
                                )

                                // Center pin
                                drawCircle(
                                    color = EmeraldPrimary,
                                    radius = 7.dp.toPx()
                                )
                            }

                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Icon(
                                    imageVector = Icons.Default.Navigation,
                                    contentDescription = "Qibla Heading",
                                    tint = GoldDark,
                                    modifier = Modifier.size(28.dp)
                                )
                                Text(
                                    text = "কিবলা ২৭৫°",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = EmeraldDark
                                    )
                                )
                            }
                        }
                    }
                }
            }

            // Daily 5 Waqt Prayer Times List
            item {
                Text(
                    text = "দৈনিক ৫ ওয়াক্তের নির্ধারিত সময়:",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                )
            }

            items(prayerTimes) { pt ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (pt.isCurrent) EmeraldPrimary else MaterialTheme.colorScheme.surface
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(CircleShape)
                                    .background(if (pt.isCurrent) GoldAccent.copy(alpha = 0.3f) else EmeraldContainer),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.AccessTime,
                                    contentDescription = pt.nameBengali,
                                    tint = if (pt.isCurrent) GoldLight else EmeraldPrimary,
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(14.dp))
                            Column {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = pt.nameBengali,
                                        style = MaterialTheme.typography.titleMedium.copy(
                                            fontWeight = FontWeight.Bold,
                                            color = if (pt.isCurrent) Color.White else MaterialTheme.colorScheme.onSurface
                                        )
                                    )
                                    if (pt.isCurrent) {
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Surface(
                                            color = GoldAccent,
                                            shape = RoundedCornerShape(6.dp)
                                        ) {
                                            Text(
                                                text = "চলমান",
                                                color = EmeraldDark,
                                                fontSize = 10.sp,
                                                fontWeight = FontWeight.Bold,
                                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                            )
                                        }
                                    }
                                }
                                Text(
                                    text = "${pt.nameEnglish} • ${pt.arabic}",
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = if (pt.isCurrent) GoldLight else MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                )
                            }
                        }

                        Text(
                            text = pt.time,
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.Bold,
                                color = if (pt.isCurrent) Color.White else EmeraldPrimary
                            )
                        )
                    }
                }
            }

            // Calculation Method Card
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = "হিসাব পদ্ধতি ও নীতি:",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold, color = EmeraldPrimary)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "হিসাব পদ্ধতি: $selectedMethod। আপনার স্থানীয় মসজিদের জামাতের সময়সূচী অনুসরণ করা অধিক উত্তম।",
                            style = MaterialTheme.typography.bodySmall.copy(lineHeight = 18.sp)
                        )
                    }
                }
            }
        }
    }
}
