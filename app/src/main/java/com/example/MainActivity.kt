package com.example

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.*
import com.example.ui.AppViewModel
import com.example.ui.screens.*
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                MainAppShell()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainAppShell(viewModel: AppViewModel = viewModel()) {
    val lang by viewModel.language.collectAsState()
    val section by viewModel.currentSection.collectAsState()
    val profile by viewModel.userProfile.collectAsState()

    val context = LocalContext.current

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = if (lang == Language.RU) "Бекабад" else "Bekobod",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFF22C55E))
                            )
                        }
                        Text(
                            text = if (lang == Language.RU) "ТАШКЕНТСКАЯ ОБЛ." else "TOSHKENT VILOYATI",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.Gray,
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.5.sp
                        )
                    }
                },
                actions = {
                    // Reactive Bilingual Language Switcher Button
                    Button(
                        onClick = { viewModel.toggleLanguage() },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.secondaryContainer,
                            contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                        ),
                        shape = CircleShape,
                        contentPadding = PaddingValues(horizontal = 12.dp),
                        modifier = Modifier
                            .height(36.dp)
                            .testTag("lang_toggle_btn")
                    ) {
                        Text(
                            text = if (lang == Language.RU) "рус 🇷🇺" else "o'zb 🇺🇿",
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.sp
                        )
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    // Quick User Profile/Cabinet Shortcut
                    IconButton(
                        onClick = { viewModel.setSection(Section.CABINET) },
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.15f))
                            .testTag("cabinet_shortcut_btn")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = "Cabinet",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                    
                    Spacer(modifier = Modifier.width(12.dp))
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        },
        bottomBar = {
            // High comfort bottom navigation bar respecting Material Design 3 guidelines and Notch/safe safe areas
            NavigationBar(
                modifier = Modifier
                    .windowInsetsPadding(WindowInsets.navigationBars)
                    .testTag("bottom_nav_bar")
            ) {
                // Bottom tab: Home
                NavigationBarItem(
                    selected = section == Section.HOME,
                    onClick = { viewModel.setSection(Section.HOME) },
                    icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                    label = { Text(if (lang == Language.RU) "Главная" else "Asosiy", fontSize = 10.sp) },
                    modifier = Modifier.testTag("nav_home")
                )
                
                // Bottom tab: Directory
                NavigationBarItem(
                    selected = section == Section.DIRECTORY,
                    onClick = { viewModel.setSection(Section.DIRECTORY) },
                    icon = { Icon(Icons.Default.List, contentDescription = "Directory") },
                    label = { Text(if (lang == Language.RU) "Справочник" else "Idoralar", fontSize = 10.sp) },
                    modifier = Modifier.testTag("nav_directory")
                )

                // Bottom tab: Active simulated GPS Map
                NavigationBarItem(
                    selected = section == Section.MAP,
                    onClick = { viewModel.setSection(Section.MAP) },
                    icon = { Icon(Icons.Default.Place, contentDescription = "Map") },
                    label = { Text(if (lang == Language.RU) "Карта" else "Xarita", fontSize = 10.sp) },
                    modifier = Modifier.testTag("nav_map")
                )

                // Bottom tab: Neighborhood community rooms/bogs
                NavigationBarItem(
                    selected = section == Section.CHATS,
                    onClick = { viewModel.setSection(Section.CHATS) },
                    icon = { Icon(Icons.Default.Send, contentDescription = "Chats") },
                    label = { Text(if (lang == Language.RU) "Чат" else "Chatlar", fontSize = 10.sp) },
                    modifier = Modifier.testTag("nav_chats")
                )

                // Bottom tab: Municipal feedback reporter
                NavigationBarItem(
                    selected = section == Section.ISSUES,
                    onClick = { viewModel.setSection(Section.ISSUES) },
                    icon = { Icon(Icons.Default.Warning, contentDescription = "Issues") },
                    label = { Text(if (lang == Language.RU) "Проблемы" else "Murojaat", fontSize = 10.sp) },
                    modifier = Modifier.testTag("nav_issues")
                )
            }
        },
        floatingActionButton = {
            // Direct emergency dial shortcut trigger floating bubble
            if (section == Section.HOME) {
                FloatingActionButton(
                    onClick = {
                        val d = Intent(Intent.ACTION_DIAL, Uri.parse("tel:112"))
                        context.startActivity(d)
                    },
                    shape = CircleShape,
                    containerColor = MaterialTheme.colorScheme.error,
                    contentColor = Color.White,
                    modifier = Modifier
                        .padding(bottom = 5.dp)
                        .size(64.dp)
                        .testTag("quick_sos_fab")
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text("🆘", fontSize = 18.sp)
                        Text(
                            text = "SOS",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // Animated, highly responsive screen transition router depending on section state flow
            AnimatedContent(
                targetState = section,
                transitionSpec = {
                    fadeIn() togetherWith fadeOut()
                },
                label = "Screen Navigator"
            ) { targetSection ->
                when (targetSection) {
                    Section.HOME -> HomeScreen(viewModel, lang) { viewModel.setSection(it) }
                    Section.DIRECTORY -> DirectoryScreen(viewModel, lang)
                    Section.MAP -> MapScreen(viewModel, lang)
                    Section.MASTERS -> MastersScreen(viewModel, lang)
                    Section.CLASSIFIEDS -> ClassifiedsScreen(viewModel, lang)
                    Section.DELIVERY -> DeliveryScreen(viewModel, lang)
                    Section.CHATS -> ChatScreen(viewModel, lang)
                    Section.ISSUES -> IssuesScreen(viewModel, lang)
                    Section.CABINET -> CabinetScreen(viewModel, lang) { viewModel.setSection(it) }
                    Section.BUSINESS -> BusinessScreen(viewModel, lang)
                    Section.ADMIN -> AdminScreen(viewModel, lang)
                }
            }
        }
    }
}
