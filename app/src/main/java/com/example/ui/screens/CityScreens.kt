package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.data.*
import com.example.ui.AppViewModel

@Composable
fun HomeScreen(
    viewModel: AppViewModel,
    lang: Language,
    onNavigate: (Section) -> Unit
) {
    val newsList by viewModel.news.collectAsState()
    val eventList by viewModel.events.collectAsState()
    val selectedNewsId by viewModel.selectedNewsId.collectAsState()
    val aiMessages by viewModel.aiMessages.collectAsState()
    val isAiLoading by viewModel.isAiLoading.collectAsState()

    var aiChatOpen by remember { mutableStateOf(false) }
    var userAiQuestion by remember { mutableStateOf("") }

    val context = LocalContext.current

    if (selectedNewsId != null) {
        val activeNews = newsList.firstOrNull { it.id == selectedNewsId }
        if (activeNews != null) {
            AlertDialog(
                onDismissRequest = { viewModel.selectNews(null) },
                title = { 
                    Text(
                        text = if (lang == Language.RU) activeNews.titleRu else activeNews.titleUz,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                },
                text = {
                    Column(
                        modifier = Modifier
                            .verticalScroll(rememberScrollState())
                            .fillMaxWidth()
                    ) {
                        AsyncImage(
                            model = activeNews.imageUrl,
                            contentDescription = "News Image",
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(160.dp)
                                .clip(RoundedCornerShape(8.dp)),
                            contentScale = ContentScale.Crop
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = if (lang == Language.RU) activeNews.contentRu else activeNews.contentUz,
                            style = MaterialTheme.typography.bodyMedium,
                            lineHeight = 20.sp
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "${if (lang == Language.RU) "Категория:" else "Bo'lim:"} ${if (lang == Language.RU) activeNews.categoryRu else activeNews.categoryUz}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "📅 ${activeNews.date}",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.Gray
                            )
                        }
                    }
                },
                confirmButton = {
                    TextButton(
                        onClick = { viewModel.selectNews(null) },
                        modifier = Modifier.testTag("news_close_btn")
                    ) {
                        Text(if (lang == Language.RU) "Закрыть" else "Yopish")
                    }
                }
            )
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(top = 16.dp, bottom = 80.dp)
    ) {
        // 1. Hero Welcoming Banner
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(
                        Brush.linearGradient(
                            colors = listOf(
                                MaterialTheme.colorScheme.primary,
                                MaterialTheme.colorScheme.secondary
                            )
                        )
                    )
                    .padding(16.dp)
            ) {
                Column(modifier = Modifier.align(Alignment.CenterStart)) {
                    Text(
                        text = if (lang == Language.RU) "Добро пожаловать в Бекабад!" else "Bekobodga xush kelibsiz!",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onPrimary,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = if (lang == Language.RU) 
                            "Стальное сердце Узбекистана на берегах Сырдарьи 🌊" 
                        else 
                            "Sirdaryo bo’yidagi O’zbekistonning po’lat yuragi 🌊",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.9f)
                    )
                }
            }
            Spacer(modifier = Modifier.height(20.dp))
        }

        // 2. Weather Info Row (Professional Polish Style)
        item {
            Card(
                shape = RoundedCornerShape(24.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp)
                    .border(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f), RoundedCornerShape(24.dp)),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        // ☀️ Emoji Box
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(Color(0xFFFEF3C7)), // Warm yellow light bg
                            contentAlignment = Alignment.Center
                        ) {
                            Text("☀️", fontSize = 24.sp)
                        }
                        Column {
                            Text(
                                text = "+37°C",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = if (lang == Language.RU) "Ясно, без осадков" else "Ochiq, yog'ingarchiliksiz",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.Gray,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            text = "13:05",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.Gray,
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            text = if (lang == Language.RU) "Узметкомбинат" else "Uzmetkombinat",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }

        // 3. Modern Grid Services (2x3 Grid in Professional Polish Style)
        item {
            Text(
                text = if (lang == Language.RU) "Городские Сервисы" else "Shahar xizmatlari",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 12.dp)
            )
            
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                // Row 1
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Item 1: Справочник / Directory
                    Card(
                        shape = RoundedCornerShape(24.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(115.dp)
                            .border(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f), RoundedCornerShape(24.dp))
                            .clickable { onNavigate(Section.DIRECTORY) },
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(12.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(Color(0xFFEFF6FF)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("📋", fontSize = 18.sp)
                            }
                            Column {
                                Text(
                                    text = if (lang == Language.RU) "Справочник" else "Idoralar",
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = if (lang == Language.RU) "642 ОРГАНИЗАЦИИ" else "642 IDORA",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.Gray,
                                    fontSize = 9.sp
                                )
                            }
                        }
                    }

                    // Item 2: Мастера / Masters
                    Card(
                        shape = RoundedCornerShape(24.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(115.dp)
                            .border(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f), RoundedCornerShape(24.dp))
                            .clickable { onNavigate(Section.MASTERS) },
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(12.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(Color(0xFFF0FDF4)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("🛠️", fontSize = 18.sp)
                            }
                            Column {
                                Text(
                                    text = if (lang == Language.RU) "Мастера" else "Ustalar",
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = if (lang == Language.RU) "МАСТЕРОВ" else "USTALAR",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.Gray,
                                    fontSize = 9.sp
                                )
                            }
                        }
                    }
                }

                // Row 2
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Item 3: Объявления / Classifieds
                    Card(
                        shape = RoundedCornerShape(24.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(115.dp)
                            .border(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f), RoundedCornerShape(24.dp))
                            .clickable { onNavigate(Section.CLASSIFIEDS) },
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(12.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(Color(0xFFFAF5FF)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("📦", fontSize = 18.sp)
                            }
                            Column {
                                Text(
                                    text = if (lang == Language.RU) "Объявления" else "E'lonlar",
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = if (lang == Language.RU) "КУПЛЮ / ПРОДАМ" else "SOTISH / HARID",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.Gray,
                                    fontSize = 9.sp
                                )
                            }
                        }
                    }

                    // Item 4: AI Assistant / ИИ Помощник
                    Card(
                        shape = RoundedCornerShape(24.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(115.dp)
                            .border(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.2f), RoundedCornerShape(24.dp))
                            .clickable { aiChatOpen = true },
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(12.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.1f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("🤖", fontSize = 18.sp)
                            }
                            Column {
                                Text(
                                    text = if (lang == Language.RU) "ИИ Помощник" else "AI Yo’lchi",
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                                Text(
                                    text = if (lang == Language.RU) "ЗАДАТЬ ВОПРОС" else "SAVOL BERISH",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }

                // Row 3
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Item 5: Доставка / Delivery
                    Card(
                        shape = RoundedCornerShape(24.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(115.dp)
                            .border(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f), RoundedCornerShape(24.dp))
                            .clickable { onNavigate(Section.DELIVERY) },
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(12.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(Color(0xFFFFF7ED)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("🍕", fontSize = 18.sp)
                            }
                            Column {
                                Text(
                                    text = if (lang == Language.RU) "Доставка" else "Yetkazish",
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = if (lang == Language.RU) "ЕДА НА ДОМ" else "UYGA TAOM",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.Gray,
                                    fontSize = 9.sp
                                )
                            }
                        }
                    }

                    // Item 6: Сообщить / Issues (Warm Red emergency reporter style)
                    Card(
                        shape = RoundedCornerShape(24.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(115.dp)
                            .border(1.dp, Color(0xFFFCA5A5), RoundedCornerShape(24.dp))
                            .clickable { onNavigate(Section.ISSUES) },
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFEAED))
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(12.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(Color(0xFFEF4444)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("⚠️", fontSize = 18.sp, color = Color.White)
                            }
                            Column {
                                Text(
                                    text = if (lang == Language.RU) "Сообщить" else "Murojaat",
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF991B1B)
                                )
                                Text(
                                    text = if (lang == Language.RU) "О ПРОБЛЕМЕ" else "MUAMMO HAQIDA",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color(0xFFDC2626),
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(20.dp))
        }

        // 4. City News Header & Slider
        item {
            Text(
                text = if (lang == Language.RU) "Новости Бекабада 📰" else "Bekobod yangiliklari 📰",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 12.dp)
            )
        }

        items(newsList) { newsItem ->
            Card(
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp)
                    .border(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f), RoundedCornerShape(20.dp))
                    .clickable { viewModel.selectNews(newsItem.id) },
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Row(modifier = Modifier.padding(12.dp)) {
                    AsyncImage(
                        model = newsItem.imageUrl,
                        contentDescription = "News cover",
                        modifier = Modifier
                            .size(80.dp)
                            .clip(RoundedCornerShape(8.dp)),
                        contentScale = ContentScale.Crop
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (lang == Language.RU) newsItem.titleRu else newsItem.titleUz,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = if (lang == Language.RU) newsItem.contentRu else newsItem.contentUz,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.Gray,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(
                                text = "👁️ ${newsItem.views}",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.Gray
                            )
                            Text(
                                text = newsItem.date,
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.Gray
                            )
                        }
                    }
                }
            }
        }

        // 5. Events playbill (Afisha)
        item {
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = if (lang == Language.RU) "Афиша мероприятий 🎪" else "Tadbirlar afishasi 🎪",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 12.dp)
            )
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(eventList) { ev ->
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        modifier = Modifier
                            .width(200.dp)
                            .border(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f), RoundedCornerShape(20.dp))
                            .clickable {
                                Toast
                                    .makeText(
                                        context,
                                        if (lang == Language.RU) "Билет забронирован!" else "Chipta band qilindi!",
                                        Toast.LENGTH_SHORT
                                    )
                                    .show()
                            },
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column {
                            AsyncImage(
                                model = ev.imageUrl,
                                contentDescription = "Event cover",
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(100.dp),
                                contentScale = ContentScale.Crop
                            )
                            Column(modifier = Modifier.padding(8.dp)) {
                                Text(
                                    text = if (lang == Language.RU) ev.titleRu else ev.titleUz,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(ev.date, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                                Text(
                                    if (lang == Language.RU) ev.locationRu else ev.locationUz,
                                    style = MaterialTheme.typography.bodySmall,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    if (lang == Language.RU) ev.priceRu else ev.priceUz,
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }

        // 6. Emergency numbers widget
        item {
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = if (lang == Language.RU) "Экстренные городские номера 🚨" else "Favqulodda vaziyat telefonlari 🚨",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 12.dp)
            )
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFEF2F2)), // light red background
                border = BorderStroke(1.dp, Color(0xFFFECAA7).copy(alpha = 0.5f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    MockData.emergencyNumbers.forEach { (lbl, num, _) ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + num.replace(" / ", "").split(" ")[0]))
                                    context.startActivity(intent)
                                }
                                .padding(vertical = 6.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = lbl,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onErrorContainer,
                                modifier = Modifier.weight(1f),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = num,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                }
            }
        }
    }

    // --- AI Chat Dialog UI ---
    if (aiChatOpen) {
        AlertDialog(
            onDismissRequest = { aiChatOpen = false },
            shape = RoundedCornerShape(28.dp),
            title = {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primaryContainer),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("🤖", fontSize = 18.sp)
                    }
                    Text(
                        text = if (lang == Language.RU) "Гид Бекабад AI" else "Bekobod AI Ko'makchi",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
            },
            text = {
                Column(modifier = Modifier.sizeIn(maxHeight = 450.dp, maxWidth = 320.dp)) {
                    // Chat messages scroll list
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .border(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f), RoundedCornerShape(20.dp))
                            .padding(8.dp)
                    ) {
                        val scrollState = rememberLazyListState()
                        LaunchedEffect(aiMessages.size) {
                            if (aiMessages.isNotEmpty()) {
                                scrollState.animateScrollToItem(aiMessages.size - 1)
                            }
                        }
                        LazyColumn(state = scrollState, modifier = Modifier.fillMaxSize()) {
                            items(aiMessages) { msg ->
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 4.dp),
                                    horizontalAlignment = if (msg.isMe) Alignment.End else Alignment.Start
                                ) {
                                    Card(
                                        colors = CardDefaults.cardColors(
                                            containerColor = if (msg.isMe) 
                                                MaterialTheme.colorScheme.primary
                                            else 
                                                MaterialTheme.colorScheme.surfaceVariant
                                        ),
                                        shape = RoundedCornerShape(
                                            topStart = 16.dp,
                                            topEnd = 16.dp,
                                            bottomStart = if (msg.isMe) 16.dp else 4.dp,
                                            bottomEnd = if (msg.isMe) 4.dp else 16.dp
                                        ),
                                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                                    ) {
                                        Column(modifier = Modifier.padding(10.dp)) {
                                            Text(
                                                text = if (msg.isMe) 
                                                    (if (lang == Language.RU) "Вы" else "Siz") 
                                                else 
                                                    "Bekabad AI",
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = FontWeight.Bold,
                                                color = if (msg.isMe) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                            Spacer(modifier = Modifier.height(2.dp))
                                            Text(
                                                text = msg.text,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = if (msg.isMe) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                    }
                                    Text(msg.time, style = MaterialTheme.typography.labelSmall, color = Color.Gray)
                                }
                            }
                        }
                    }
                    
                    if (isAiLoading) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = if (lang == Language.RU) "Бекабад AI думает..." else "Bekobod AI fikrlamoqda...",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.Gray
                            )
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(12.dp))
                    
                    OutlinedTextField(
                        value = userAiQuestion,
                        onValueChange = { userAiQuestion = it },
                        shape = RoundedCornerShape(28.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("ai_question_input"),
                        placeholder = {
                            Text(
                                if (lang == Language.RU) "Запросить совет о городе..." else "Shahar haqida savol so’rash...",
                                fontSize = 12.sp
                            )
                        },
                        trailingIcon = {
                            IconButton(
                                onClick = {
                                    if (userAiQuestion.isNotBlank()) {
                                        viewModel.askGemini(userAiQuestion)
                                        userAiQuestion = ""
                                    }
                                },
                                modifier = Modifier.testTag("ai_send_msg_btn")
                            ) {
                                Icon(Icons.Default.Send, contentDescription = "Send", tint = MaterialTheme.colorScheme.primary)
                            }
                        },
                        singleLine = true
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = { aiChatOpen = false }) {
                    Text(if (lang == Language.RU) "Закрыть" else "Yopish")
                }
            }
        )
    }
}

@Composable
fun DirectoryScreen(
    viewModel: AppViewModel,
    lang: Language
) {
    val orgs by viewModel.organizations.collectAsState()
    val selectedId by viewModel.selectedOrgId.collectAsState()

    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf<String?>("ALL") }

    val context = LocalContext.current

    // Modal popup showing listing/reviews
    if (selectedId != null) {
        val active = orgs.firstOrNull { it.id == selectedId }
        if (active != null) {
            var ratingInput by remember { mutableStateOf(5) }
            var reviewTextInput by remember { mutableStateOf("") }
            var isAnonymousInput by remember { mutableStateOf(false) }

            AlertDialog(
                onDismissRequest = { viewModel.selectOrganization(null) },
                title = { Text(if (lang == Language.RU) active.nameRu else active.nameUz, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Black) },
                text = {
                    Column(
                        modifier = Modifier
                            .verticalScroll(rememberScrollState())
                            .fillMaxWidth()
                    ) {
                        AsyncImage(
                            model = active.imageUrl,
                            contentDescription = "Org Image",
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(130.dp)
                                .clip(RoundedCornerShape(8.dp)),
                            contentScale = ContentScale.Crop
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = if (lang == Language.RU) active.descriptionRu else active.descriptionUz,
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "📍 ${if (lang == Language.RU) "Адрес:" else "Manzil:"} ${if (lang == Language.RU) active.addressRu else active.addressUz}",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "📞 ${if (lang == Language.RU) "Телефон:" else "Telefon:"} ${active.phone}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.clickable {
                                val dial = Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + active.phone))
                                context.startActivity(dial)
                            }
                        )
                        Text(
                            text = "⏰ ${if (lang == Language.RU) "Часы:" else "Ish vaqti:"} ${if (lang == Language.RU) active.hoursRu else active.hoursUz}",
                            style = MaterialTheme.typography.labelSmall
                        )
                        Divider(modifier = Modifier.padding(vertical = 12.dp))

                        // Reviews list
                        Text(
                            text = if (lang == Language.RU) "Отзывы горожан ⭐ ${active.rating}" else "Aholi fikrlari ⭐ ${active.rating}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        
                        if (active.reviews.isEmpty()) {
                            Text(
                                if (lang == Language.RU) "Нет отзывов. Будьте первыми!" else "Fikrlar yo'q. Birinchi bo'ling!",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.Gray,
                                modifier = Modifier.padding(vertical = 6.dp)
                            )
                        } else {
                            active.reviews.forEach { rev ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 4.dp),
                                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
                                ) {
                                    Column(modifier = Modifier.padding(8.dp)) {
                                        Row(
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Text(rev.authorName, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                                            Text("★".repeat(rev.rating), style = MaterialTheme.typography.labelMedium, color = Color(0xFFFFB300))
                                        }
                                        Text(rev.text, style = MaterialTheme.typography.bodySmall)
                                        Text(rev.date, style = MaterialTheme.typography.labelSmall, color = Color.Gray)
                                    }
                                }
                            }
                        }

                        Divider(modifier = Modifier.padding(vertical = 12.dp))

                        // Submit review form
                        Text(
                            text = if (lang == Language.RU) "Оставить свой отзыв" else "O'z fikringizni yozing",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            (1..5).forEach { stars ->
                                Icon(
                                    imageVector = if (stars <= ratingInput) Icons.Default.Star else Icons.Outlined.Star,
                                    contentDescription = "Star",
                                    tint = if (stars <= ratingInput) Color(0xFFFFB300) else Color.Gray,
                                    modifier = Modifier
                                        .size(32.dp)
                                        .clickable { ratingInput = stars }
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        OutlinedTextField(
                            value = reviewTextInput,
                            onValueChange = { reviewTextInput = it },
                            placeholder = { Text(if (lang == Language.RU) "Ваш отзыв..." else "Fikringiz...") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("review_input_text")
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Checkbox(
                                checked = isAnonymousInput,
                                onCheckedChange = { isAnonymousInput = it },
                                modifier = Modifier.testTag("anonymous_checkbox")
                            )
                            Text(
                                if (lang == Language.RU) "Анонимный отзыв" else "Anonim yozish",
                                style = MaterialTheme.typography.labelSmall
                            )
                        }

                        Button(
                            onClick = {
                                if (reviewTextInput.isNotBlank()) {
                                    viewModel.addOrgReview(active.id, ratingInput, reviewTextInput, isAnonymousInput)
                                    reviewTextInput = ""
                                    Toast.makeText(context, if (lang == Language.RU) "Отзыв опубликован!" else "Fikr yuklandi!", Toast.LENGTH_SHORT).show()
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("submit_review_btn")
                        ) {
                            Text(if (lang == Language.RU) "Отправить" else "Yuborish")
                        }
                    }
                },
                confirmButton = {
                    TextButton(onClick = { viewModel.selectOrganization(null) }) {
                        Text(if (lang == Language.RU) "Закрыть" else "Yopish")
                    }
                }
            )
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Search Input
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            shape = RoundedCornerShape(28.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("search_org_input"),
            placeholder = { Text(if (lang == Language.RU) "Поиск учреждений..." else "Qidirish...") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search Icon") },
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Category Horizontal row filter
        val categories = listOf(
            "ALL" to (if (lang == Language.RU) "Все" else "Barchasi"),
            "GOVERNMENT" to (if (lang == Language.RU) "Хокимият" else "Hokimlik"),
            "HOSPITALS" to (if (lang == Language.RU) "Больницы" else "Shifoxonalar"),
            "MARKETS" to (if (lang == Language.RU) "Рынки" else "Bozorlar"),
            "HOTELS" to (if (lang == Language.RU) "Отели" else "Mehmonxonalar"),
            "BANKS" to (if (lang == Language.RU) "Банки" else "Banklar"),
            "COLLEGES" to (if (lang == Language.RU) "Учёба" else "O’quv")
        )

        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(categories) { (key, name) ->
                val activeCat = selectedCategory == key
                FilterChip(
                    selected = activeCat,
                    onClick = { selectedCategory = key },
                    label = { Text(name) },
                    modifier = Modifier.testTag("chip_$key")
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Filtered listing
        val filteredOrgs = orgs.filter {
            val matchesCat = selectedCategory == "ALL" || it.category == selectedCategory
            val matchesSearch = it.nameRu.lowercase().contains(searchQuery.lowercase()) ||
                                it.nameUz.lowercase().contains(searchQuery.lowercase()) ||
                                it.descriptionRu.lowercase().contains(searchQuery.lowercase())
            matchesCat && matchesSearch
        }

        if (filteredOrgs.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(
                    if (lang == Language.RU) "Ничего не найдено 🤔" else "Hech narsa topilmadi 🤔",
                    color = Color.Gray
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(bottom = 80.dp)
            ) {
                items(filteredOrgs) { org ->
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f), RoundedCornerShape(20.dp))
                            .clickable { viewModel.selectOrganization(org.id) },
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Row(modifier = Modifier.padding(12.dp)) {
                            AsyncImage(
                                model = org.imageUrl,
                                contentDescription = "org image",
                                modifier = Modifier
                                    .size(70.dp)
                                    .clip(RoundedCornerShape(12.dp)),
                                contentScale = ContentScale.Crop
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = if (lang == Language.RU) org.nameRu else org.nameUz,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = if (lang == Language.RU) org.addressRu else org.addressUz,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.Gray
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = "★ ${org.rating}",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFFFFB300)
                                    )
                                    Text(
                                        text = if (lang == Language.RU) "Подробнее" else "Batafsil",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.primary,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MapScreen(
    viewModel: AppViewModel,
    lang: Language
) {
    val orgList by viewModel.organizations.collectAsState()
    val activeOrder by viewModel.activeOrder.collectAsState()

    var searchQuery by remember { mutableStateOf("") }
    var destinationPin by remember { mutableStateOf<Organization?>(null) }
    var routeVisible by remember { mutableStateOf(false) }

    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Search & route engine in visual map
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            shape = RoundedCornerShape(28.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("search_map_input"),
            placeholder = { Text(if (lang == Language.RU) "Искать на карте..." else "Xaritadan izlash...") },
            trailingIcon = {
                IconButton(
                    onClick = {
                        val pin = orgList.firstOrNull {
                            it.nameRu.lowercase().contains(searchQuery.lowercase()) ||
                            it.nameUz.lowercase().contains(searchQuery.lowercase())
                        }
                        if (pin != null) {
                            destinationPin = pin
                            routeVisible = true
                            Toast
                                .makeText(
                                    context,
                                    if (lang == Language.RU) "Маршрут построен к: ${pin.nameRu}" 
                                    else "Yo'nalish qurildi: ${pin.nameUz}",
                                    Toast.LENGTH_SHORT
                                )
                                .show()
                        } else {
                            Toast
                                .makeText(
                                    context,
                                    if (lang == Language.RU) "Место не найдено" else "Joy topilmadi",
                                    Toast.LENGTH_SHORT
                                )
                                .show()
                        }
                    },
                    modifier = Modifier.testTag("build_route_btn")
                ) {
                    Icon(Icons.Default.Place, contentDescription = "Map Pin", tint = MaterialTheme.colorScheme.primary)
                }
            },
            singleLine = true
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Vector Canvas map simulation representing Bekabad's landmarks (Syrdarya river, central streets)
        Card(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                val isDark = isSystemInDarkTheme()
                val clientPrimaryColor = MaterialTheme.colorScheme.primary
                val clientSecColor = MaterialTheme.colorScheme.secondary

                Canvas(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(if (isDark) Color(0xFF0F1E29) else Color(0xFFEDF4FB))
                ) {
                    val w = size.width
                    val h = size.height

                    // 1. Draw River Syr Darya (Waterway curve)
                    val riverPath = androidx.compose.ui.graphics.Path().apply {
                        moveTo(0f, h * 0.45f)
                        quadraticTo(w * 0.35f, h * 0.40f, w * 0.65f, h * 0.55f)
                        lineTo(w, h * 0.50f)
                    }
                    drawPath(
                        path = riverPath,
                        color = Color(0xFF29B6F6).copy(alpha = 0.6f),
                        style = Stroke(width = h * 0.12f)
                    )

                    // 2. Main crossing roads
                    // Istiklol str (Vertical artery)
                    drawLine(
                        color = if (isDark) Color(0xFF37474F) else Color(0xFFCFD8DC),
                        start = Offset(w * 0.5f, 0f),
                        end = Offset(w * 0.5f, h),
                        strokeWidth = 22f
                    )
                    // Uzbekistan str (Horizontal artery)
                    drawLine(
                        color = if (isDark) Color(0xFF37474F) else Color(0xFFCFD8DC),
                        start = Offset(0f, h * 0.7f),
                        end = Offset(w, h * 0.7f),
                        strokeWidth = 22f
                    )

                    // 3. Draw Landmark nodes
                    // Hokimiyat node
                    drawCircle(color = clientPrimaryColor, center = Offset(w * 0.55f, h * 0.3f), radius = 14f)
                    // Korzinka market node
                    drawCircle(color = clientSecColor, center = Offset(w * 0.45f, h * 0.78f), radius = 14f)
                    // Dam farkhad HES
                    drawCircle(color = Color.Red, center = Offset(w * 0.15f, h * 0.42f), radius = 12f)

                    // 4. Build routing line to searched pin
                    if (routeVisible && destinationPin != null) {
                        val endPt = when (destinationPin!!.id) {
                            1 -> Offset(w * 0.55f, h * 0.3f) // Hokimiyat
                            4 -> Offset(w * 0.45f, h * 0.78f) // Korzinka
                            else -> Offset(w * 0.35f, h * 0.6f)
                        }
                        // Draw routing dashed line
                        drawLine(
                            color = Color(0xFFFF9100),
                            start = Offset(w * 0.5f, h * 0.5f), // User starting point center
                            end = endPt,
                            strokeWidth = 8f,
                            pathEffect = androidx.compose.ui.graphics.PathEffect.dashPathEffect(floatArrayOf(15f, 15f), 0f)
                        )
                        // Dest marker
                        drawCircle(color = Color(0xFFFF3D00), center = endPt, radius = 18f)
                    }

                    // 5. Courier real-time track pin simulation
                    if (activeOrder != null) {
                        val courierProgress = when (activeOrder!!.status) {
                            OrderStatus.SUBMITTED -> 0.1f
                            OrderStatus.PREPARING -> 0.4f
                            OrderStatus.SHIPPED -> 0.75f
                            OrderStatus.DELIVERED -> 1.0f
                        }
                        val coureierX = w * (0.1f + 0.45f * courierProgress)
                        val courierY = h * (0.78f - 0.4f * courierProgress)
                        // Courier dot pulsing
                        drawCircle(color = Color(0xFF00E676), center = Offset(coureierX, courierY), radius = 15f)
                    }
                }

                // Overlay hints
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(12.dp)
                        .background(Color.Black.copy(alpha = 0.7f), RoundedCornerShape(8.dp))
                        .padding(8.dp)
                ) {
                    Text("📍 GPS: 40.2201 N, 69.2612 E", style = MaterialTheme.typography.labelSmall, color = Color.White)
                    Text(
                        if (lang == Language.RU) "🔵 - Хокимият | 🟡 - Корзинка | 🔴 - Фархад ГЭС" 
                        else "🔵 - Hokimiyat | 🟡 - Korzinka | 🔴 - Farhod GES",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White
                    )
                }

                // Active order notification overlay
                if (activeOrder != null) {
                    Card(
                        modifier = Modifier
                            .align(Alignment.TopCenter)
                            .padding(12.dp)
                            .fillMaxWidth(0.9f),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(10.dp)
                        ) {
                            Text("🛵", fontSize = 24.sp)
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text(
                                    if (lang == Language.RU) "Отслеживание доставки: ${activeOrder!!.id}" 
                                    else "Yetkazishni kuzatish: ${activeOrder!!.id}",
                                    fontWeight = FontWeight.Bold,
                                    style = MaterialTheme.typography.labelMedium
                                )
                                Text(
                                    "Статус: ${activeOrder!!.status}",
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MastersScreen(
    viewModel: AppViewModel,
    lang: Language
) {
    val mastersList by viewModel.masters.collectAsState()
    val chatMessages by viewModel.chatMessages.collectAsState()
    val selectedId by viewModel.selectedMasterId.collectAsState()
    val chattingId by viewModel.chattingMasterId.collectAsState()

    var ratingInput by remember { mutableStateOf(5) }
    var reviewTextInput by remember { mutableStateOf("") }
    var privateMsgInput by remember { mutableStateOf("") }

    val context = LocalContext.current

    // Modal Master Dialog Details
    if (selectedId != null) {
        val master = mastersList.firstOrNull { it.id == selectedId }
        if (master != null) {
            AlertDialog(
                onDismissRequest = { viewModel.selectMaster(null) },
                title = { Text(master.name, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Black) },
                text = {
                    Column(
                        modifier = Modifier
                            .verticalScroll(rememberScrollState())
                            .fillMaxWidth()
                    ) {
                        AsyncImage(
                            model = master.imageUrl,
                            contentDescription = "Avatar",
                            modifier = Modifier
                                .size(90.dp)
                                .clip(CircleShape)
                                .align(Alignment.CenterHorizontally),
                            contentScale = ContentScale.Crop
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = if (lang == Language.RU) master.specialtyRu else master.specialtyUz,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth(),
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(if (lang == Language.RU) master.descriptionRu else master.descriptionUz, style = MaterialTheme.typography.bodyMedium)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "${if (lang == Language.RU) "Прайс:" else "Narxnomasi:"} ${if (lang == Language.RU) master.priceRu else master.priceUz}",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "📞 Телефон: ${master.phone}",
                            color = MaterialTheme.colorScheme.primary,
                            style = MaterialTheme.typography.labelSmall,
                            modifier = Modifier.clickable {
                                val d = Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + master.phone))
                                context.startActivity(d)
                            }
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        // Works portfolio header
                        Text(
                            if (lang == Language.RU) "Примеры выполненных работ 📁" else "Bajarilgan ish namunalari 📁",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold
                        )
                        if (master.worksGallery.isEmpty()) {
                            Text(
                                if (lang == Language.RU) "Галерея пуста" else "Galereya bo'sh",
                                style = MaterialTheme.typography.bodySmall, color = Color.Gray
                            )
                        } else {
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                items(master.worksGallery) { link ->
                                    AsyncImage(
                                        model = link,
                                        contentDescription = "Work sample",
                                        modifier = Modifier
                                            .size(80.dp)
                                            .clip(RoundedCornerShape(6.dp)),
                                        contentScale = ContentScale.Crop
                                    )
                                }
                            }
                        }

                        Divider(modifier = Modifier.padding(vertical = 12.dp))

                        // Master Review list
                        Text(
                            text = if (lang == Language.RU) "Отзывы клиентов (★ ${master.rating})" else "Mijozlar fikrlari (★ ${master.rating})",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        master.reviews.forEach { r ->
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f))
                            ) {
                                Column(modifier = Modifier.padding(8.dp)) {
                                    Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                        Text(r.authorName, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                                        Text("★".repeat(r.rating), color = Color(0xFFFFB300), style = MaterialTheme.typography.labelSmall)
                                    }
                                    Text(r.text, style = MaterialTheme.typography.bodySmall)
                                }
                            }
                        }

                        // Write review
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(modifier = Modifier.fillMaxWidth()) {
                            (1..5).forEach { rate ->
                                Icon(
                                    imageVector = if (rate <= ratingInput) Icons.Default.Star else Icons.Outlined.Star,
                                    contentDescription = "Star",
                                    tint = if (rate <= ratingInput) Color(0xFFFFB300) else Color.Gray,
                                    modifier = Modifier.clickable { ratingInput = rate }
                                )
                            }
                        }
                        OutlinedTextField(
                            value = reviewTextInput,
                            onValueChange = { reviewTextInput = it },
                            placeholder = { Text(if (lang == Language.RU) "Написать отзыв..." else "Fikr yozish...") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("master_review_input")
                        )
                        Button(
                            onClick = {
                                if (reviewTextInput.isNotBlank()) {
                                    viewModel.addMasterReview(master.id, ratingInput, reviewTextInput)
                                    reviewTextInput = ""
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("submit_master_review_btn")
                        ) {
                            Text(if (lang == Language.RU) "Оставить отзыв" else "Fikr qoldirish")
                        }
                    }
                },
                confirmButton = {
                    TextButton(onClick = { viewModel.selectMaster(null) }) {
                        Text(if (lang == Language.RU) "Закрыть" else "Yopish")
                    }
                }
            )
        }
    }

    // Modal Live Master Private Chat Messenger Dialogue
    if (chattingId != null) {
        val master = mastersList.firstOrNull { it.id == chattingId }
        if (master != null) {
            val userRoomKey = "master_${master.id}"
            val filteredMsgs = chatMessages.filter { it.roomId == userRoomKey }

            AlertDialog(
                onDismissRequest = { viewModel.chatWithMaster(null) },
                title = { Text("${if (lang == Language.RU) "Чат с" else "Chat:"} ${master.name}", style = MaterialTheme.typography.titleMedium) },
                text = {
                    Column(modifier = Modifier.sizeIn(maxHeight = 400.dp, maxWidth = 300.dp)) {
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .border(1.dp, Color.LightGray, RoundedCornerShape(8.dp))
                        ) {
                            val listState = rememberLazyListState()
                            LaunchedEffect(filteredMsgs.size) {
                                if (filteredMsgs.isNotEmpty()) {
                                    listState.animateScrollToItem(filteredMsgs.size - 1)
                                }
                            }
                            LazyColumn(state = listState, modifier = Modifier.fillMaxSize().padding(8.dp)) {
                                items(filteredMsgs) { m ->
                                    Column(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalAlignment = if (m.isMe) Alignment.End else Alignment.Start
                                    ) {
                                        Card(
                                            colors = CardDefaults.cardColors(containerColor = if (m.isMe) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant)
                                        ) {
                                            Text(m.text, modifier = Modifier.padding(8.dp), style = MaterialTheme.typography.bodySmall)
                                        }
                                        Text(m.time, style = MaterialTheme.typography.labelSmall, color = Color.Gray)
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))
                        OutlinedTextField(
                            value = privateMsgInput,
                            onValueChange = { privateMsgInput = it },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("private_msg_input"),
                            placeholder = { Text(if (lang == Language.RU) "Напишите мастеру..." else "Xabar yozish...") },
                            trailingIcon = {
                                IconButton(
                                    onClick = {
                                        if (privateMsgInput.isNotBlank()) {
                                            viewModel.sendPrivateMessage(master.id, privateMsgInput)
                                            privateMsgInput = ""
                                        }
                                    },
                                    modifier = Modifier.testTag("send_private_msg_btn")
                                ) {
                                    Icon(Icons.Default.Send, contentDescription = "Send")
                                }
                            }
                        )
                    }
                },
                confirmButton = {
                    TextButton(onClick = { viewModel.chatWithMaster(null) }) {
                        Text(if (lang == Language.RU) "Выйти" else "Chiqish")
                    }
                }
            )
        }
    }

    // Main Master Listing
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = if (lang == Language.RU) "Услуги мастеров Бекабада 🛠️" else "Bekobod ustalari xizmatlari 🛠️",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(bottom = 80.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(mastersList) { mast ->
                Card(
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f), RoundedCornerShape(20.dp))
                        .clickable { viewModel.selectMaster(mast.id) },
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Row(modifier = Modifier.padding(12.dp)) {
                        AsyncImage(
                            model = mast.imageUrl,
                            contentDescription = "Avatar",
                            modifier = Modifier
                                .size(70.dp)
                                .clip(RoundedCornerShape(12.dp)),
                            contentScale = ContentScale.Crop
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(mast.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text(
                                if (lang == Language.RU) mast.specialtyRu else mast.specialtyUz,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = if (lang == Language.RU) mast.priceRu else mast.priceUz,
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Row(
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("⭐ ${mast.rating}", style = MaterialTheme.typography.labelSmall)
                                Row {
                                    TextButton(
                                        onClick = { viewModel.chatWithMaster(mast.id) },
                                        contentPadding = PaddingValues(0.dp),
                                        modifier = Modifier.testTag("chat_master_lnk_${mast.id}")
                                    ) {
                                        Text(if (lang == Language.RU) "Чат 💬" else "Chat 💬", fontSize = 12.sp)
                                    }
                                    Spacer(modifier = Modifier.width(8.dp))
                                    TextButton(
                                        onClick = { viewModel.selectMaster(mast.id) },
                                        contentPadding = PaddingValues(0.dp)
                                    ) {
                                        Text(if (lang == Language.RU) "Профиль" else "Profil", fontSize = 12.sp)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ClassifiedsScreen(
    viewModel: AppViewModel,
    lang: Language
) {
    val adsList by viewModel.classifieds.collectAsState()
    val selectedId by viewModel.selectedAdId.collectAsState()
    val prof by viewModel.userProfile.collectAsState()

    var activeCatFilter by remember { mutableStateOf("ALL") }
    var searchQuery by remember { mutableStateOf("") }
    var writeAdOpen by remember { mutableStateOf(false) }

    var inputTitle by remember { mutableStateOf("") }
    var inputDesc by remember { mutableStateOf("") }
    var inputPrice by remember { mutableStateOf("") }
    var inputCat by remember { mutableStateOf("PROPERTY") }

    val context = LocalContext.current

    // Ad Popup detail
    if (selectedId != null) {
        val ad = adsList.firstOrNull { it.id == selectedId }
        if (ad != null) {
            AlertDialog(
                onDismissRequest = { viewModel.selectAd(null) },
                title = { Text(if (lang == Language.RU) ad.titleRu else ad.titleUz, style = MaterialTheme.typography.titleLarge) },
                text = {
                    Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                        AsyncImage(
                            model = ad.imageUrl,
                            contentDescription = "Ad photo",
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(150.dp)
                                .clip(RoundedCornerShape(8.dp)),
                            contentScale = ContentScale.Crop
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(if (lang == Language.RU) ad.descriptionRu else ad.descriptionUz, style = MaterialTheme.typography.bodyMedium)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "${if (lang == Language.RU) "Цена:" else "Narxi:"} ${if (lang == Language.RU) ad.priceRu else ad.priceUz}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Black,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("👤 ${if (lang == Language.RU) "Автор:" else "Muallif:"} ${ad.authorName}", style = MaterialTheme.typography.labelSmall)
                        Text("📞 ${if (lang == Language.RU) "Контакт:" else "Aloqa:"} ${ad.phone}", color = MaterialTheme.colorScheme.primary, modifier = Modifier.clickable {
                            val call = Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + ad.phone))
                            context.startActivity(call)
                        })

                        Spacer(modifier = Modifier.height(12.dp))
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Button(
                                onClick = {
                                    viewModel.toggleFavorite(ad.id)
                                    val isFavNow = prof.favoritesList.contains(ad.id)
                                    Toast.makeText(
                                        context,
                                        if (isFavNow) 
                                            (if (lang == Language.RU) "Удалено из избранного" else "Sevimli hisobdan o'chirildi")
                                        else 
                                            (if (lang == Language.RU) "Добавлено в избранное ❤️" else "Sevimlilarga qo’shildi ❤️"),
                                        Toast.LENGTH_SHORT
                                    ).show()
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = if (prof.favoritesList.contains(ad.id)) Color.Red else MaterialTheme.colorScheme.secondary),
                                modifier = Modifier.testTag("fav_ad_btn")
                            ) {
                                Text(if (prof.favoritesList.contains(ad.id)) "❤️ Избранное" else "🖤 В избранное")
                            }

                            Button(
                                onClick = {
                                    viewModel.raiseAd(ad.id)
                                    Toast.makeText(context, if (lang == Language.RU) "Объявление поднято в топ! 🚀" else "E'lon tepaga ko'tarildi! 🚀", Toast.LENGTH_SHORT).show()
                                },
                                modifier = Modifier.testTag("raise_ad_btn")
                            ) {
                                Text(if (lang == Language.RU) "Поднять в топ 🚀" else "Tezlashtirish 🚀")
                            }
                        }
                    }
                },
                confirmButton = {
                    TextButton(onClick = { viewModel.selectAd(null) }) {
                        Text(if (lang == Language.RU) "Закрыть" else "Yopish")
                    }
                }
            )
        }
    }

    // Submit Ad Dialog form
    if (writeAdOpen) {
        AlertDialog(
            onDismissRequest = { writeAdOpen = false },
            title = { Text(if (lang == Language.RU) "Создать объявление 📢" else "E'lon joylashtirish 📢") },
            text = {
                Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                    OutlinedTextField(
                        value = inputTitle,
                        onValueChange = { inputTitle = it },
                        label = { Text(if (lang == Language.RU) "Название товара/услуги" else "Mahsulot/Xizmat nomi") },
                        modifier = Modifier.fillMaxWidth().testTag("ad_title_field")
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedTextField(
                        value = inputDesc,
                        onValueChange = { inputDesc = it },
                        label = { Text(if (lang == Language.RU) "Описание" else "Tavsifi") },
                        modifier = Modifier.fillMaxWidth().testTag("ad_desc_field")
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedTextField(
                        value = inputPrice,
                        onValueChange = { inputPrice = it },
                        label = { Text(if (lang == Language.RU) "Цена (в сумах)" else "Narxi (so'mda)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.fillMaxWidth().testTag("ad_price_field")
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(if (lang == Language.RU) "Категория:" else "Bo'lim:", fontWeight = FontWeight.Bold)
                    
                    val mapCats = listOf("PROPERTY", "CARS", "BUY", "JOBS", "ELECTRONICS")
                    Row(modifier = Modifier.horizontalScroll(rememberScrollState())) {
                        mapCats.forEach { mc ->
                            FilterChip(
                                selected = inputCat == mc,
                                onClick = { inputCat = mc },
                                label = { Text(mc) },
                                modifier = Modifier.padding(horizontal = 4.dp).testTag("popup_chip_$mc")
                            )
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (inputTitle.isNotBlank() && inputPrice.isNotBlank()) {
                            viewModel.addClassifiedAd(inputTitle, inputDesc, inputCat, inputPrice)
                            inputTitle = ""
                            inputDesc = ""
                            inputPrice = ""
                            writeAdOpen = false
                            Toast.makeText(context, if (lang == Language.RU) "E'lon joylandi!" else "E'lon joylandi!", Toast.LENGTH_SHORT).show()
                        }
                    },
                    modifier = Modifier.testTag("submit_new_ad_btn")
                ) {
                    Text(if (lang == Language.RU) "Подать" else "Joylash")
                }
            },
            dismissButton = {
                TextButton(onClick = { writeAdOpen = false }) {
                    Text(if (lang == Language.RU) "Отмена" else "Bekor qilish")
                }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Top search + Submit action Floating style
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                shape = RoundedCornerShape(28.dp),
                placeholder = { Text(if (lang == Language.RU) "Искать объявление..." else "E'lonlarni qidirish...", fontSize = 12.sp) },
                modifier = Modifier
                    .weight(1f)
                    .testTag("ads_search_bar"),
                singleLine = true
            )
            Spacer(modifier = Modifier.width(8.dp))
            FloatingActionButton(
                onClick = { writeAdOpen = true },
                shape = CircleShape,
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier
                    .size(50.dp)
                    .testTag("launch_ad_form_btn")
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add listing")
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Ad Categories
        val listCats = listOf(
            "ALL" to (if (lang == Language.RU) "Все" else "Barchasi"),
            "PROPERTY" to (if (lang == Language.RU) "Недвижимость" else "Kvartiralar"),
            "CARS" to (if (lang == Language.RU) "Авто" else "Mashinalar"),
            "BUY" to (if (lang == Language.RU) "Куплю" else "Olaman"),
            "JOBS" to (if (lang == Language.RU) "Работа" else "Ishlar")
        )

        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(listCats) { (key, name) ->
                FilterChip(
                    selected = activeCatFilter == key,
                    onClick = { activeCatFilter = key },
                    label = { Text(name) },
                    modifier = Modifier.testTag("ad_chip_$key")
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Results listing
        val filtered = adsList.filter {
            val matchesCat = activeCatFilter == "ALL" || it.category == activeCatFilter
            val matchesSearch = it.titleRu.lowercase().contains(searchQuery.lowercase()) ||
                                it.titleUz.lowercase().contains(searchQuery.lowercase()) ||
                                it.descriptionRu.lowercase().contains(searchQuery.lowercase())
            matchesCat && matchesSearch
        }

        if (filtered.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(if (lang == Language.RU) "Объявлений в этой категории нет" else "Ushbu bo'limda e'lonlar yo'q", color = Color.Gray)
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(bottom = 80.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(filtered) { ad ->
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { viewModel.selectAd(ad.id) },
                        colors = CardDefaults.cardColors(
                            containerColor = if (ad.isRaised) 
                                MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f) 
                            else 
                                MaterialTheme.colorScheme.surface
                        ),
                        border = if (ad.isRaised) 
                            BorderStroke(1.5.dp, MaterialTheme.colorScheme.secondary) 
                        else 
                            BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                    ) {
                        Row(modifier = Modifier.padding(10.dp)) {
                            Box {
                                AsyncImage(
                                    model = ad.imageUrl,
                                    contentDescription = "Ad",
                                    modifier = Modifier
                                        .size(80.dp)
                                        .clip(RoundedCornerShape(12.dp)),
                                    contentScale = ContentScale.Crop
                                )
                                if (ad.isRaised) {
                                    Box(
                                        modifier = Modifier
                                            .align(Alignment.TopStart)
                                            .background(MaterialTheme.colorScheme.secondary, RoundedCornerShape(topStart = 8.dp, bottomEnd = 8.dp))
                                            .padding(horizontal = 4.dp, vertical = 2.dp)
                                    ) {
                                        Text("TOP 🚀", style = MaterialTheme.typography.labelSmall, color = Color.Black, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = if (lang == Language.RU) ad.titleRu else ad.titleUz,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = if (lang == Language.RU) ad.descriptionRu else ad.descriptionUz,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.Gray,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Row(
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = if (lang == Language.RU) ad.priceRu else ad.priceUz,
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.Black,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Text(ad.date, style = MaterialTheme.typography.labelSmall, color = Color.Gray)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DeliveryScreen(
    viewModel: AppViewModel,
    lang: Language
) {
    val stores by viewModel.deliveryStores.collectAsState()
    val cart by viewModel.cart.collectAsState()
    val activeOrder by viewModel.activeOrder.collectAsState()

    var activeStore by remember { mutableStateOf<DeliveryStore?>(null) }
    var cartOpen by remember { mutableStateOf(false) }

    val context = LocalContext.current

    if (activeStore != null) {
        // Detailed menu list
        AlertDialog(
            onDismissRequest = { activeStore = null },
            title = { Text(activeStore!!.name, style = MaterialTheme.typography.titleLarge) },
            text = {
                Column(modifier = Modifier.sizeIn(maxHeight = 400.dp, maxWidth = 300.dp)) {
                    Text(
                        if (lang == Language.RU) "Меню национальной кухни на заказ:" else "Buyurtma berish uchun milliy taomlar ro'yxati:",
                        style = MaterialTheme.typography.labelMedium
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(activeStore!!.dishes) { dish ->
                            Card {
                                Row(modifier = Modifier.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                                    AsyncImage(
                                        model = dish.imageUrl,
                                        contentDescription = "Dish Cover",
                                        modifier = Modifier
                                            .size(55.dp)
                                            .clip(RoundedCornerShape(6.dp)),
                                        contentScale = ContentScale.Crop
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(if (lang == Language.RU) dish.nameRu else dish.nameUz, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                                        Text("${dish.price} UZS", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                                    }
                                    IconButton(
                                        onClick = {
                                            viewModel.addToCart(dish)
                                            Toast.makeText(context, if (lang == Language.RU) "Добавлено!" else "Qo'shildi!", Toast.LENGTH_SHORT).show()
                                        },
                                        modifier = Modifier.testTag("add_dish_${dish.id}")
                                    ) {
                                        Icon(Icons.Default.AddCircle, contentDescription = "Add", tint = MaterialTheme.colorScheme.primary)
                                    }
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        activeStore = null
                        cartOpen = true
                    },
                    modifier = Modifier.testTag("go_to_cart_btn")
                ) {
                    Text(if (lang == Language.RU) "Перейти в Корзину" else "Savatga o'tish")
                }
            }
        )
    }

    // Shopping Cart Check-out Overlay
    if (cartOpen) {
        AlertDialog(
            onDismissRequest = { cartOpen = false },
            title = { Text(if (lang == Language.RU) "Ваша Корзина 🛒" else "Sizning Savatingiz 🛒") },
            text = {
                Column(modifier = Modifier.sizeIn(maxHeight = 400.dp, maxWidth = 300.dp)) {
                    if (cart.isEmpty()) {
                        Text(if (lang == Language.RU) "Корзина пуста" else "Savat bo’sh", style = MaterialTheme.typography.bodyMedium)
                    } else {
                        LazyColumn(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            items(cart.toList()) { (dish, qty) ->
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(if (lang == Language.RU) dish.nameRu else dish.nameUz, modifier = Modifier.weight(1f), maxLines = 1, overflow = TextOverflow.Ellipsis)
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        IconButton(onClick = { viewModel.removeFromCart(dish) }) {
                                            Icon(Icons.Default.KeyboardArrowDown, contentDescription = "Minus")
                                        }
                                        Text("$qty")
                                        IconButton(onClick = { viewModel.addToCart(dish) }) {
                                            Icon(Icons.Default.Add, contentDescription = "Plus")
                                        }
                                    }
                                }
                            }
                        }
                        Divider(modifier = Modifier.padding(vertical = 10.dp))
                        val sum = cart.map { it.key.price * it.value }.sum()
                        Text(
                            text = "${if (lang == Language.RU) "Итого:" else "Jami:"} $sum UZS",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (cart.isNotEmpty()) {
                            viewModel.placeOrder("Choyxona 'Sirdaryo'")
                            cartOpen = false
                            Toast.makeText(context, if (lang == Language.RU) "Заказ оформлен! Отслеживайте на Карте 🛵" else "Buyurtma berildi! Xaritada kuzating 🛵", Toast.LENGTH_LONG).show()
                        }
                    },
                    modifier = Modifier.testTag("submit_order_checkout_btn"),
                    enabled = cart.isNotEmpty()
                ) {
                    Text(if (lang == Language.RU) "Заказать сейчас" else "Buyurtma berish")
                }
            },
            dismissButton = {
                TextButton(onClick = { cartOpen = false }) {
                    Text(if (lang == Language.RU) "Назад" else "Orqaga")
                }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Tracker box if order is active
        if (activeOrder != null) {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(
                        if (lang == Language.RU) "Текущий Заказ: ${activeOrder!!.id}" else "Faol buyurtma: ${activeOrder!!.id}",
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleMedium
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Сумма: ${activeOrder!!.totalSum} UZS | ${activeOrder!!.storeName}",
                        style = MaterialTheme.typography.bodySmall
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    // Simulated Tracking Progress Bar
                    val statName = when (activeOrder!!.status) {
                        OrderStatus.SUBMITTED -> if (lang == Language.RU) "Принят 📝" else "Qabul qilindi 📝"
                        OrderStatus.PREPARING -> if (lang == Language.RU) "Готовится 🍛" else "Tayyorlanmoqda 🍛"
                        OrderStatus.SHIPPED -> if (lang == Language.RU) "Курьер в пути 🛵" else "Kuryer yo'lda 🛵"
                        OrderStatus.DELIVERED -> if (lang == Language.RU) "Доставлен! 🎉" else "Etkazib berildi! 🎉"
                    }
                    Text(
                        text = "${if (lang == Language.RU) "Статус:" else "Holati:"} $statName",
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = if (lang == Language.RU) "Заказ еды и курьера 🍲" else "Taomlar va Kuryer buyurtmasi 🍲",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            IconButton(
                onClick = { cartOpen = true },
                modifier = Modifier.testTag("cart_open_trigger_btn")
            ) {
                BadgedBox(
                    badge = { if (cart.isNotEmpty()) Badge { Text("${cart.values.sum()}") } }
                ) {
                    Icon(Icons.Default.ShoppingCart, contentDescription = "Cart", tint = MaterialTheme.colorScheme.primary)
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(bottom = 80.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(stores) { store ->
                Card(
                    shape = RoundedCornerShape(24.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { activeStore = store },
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                ) {
                    Column {
                        Box {
                            AsyncImage(
                                model = store.dishes.firstOrNull()?.imageUrl ?: "",
                                contentDescription = "store cover",
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(110.dp)
                                    .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)),
                                contentScale = ContentScale.Crop
                            )
                            if (store.isHalal) {
                                Box(
                                    modifier = Modifier
                                        .align(Alignment.TopEnd)
                                        .background(Color(0xFF00E676), RoundedCornerShape(bottomStart = 8.dp))
                                        .padding(horizontal = 6.dp, vertical = 2.dp)
                                ) {
                                    Text("HALAL ✅", style = MaterialTheme.typography.labelSmall, color = Color.White, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                        Column(modifier = Modifier.padding(10.dp)) {
                            Text(store.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = if (lang == Language.RU) store.categoryRu else store.categoryUz,
                                    style = MaterialTheme.typography.bodySmall, color = Color.Gray
                                )
                                Text(
                                    text = "⭐ ${store.rating} | ⏱️ ${if (lang == Language.RU) store.deliveryTimeRu else store.deliveryTimeUz}",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ChatScreen(
    viewModel: AppViewModel,
    lang: Language
) {
    val rooms by viewModel.chatRooms.collectAsState()
    val chatMessages by viewModel.chatMessages.collectAsState()

    var activeRoomKey by remember { mutableStateOf("gen") }
    var chatMsgInput by remember { mutableStateOf("") }

    val filteredMessages = chatMessages.filter { it.roomId == activeRoomKey }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = if (lang == Language.RU) "Каналы махалли Бекабада 💬" else "Bekobod mahalla kanallari 💬",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Horizontal Rooms Tab Bar
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(rooms) { r ->
                val isActive = activeRoomKey == r.id
                FilterChip(
                    selected = isActive,
                    onClick = { activeRoomKey = r.id },
                    label = { Text(if (lang == Language.RU) r.nameRu else r.nameUz) },
                    modifier = Modifier.testTag("chat_room_chip_${r.id}")
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Chats body
        Box(
            modifier = Modifier
                .weight(1f)
                .border(1.dp, Color.LightGray.copy(alpha = 0.5f), RoundedCornerShape(12.dp))
                .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.15f))
        ) {
            val listState = rememberLazyListState()
            LaunchedEffect(filteredMessages.size) {
                if (filteredMessages.isNotEmpty()) {
                    listState.animateScrollToItem(filteredMessages.size - 1)
                }
            }
            LazyColumn(
                state = listState,
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(filteredMessages) { msg ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = if (msg.isMe) Arrangement.End else Arrangement.Start,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        if (!msg.isMe) {
                            Text(msg.senderAvatar, fontSize = 24.sp, modifier = Modifier.padding(end = 6.dp))
                        }
                        Column(
                            horizontalAlignment = if (msg.isMe) Alignment.End else Alignment.Start
                        ) {
                            Card(
                                colors = CardDefaults.cardColors(
                                    containerColor = if (msg.isMe) 
                                        MaterialTheme.colorScheme.primaryContainer 
                                    else 
                                        MaterialTheme.colorScheme.surfaceVariant
                                ),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Column(modifier = Modifier.padding(8.dp)) {
                                    if (!msg.isMe) {
                                        Text(msg.senderName, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                                    }
                                    Text(msg.text, style = MaterialTheme.typography.bodySmall)
                                }
                            }
                            Text(msg.time, style = MaterialTheme.typography.labelSmall, color = Color.Gray, fontSize = 10.sp)
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Message input fields
        OutlinedTextField(
            value = chatMsgInput,
            onValueChange = { chatMsgInput = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 65.dp)
                .testTag("chat_room_text_input"),
            placeholder = { Text(if (lang == Language.RU) "Отправить сообщение в чат блогов..." else "Guruhga xabar yozish...") },
            trailingIcon = {
                IconButton(
                    onClick = {
                        if (chatMsgInput.isNotBlank()) {
                            viewModel.sendChatMessage(activeRoomKey, chatMsgInput)
                            chatMsgInput = ""
                        }
                    },
                    modifier = Modifier.testTag("send_chat_msg_btn")
                ) {
                    Icon(Icons.Default.Send, contentDescription = "Send", tint = MaterialTheme.colorScheme.primary)
                }
            }
        )
    }
}

@Composable
fun IssuesScreen(
    viewModel: AppViewModel,
    lang: Language
) {
    val issueList by viewModel.issues.collectAsState()

    var sheetOpen by remember { mutableStateOf(false) }
    var titleIn by remember { mutableStateOf("") }
    var descIn by remember { mutableStateOf("") }
    var addressIn by remember { mutableStateOf("") }
    var categoryIn by remember { mutableStateOf(IssueCategory.ROADS) }

    val context = LocalContext.current

    // Add Issue form dialog popup
    if (sheetOpen) {
        AlertDialog(
            onDismissRequest = { sheetOpen = false },
            title = { Text(if (lang == Language.RU) "Сообщить о городской проблеме 📝" else "Shahar muammosini yo'llash 📝") },
            text = {
                Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                    OutlinedTextField(
                        value = titleIn,
                        onValueChange = { titleIn = it },
                        label = { Text(if (lang == Language.RU) "Что случилось?" else "Sarlavha") },
                        modifier = Modifier.fillMaxWidth().testTag("issue_title_input")
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedTextField(
                        value = descIn,
                        onValueChange = { descIn = it },
                        label = { Text(if (lang == Language.RU) "Подробное описание проблемы..." else "Batafsil tavsifi...") },
                        modifier = Modifier.fillMaxWidth().testTag("issue_desc_input")
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedTextField(
                        value = addressIn,
                        onValueChange = { addressIn = it },
                        label = { Text(if (lang == Language.RU) "Адрес/Ориентир" else "Manzil/Mo'ljal") },
                        modifier = Modifier.fillMaxWidth().testTag("issue_address_input")
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(if (lang == Language.RU) "Категория:" else "Bo'lim:", fontWeight = FontWeight.Bold)
                    
                    val listCats = IssueCategory.values()
                    Row(modifier = Modifier.horizontalScroll(rememberScrollState())) {
                        listCats.forEach { cat ->
                            FilterChip(
                                selected = categoryIn == cat,
                                onClick = { categoryIn = cat },
                                label = { Text(cat.name) },
                                modifier = Modifier.padding(horizontal = 4.dp).testTag("issue_chip_${cat.name}")
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = if (lang == Language.RU) "📷 [Фото] - Имитация загрузки снимка" else "📷 [Rasm] - Rasm yuklash imitatsiyasi",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(vertical = 4.dp)
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (titleIn.isNotBlank() && descIn.isNotBlank() && addressIn.isNotBlank()) {
                            viewModel.submitCityIssue(titleIn, descIn, categoryIn, addressIn)
                            titleIn = ""
                            descIn = ""
                            addressIn = ""
                            sheetOpen = false
                            Toast.makeText(context, if (lang == Language.RU) "Обращение принято хокимиятом!" else "Murojaat qabul qilindi!", Toast.LENGTH_SHORT).show()
                        }
                    },
                    modifier = Modifier.testTag("issue_submit_btn")
                ) {
                    Text(if (lang == Language.RU) "Отправить" else "Yuborish")
                }
            },
            dismissButton = {
                TextButton(onClick = { sheetOpen = false }) {
                    Text(if (lang == Language.RU) "Отмена" else "Bekor")
                }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = if (lang == Language.RU) "Проблемы города Бекабад 🚧" else "Bekobod shahar muammolari 🚧",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    if (lang == Language.RU) "Напрямую в коммунальные службы" else "Kommunal xizmatlarga to’g’ridan-to’g’ri",
                    style = MaterialTheme.typography.bodySmall, color = Color.Gray
                )
            }
            FloatingActionButton(
                onClick = { sheetOpen = true },
                shape = CircleShape,
                containerColor = MaterialTheme.colorScheme.error,
                contentColor = Color.White,
                modifier = Modifier
                    .size(50.dp)
                    .testTag("launch_issue_form_btn")
            ) {
                Icon(Icons.Default.Add, contentDescription = "Submit Ticket")
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Tickets listing
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(bottom = 80.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(issueList) { issue ->
                Card(
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            val badgeColor = when (issue.status) {
                                IssueStatus.SUBMITTED -> Color(0xFFEF5350)
                                IssueStatus.UNDER_REVIEW -> Color(0xFFFFB74D)
                                IssueStatus.WORK_IN_PROGRESS -> Color(0xFF29B6F6)
                                IssueStatus.RESOLVED -> Color(0xFF66BB6A)
                            }
                            Box(
                                modifier = Modifier
                                    .background(badgeColor, RoundedCornerShape(12.dp))
                                    .padding(horizontal = 10.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    text = issue.status.name,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Text(issue.date, style = MaterialTheme.typography.labelSmall, color = Color.Gray)
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(issue.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(issue.description, style = MaterialTheme.typography.bodyMedium, color = Color.DarkGray)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("📍 ${issue.address}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)

                        Divider(modifier = Modifier.padding(vertical = 10.dp))

                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Button(
                                onClick = { viewModel.upvoteIssue(issue.id) },
                                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.15f), contentColor = MaterialTheme.colorScheme.primary),
                                shape = CircleShape,
                                modifier = Modifier
                                    .height(32.dp)
                                    .testTag("upvote_btn_${issue.id}"),
                                contentPadding = PaddingValues(horizontal = 12.dp)
                            ) {
                                Text("👍 ${if (lang == Language.RU) "Голосов" else "Ovozlar"}: ${issue.upvotes}", fontSize = 11.sp)
                            }

                            Text(
                                text = "Категория: ${issue.category.name}",
                                style = MaterialTheme.typography.labelSmall, color = Color.Gray
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CabinetScreen(
    viewModel: AppViewModel,
    lang: Language,
    onNavigate: (Section) -> Unit
) {
    val prof by viewModel.userProfile.collectAsState()
    val history by viewModel.actionHistory.collectAsState()
    val ads by viewModel.classifieds.collectAsState()

    var nameInput by remember { mutableStateOf(prof.name) }
    var phoneInput by remember { mutableStateOf(prof.phone) }
    var emailInput by remember { mutableStateOf(prof.email) }
    var selectedRole by remember { mutableStateOf(prof.userRole) }

    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            if (lang == Language.RU) "Кабинет Жителя Бекабада 👤" else "Bekobod Fuqaro Kabineti 👤",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Black
        )

        // Profile input details card
        Card(
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f), RoundedCornerShape(20.dp)),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(if (lang == Language.RU) "Настройки Профиля" else "Profil Sozlamalari", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                
                OutlinedTextField(
                    value = nameInput,
                    onValueChange = { nameInput = it },
                    label = { Text(if (lang == Language.RU) "ФИО" else "Ism sharifingiz") },
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth().testTag("profile_fio_input"),
                    singleLine = true
                )

                OutlinedTextField(
                    value = phoneInput,
                    onValueChange = { phoneInput = it },
                    label = { Text(if (lang == Language.RU) "Номер телефона" else "Telefon raqamingiz") },
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth().testTag("profile_phone_input"),
                    singleLine = true
                )

                OutlinedTextField(
                    value = emailInput,
                    onValueChange = { emailInput = it },
                    label = { Text("E-mail") },
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth().testTag("profile_email_input"),
                    singleLine = true
                )

                // Role Chooser
                Text(if (lang == Language.RU) "Ваш статус в городе:" else "Shahardagi rolingiz:", style = MaterialTheme.typography.labelSmall)
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    val rolesList = listOf(UserRole.USER, UserRole.BUSINESS, UserRole.ADMIN)
                    rolesList.forEach { r ->
                        val isSel = selectedRole == r
                        Button(
                            onClick = { selectedRole = r },
                            colors = ButtonDefaults.buttonColors(containerColor = if (isSel) MaterialTheme.colorScheme.primary else Color.Gray),
                            shape = CircleShape,
                            modifier = Modifier
                                .weight(1f)
                                .height(38.dp)
                        ) {
                            Text(r.name, fontSize = 9.sp)
                        }
                    }
                }

                Button(
                    onClick = {
                        viewModel.updateProfile(nameInput, phoneInput, emailInput, selectedRole)
                        Toast.makeText(context, if (lang == Language.RU) "Данные сохранены!" else "Ma'lumotlar saqlandi!", Toast.LENGTH_SHORT).show()
                    },
                    shape = CircleShape,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("save_profile_btn")
                ) {
                    Text(if (lang == Language.RU) "Сохранить профиль" else "Saqlash")
                }
            }
        }

        // Favorites quick status list
        Card(
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f), RoundedCornerShape(20.dp)),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text(
                    text = if (lang == Language.RU) "Избранные объявления ❤️ (${prof.favoritesList.size})" else "Saralangan e'lonlar ❤️ (${prof.favoritesList.size})",
                    fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium
                )
                if (prof.favoritesList.isEmpty()) {
                    Text(if (lang == Language.RU) "Вы еще ничего не добавили" else "Hali hech narsa qo'shmadingiz", color = Color.Gray, style = MaterialTheme.typography.bodySmall)
                } else {
                    prof.favoritesList.forEach { favId ->
                        val item = ads.firstOrNull { it.id == favId }
                        if (item != null) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { onNavigate(Section.CLASSIFIEDS) }
                                    .padding(vertical = 4.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(if (lang == Language.RU) item.titleRu else item.titleUz, maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodySmall)
                                Text(if (lang == Language.RU) item.priceRu else item.priceUz, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                }
            }
        }

        // Action history feed
        Card(
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f), RoundedCornerShape(20.dp)),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text(if (lang == Language.RU) "История действий в приложении 📜" else "Ilovadagi harakatlar tarixi 📜", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(4.dp))
                history.forEach { hist ->
                    Text(text = hist, style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(vertical = 2.dp))
                }
            }
        }

        // Action Buttons to sub-panels
        if (prof.userRole == UserRole.BUSINESS) {
            Button(
                onClick = { onNavigate(Section.BUSINESS) },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00ACC1)),
                modifier = Modifier.fillMaxWidth().testTag("go_to_business_sub_btn")
            ) {
                Text(if (lang == Language.RU) "Управление Бизнесом 💼" else "Tadbirkorlik Paneli 💼")
            }
        }

        if (prof.userRole == UserRole.ADMIN) {
            Button(
                onClick = { onNavigate(Section.ADMIN) },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                modifier = Modifier.fillMaxWidth().testTag("go_to_admin_sub_btn")
            ) {
                Text(if (lang == Language.RU) "Панель Хокимията / Админ 🏛️" else "Hokimiyat / Admin paneli 🏛️")
            }
        }
        
        Spacer(modifier = Modifier.height(60.dp))
    }
}

@Composable
fun BusinessScreen(
    viewModel: AppViewModel,
    lang: Language
) {
    val promos by viewModel.promos.collectAsState()

    var promoTitle by remember { mutableStateOf("") }
    var promoDesc by remember { mutableStateOf("") }
    var discountPercent by remember { mutableStateOf("10") }
    var couponCode by remember { mutableStateOf("PROMO10") }

    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            if (lang == Language.RU) "Кабинет Бизнес-Партнера 💼" else "Tadbirkorlik Shaxsiy Kabineti 💼",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Black
        )

        // Store active overview stats
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text(if (lang == Language.RU) "Аналитика вашей страницы" else "Sahifangiz tahlili", fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Column {
                        Text(if (lang == Language.RU) "Просмотры:" else "Ko'rishlar:", style = MaterialTheme.typography.bodySmall)
                        Text("1,245", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge)
                    }
                    Column {
                        Text(if (lang == Language.RU) "Заказы:" else "Buyurtmalar:", style = MaterialTheme.typography.bodySmall)
                        Text("14 faol", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
                    }
                    Column {
                        Text(if (lang == Language.RU) "Рейтинг:" else "Reyting:", style = MaterialTheme.typography.bodySmall)
                        Text("★ 4.8", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleLarge, color = Color(0xFFFFB300))
                    }
                }
            }
        }

        // Add Promotion Promo Coupon generator
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(if (lang == Language.RU) "Создать Акцию / Скидку" else "Aksiya / Chegirma yaratish", fontWeight = FontWeight.Bold)
                
                OutlinedTextField(
                    value = promoTitle,
                    onValueChange = { promoTitle = it },
                    label = { Text(if (lang == Language.RU) "Название акции" else "Chegirma nomi") },
                    modifier = Modifier.fillMaxWidth().testTag("promo_title_input")
                )

                OutlinedTextField(
                    value = promoDesc,
                    onValueChange = { promoDesc = it },
                    label = { Text(if (lang == Language.RU) "Описание скидки..." else "Ushbu aksiya haqida...") },
                    modifier = Modifier.fillMaxWidth().testTag("promo_desc_input")
                )

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = discountPercent,
                        onValueChange = { discountPercent = it },
                        label = { Text(if (lang == Language.RU) "Скидка %" else "Foiz") },
                        modifier = Modifier.weight(1f).testTag("promo_pct_input")
                    )
                    OutlinedTextField(
                        value = couponCode,
                        onValueChange = { couponCode = it },
                        label = { Text(if (lang == Language.RU) "Промокод" else "Kod") },
                        modifier = Modifier.weight(1.5f).testTag("promo_code_input")
                    )
                }

                Button(
                    onClick = {
                        if (promoTitle.isNotBlank() && couponCode.isNotBlank()) {
                            viewModel.addPromo(promoTitle, promoDesc, discountPercent.toIntOrNull() ?: 10, couponCode)
                            promoTitle = ""
                            promoDesc = ""
                            Toast.makeText(context, if (lang == Language.RU) "Акция успешно опубликована!" else "Aksiya yuklandi!", Toast.LENGTH_SHORT).show()
                        }
                    },
                    modifier = Modifier.fillMaxWidth().testTag("publish_promo_btn")
                ) {
                    Text(if (lang == Language.RU) "Опубликовать Купон" else "Kuponni chiqarish")
                }
            }
        }

        // List active deals
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text(if (lang == Language.RU) "Ваши активные предложения" else "Sizning faol aksiyalaringiz", fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 8.dp))
                promos.filter { it.businessName == "Мой Бизнес" }.forEach { p ->
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(p.titleRu, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodySmall)
                            Text("ПРОМОКОД: ${p.promoCode}", style = MaterialTheme.typography.labelSmall, color = Color.Gray)
                        }
                        Text("-${p.discountPercent}%", color = Color.Red, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
        
        Spacer(modifier = Modifier.height(70.dp))
    }
}

@Composable
fun AdminScreen(
    viewModel: AppViewModel,
    lang: Language
) {
    val ads by viewModel.classifieds.collectAsState()
    val issues by viewModel.issues.collectAsState()

    var nTitleRu by remember { mutableStateOf("") }
    var nTitleUz by remember { mutableStateOf("") }
    var nDescRu by remember { mutableStateOf("") }
    var nDescUz by remember { mutableStateOf("") }

    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Red Hot Admin HUD Layout
        Text(
            if (lang == Language.RU) "Панель Управления Хокимията 🏛️" else "Hokimiyat Ma'muriyat paneli 🏛️",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Black,
            color = Color.Red
        )

        // 1. Analytics & Municipal Health Visual charts
        Card {
            Column(modifier = Modifier.padding(14.dp)) {
                Text("Статистика портала Бекабад", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(10.dp))
                
                // Canvas drawn Mini bar-chart metrics
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(110.dp)
                ) {
                    val w = size.width
                    val h = size.height

                    // Drawing bars for: Ads moderations, complaints, users
                    // Ads (Height progress: 70%)
                    drawRect(color = Color(0xFF29B6F6), size = androidx.compose.ui.geometry.Size(w * 0.15f, h * 0.7f), topLeft = Offset(w * 0.1f, h * 0.3f))
                    // Tickets (Height progress: 40%)
                    drawRect(color = Color(0xFFEF5350), size = androidx.compose.ui.geometry.Size(w * 0.15f, h * 0.4f), topLeft = Offset(w * 0.42f, h * 0.6f))
                    // Active (Height progress: 90%)
                    drawRect(color = Color(0xFF66BB6A), size = androidx.compose.ui.geometry.Size(w * 0.15f, h * 0.9f), topLeft = Offset(w * 0.75f, h * 0.1f))
                }
                
                Spacer(modifier = Modifier.height(6.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
                    Text("Объявы (70%)", fontSize = 10.sp, color = Color.Gray)
                    Text("Проблемы (40%)", fontSize = 10.sp, color = Color.Gray)
                    Text("Посещаемость (90%)", fontSize = 10.sp, color = Color.Gray)
                }
            }
        }

        // 2. Publish Hokimiyat announcements & news directly
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(if (lang == Language.RU) "Опубликовать Новость Общества" else "Shahar yangiligini joylashtirish", fontWeight = FontWeight.Bold)
                
                OutlinedTextField(
                    value = nTitleRu,
                    onValueChange = { nTitleRu = it },
                    label = { Text("Заголовок RU") },
                    modifier = Modifier.fillMaxWidth().testTag("admin_news_title_ru"),
                    singleLine = true
                )
                OutlinedTextField(
                    value = nTitleUz,
                    onValueChange = { nTitleUz = it },
                    label = { Text("Sarlavha UZ") },
                    modifier = Modifier.fillMaxWidth().testTag("admin_news_title_uz"),
                    singleLine = true
                )
                OutlinedTextField(
                    value = nDescRu,
                    onValueChange = { nDescRu = it },
                    label = { Text("Текст RU...") },
                    modifier = Modifier.fillMaxWidth().testTag("admin_news_desc_ru")
                )
                OutlinedTextField(
                    value = nDescUz,
                    onValueChange = { nDescUz = it },
                    label = { Text("Matn UZ...") },
                    modifier = Modifier.fillMaxWidth().testTag("admin_news_desc_uz")
                )

                Button(
                    onClick = {
                        if (nTitleRu.isNotBlank() && nDescRu.isNotBlank()) {
                            viewModel.addNews(nTitleRu, nTitleUz, nDescRu, nDescUz)
                            nTitleRu = ""
                            nTitleUz = ""
                            nDescRu = ""
                            nDescUz = ""
                            Toast.makeText(context, if (lang == Language.RU) "Новость успешно добавлена на Главную!" else "Yangilik e'lon qilindi!", Toast.LENGTH_SHORT).show()
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                    modifier = Modifier.fillMaxWidth().testTag("admin_news_publish_btn")
                ) {
                    Text(if (lang == Language.RU) "Разместить во всех лентах" else "Lentalarga chiqarish")
                }
            }
        }

        // 3. Moderation of Listings (Classifieds soft removal)
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text(if (lang == Language.RU) "Модерация объявлений OLX" else "E'lonlar moderatsiyasi", fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 8.dp))
                ads.forEach { ad ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(ad.titleRu, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodySmall, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            Text("Автор: ${ad.authorName}", style = MaterialTheme.typography.labelSmall)
                        }
                        IconButton(
                            onClick = { 
                                viewModel.deleteAd(ad.id)
                                Toast.makeText(context, if (lang == Language.RU) "Удалено модератором!" else "O'chirildi!", Toast.LENGTH_SHORT).show()
                            },
                            modifier = Modifier.testTag("admin_del_ad_${ad.id}")
                        ) {
                            Icon(Icons.Default.Delete, contentDescription = "Delete Ad", tint = Color.Red)
                        }
                    }
                }
            }
        }

        // 4. Municipal Problem Ticket processing controls
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text(if (lang == Language.RU) "Обработка городских проблем" else "Murojaatlarni boshqarish", fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 8.dp))
                issues.forEach { issue ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(issue.title, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodySmall, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            Text("Текущий статус: ${issue.status}", style = MaterialTheme.typography.labelSmall, color = Color.Gray)
                        }
                        
                        Row {
                            TextButton(
                                onClick = { 
                                    viewModel.updateIssueStatus(issue.id, IssueStatus.RESOLVED)
                                    Toast.makeText(context, "Статус: RESOLVED ✅", Toast.LENGTH_SHORT).show()
                                },
                                modifier = Modifier.testTag("resolve_issue_btn_${issue.id}")
                            ) {
                                Text("RESOLVED", color = Color(0xFF4CAF50), fontSize = 10.sp)
                            }
                            Spacer(modifier = Modifier.width(4.dp))
                            TextButton(
                                onClick = { 
                                    viewModel.updateIssueStatus(issue.id, IssueStatus.WORK_IN_PROGRESS)
                                    Toast.makeText(context, "Статус: WIP 🛠️", Toast.LENGTH_SHORT).show()
                                },
                                modifier = Modifier.testTag("wip_issue_btn_${issue.id}")
                            ) {
                                Text("W.I.P", color = Color(0xFF0277BD), fontSize = 10.sp)
                            }
                        }
                    }
                    Divider(color = Color.LightGray.copy(alpha = 0.3f))
                }
            }
        }
        
        Spacer(modifier = Modifier.height(70.dp))
    }
}
