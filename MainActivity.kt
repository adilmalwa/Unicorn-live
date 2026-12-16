package com.unicornlive.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF100D1F)
private val Purple = Color(0xFF8B5CF6)
private val Pink = Color(0xFFEC4899)
private val Muted = Color(0xFFB9B3CC)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { UnicornApp() }
    }
}

@Composable
fun UnicornApp() {
    var tab by remember { mutableStateOf("Discover") }
    var selectedRoom by remember { mutableStateOf<String?>(null) }
    MaterialTheme(colorScheme = darkColorScheme(
        primary = Purple, secondary = Pink, background = Ink, surface = Color(0xFF1B1730)
    )) {
        Surface(Modifier.fillMaxSize(), color = Ink) {
            if (selectedRoom != null) {
                RoomPreview(selectedRoom!!) { selectedRoom = null }
            } else {
                Column(Modifier.fillMaxSize()) {
                    Header()
                    when (tab) {
                        "Discover" -> DiscoverScreen { selectedRoom = it }
                        "Following" -> SimpleScreen("Following", "Creators you follow will appear here.")
                        "Inbox" -> SimpleScreen("Inbox", "Your messages and notifications will appear here.")
                        "Profile" -> ProfileScreen()
                    }
                    Spacer(Modifier.weight(1f))
                    NavigationBar(containerColor = Color(0xFF171329), contentColor = Color.White) {
                        listOf(
                            "Discover" to Icons.Default.Explore,
                            "Following" to Icons.Default.Favorite,
                            "Inbox" to Icons.Default.ChatBubble,
                            "Profile" to Icons.Default.Person
                        ).forEach { (name, icon) ->
                            NavigationBarItem(
                                selected = tab == name,
                                onClick = { tab = name },
                                icon = { Icon(icon, contentDescription = name) },
                                label = { Text(name, fontSize = 10.sp) },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = Color.White,
                                    selectedTextColor = Color.White,
                                    indicatorColor = Purple,
                                    unselectedIconColor = Muted,
                                    unselectedTextColor = Muted
                                )
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun Header() {
    Row(
        Modifier.fillMaxWidth().background(Ink).padding(horizontal = 18.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("🦄", fontSize = 28.sp)
        Spacer(Modifier.width(8.dp))
        Column(Modifier.weight(1f)) {
            Text("UNICORN LIVE", color = Color.White, fontWeight = FontWeight.Black, fontSize = 19.sp)
            Text("Connect • Stream • Shine", color = Muted, fontSize = 10.sp)
        }
        Surface(color = Color(0xFF292143), shape = RoundedCornerShape(20.dp)) {
            Row(Modifier.padding(horizontal = 12.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Circle, null, tint = Color(0xFFFBBF24), modifier = Modifier.size(10.dp))
                Spacer(Modifier.width(6.dp))
                Text("0 Coins", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

data class LiveRoom(val name: String, val host: String, val viewers: String, val category: String, val emoji: String)

@Composable
fun DiscoverScreen(openRoom: (String) -> Unit) {
    val rooms = listOf(
        LiveRoom("Chill & Chat", "StarHost", "1.2K", "Chat", "🎤"),
        LiveRoom("Music Lounge", "MelodyLive", "856", "Music", "🎶"),
        LiveRoom("Gaming Zone", "ProPlayer", "2.4K", "Gaming", "🎮"),
        LiveRoom("Friends Hangout", "SunnyDay", "430", "Social", "✨")
    )
    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item {
            Text("Discover live", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Bold)
            Text("Find a room and join the conversation", color = Muted, fontSize = 13.sp)
            Spacer(Modifier.height(14.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("For You", "Chat", "Music", "Gaming").forEachIndexed { i, label ->
                    Surface(color = if (i == 0) Purple else Color(0xFF28223D), shape = CircleShape) {
                        Text(label, Modifier.padding(horizontal = 14.dp, vertical = 9.dp), color = Color.White, fontSize = 12.sp)
                    }
                }
            }
        }
        item {
            Box(
                Modifier.fillMaxWidth().height(150.dp)
                    .background(Brush.linearGradient(listOf(Color(0xFF5425A8), Color(0xFFB83280))), RoundedCornerShape(22.dp))
                    .padding(18.dp)
            ) {
                Column(Modifier.align(Alignment.CenterStart)) {
                    Text("YOUR STAGE. YOUR COMMUNITY.", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Text("Go LIVE and shine", color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.Black)
                    Text("Creator tools coming soon", color = Color.White.copy(alpha = .8f), fontSize = 12.sp)
                }
                Text("🦄", Modifier.align(Alignment.CenterEnd), fontSize = 52.sp)
            }
        }
        item { Text("Popular rooms", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp) }
        items(rooms) { room ->
            Row(
                Modifier.fillMaxWidth().background(Color(0xFF211B36), RoundedCornerShape(18.dp))
                    .clickable { openRoom(room.name) }.padding(14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(Modifier.size(58.dp).background(Brush.linearGradient(listOf(Purple, Pink)), RoundedCornerShape(16.dp)), contentAlignment = Alignment.Center) {
                    Text(room.emoji, fontSize = 27.sp)
                }
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(room.name, color = Color.White, fontWeight = FontWeight.Bold)
                    Text("${room.host} • ${room.category}", color = Muted, fontSize = 12.sp)
                    Text("● LIVE  ${room.viewers} watching", color = Color(0xFFFF7AAE), fontSize = 11.sp)
                }
                Icon(Icons.Default.ChevronRight, null, tint = Muted)
            }
        }
    }
}

@Composable
fun RoomPreview(room: String, back: () -> Unit) {
    Column(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFF432078), Ink)))) {
        Row(Modifier.fillMaxWidth().padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = back) { Icon(Icons.Default.ArrowBack, null, tint = Color.White) }
            Text(room, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 19.sp)
            Spacer(Modifier.weight(1f))
            Text("● LIVE", color = Color(0xFFFF7AAE), fontWeight = FontWeight.Bold)
        }
        Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("🦄", fontSize = 76.sp)
                Text("Live room preview", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Text("Video streaming will be connected in the next build.", color = Muted, fontSize = 12.sp)
            }
        }
        Column(Modifier.fillMaxWidth().background(Color(0xFF171329)).padding(16.dp)) {
            Text("Welcome to the room! Keep chat respectful.", color = Muted, fontSize = 12.sp)
            Spacer(Modifier.height(12.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                OutlinedTextField(value = "", onValueChange = {}, modifier = Modifier.weight(1f), placeholder = { Text("Say something…") }, singleLine = true)
                Spacer(Modifier.width(8.dp))
                Icon(Icons.Default.Favorite, null, tint = Pink)
                Spacer(Modifier.width(12.dp))
                Icon(Icons.Default.CardGiftcard, null, tint = Color(0xFFFBBF24))
            }
        }
    }
}

@Composable
fun ProfileScreen() {
    Column(Modifier.fillMaxSize().padding(22.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Spacer(Modifier.height(28.dp))
        Box(Modifier.size(92.dp).background(Brush.linearGradient(listOf(Purple, Pink)), CircleShape), contentAlignment = Alignment.Center) {
            Icon(Icons.Default.Person, null, tint = Color.White, modifier = Modifier.size(48.dp))
        }
        Spacer(Modifier.height(14.dp))
        Text("Your Unicorn profile", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Text("Sign-in and profile setup will be enabled in the connected build.", color = Muted, fontSize = 12.sp)
        Spacer(Modifier.height(24.dp))
        listOf("My wallet", "Creator dashboard", "Privacy & safety", "Settings").forEach {
            Row(Modifier.fillMaxWidth().padding(vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                Text(it, Modifier.weight(1f), color = Color.White)
                Icon(Icons.Default.ChevronRight, null, tint = Muted)
            }
            HorizontalDivider(color = Color(0xFF302944))
        }
    }
}

@Composable
fun SimpleScreen(title: String, description: String) {
    Column(Modifier.fillMaxSize().padding(22.dp)) {
        Text(title, color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Text(description, color = Muted, fontSize = 13.sp)
    }
}
