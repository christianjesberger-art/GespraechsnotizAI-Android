package de.gespraechsnotizai.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF101719)
private val Surface = Color(0xFF1B292C)
private val Teal = Color(0xFF43C6B5)
private val MainText = Color(0xFFE4EEEE)
private val MutedText = Color(0xFFA8B8B8)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { GespraechsnotizApp() }
    }
}

@Composable
fun GespraechsnotizApp() {
    var selected by remember { mutableStateOf("Übersicht") }
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Teal,
            background = Background,
            surface = Surface,
            onBackground = MainText,
            onSurface = MainText
        )
    ) {
        Scaffold(
            containerColor = Background,
            bottomBar = {
                NavigationBar(containerColor = Surface, contentColor = MainText) {
                    NavigationBarItem(
                        selected = selected == "Übersicht",
                        onClick = { selected = "Übersicht" },
                        icon = { Icon(Icons.Default.Folder, contentDescription = null) },
                        label = { Text("Projekte") }
                    )
                    NavigationBarItem(
                        selected = selected == "KI-Chat",
                        onClick = { selected = "KI-Chat" },
                        icon = { Icon(Icons.Default.Chat, contentDescription = null) },
                        label = { Text("KI-Chat") }
                    )
                    NavigationBarItem(
                        selected = selected == "Aufnahme",
                        onClick = { selected = "Aufnahme" },
                        icon = { Icon(Icons.Default.Mic, contentDescription = null) },
                        label = { Text("Aufnahme") }
                    )
                    NavigationBarItem(
                        selected = selected == "Einstellungen",
                        onClick = { selected = "Einstellungen" },
                        icon = { Icon(Icons.Default.Settings, contentDescription = null) },
                        label = { Text("Mehr") }
                    )
                }
            }
        ) { padding ->
            when (selected) {
                "KI-Chat" -> ChatScreen(Modifier.padding(padding))
                "Aufnahme" -> PlaceholderScreen(
                    "Sprachaufnahme",
                    "Die lokale Aufnahme und Transkription werden als nächster Schritt integriert.",
                    Modifier.padding(padding)
                )
                "Einstellungen" -> PlaceholderScreen(
                    "Einstellungen",
                    "Modelle, Speicher und Datenschutz werden hier später verwaltet.",
                    Modifier.padding(padding)
                )
                else -> HomeScreen(Modifier.padding(padding))
            }
        }
    }
}

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    Column(
        modifier.fillMaxSize().padding(22.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        Spacer(Modifier.height(12.dp))
        Text("GesprächsnotizAI", color = MainText, fontSize = 27.sp, fontWeight = FontWeight.Bold)
        Text("Dein lokaler KI-Assistent", color = Teal, fontSize = 15.sp)
        Card(colors = CardDefaults.cardColors(containerColor = Surface), shape = RoundedCornerShape(20.dp)) {
            Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Willkommen", color = MainText, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
                Text(
                    "Hier entsteht deine unabhängige Android-Version – mit lokaler KI, Gesprächsaufnahme und Projektgedächtnis.",
                    color = MutedText, lineHeight = 22.sp
                )
            }
        }
        Text("Schnellzugriff", color = MainText, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
        QuickTile("KI-Gesprächspartner", "Lokal chatten und Fragen stellen", Icons.Default.Chat)
        QuickTile("Gespräch aufnehmen", "Aufnahme und Transkription", Icons.Default.Mic)
        QuickTile("Meine Projekte", "Gespräche und Dokumente organisieren", Icons.Default.Folder)
        Spacer(Modifier.weight(1f))
        Text("Version 0.1.0 · Offline-first", color = MutedText, fontSize = 12.sp)
    }
}

@Composable
fun QuickTile(title: String, subtitle: String, icon: androidx.compose.ui.graphics.vector.ImageVector) {
    Card(colors = CardDefaults.cardColors(containerColor = Surface), shape = RoundedCornerShape(16.dp)) {
        Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = null, tint = Teal, modifier = Modifier.size(28.dp))
            Spacer(Modifier.width(14.dp))
            Column {
                Text(title, color = MainText, fontWeight = FontWeight.SemiBold)
                Text(subtitle, color = MutedText, fontSize = 13.sp)
            }
        }
    }
}

@Composable
fun ChatScreen(modifier: Modifier = Modifier) {
    var message by remember { mutableStateOf("") }
    Column(modifier.fillMaxSize().padding(20.dp)) {
        Text("KI-Gesprächspartner", color = MainText, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Text("Der Chat ist vorbereitet. Die lokale Sprachmodell-Engine folgt im nächsten Entwicklungsschritt.", color = MutedText)
        Spacer(Modifier.height(18.dp))
        Card(
            modifier = Modifier.fillMaxWidth().weight(1f),
            colors = CardDefaults.cardColors(containerColor = Surface),
            shape = RoundedCornerShape(18.dp)
        ) {
            LazyColumn(Modifier.fillMaxSize().padding(16.dp)) {
                item {
                    Text("Hallo! Ich bin dein GesprächsnotizAI-Assistent. Sobald das lokale KI-Modell integriert ist, können wir hier vollständig offline miteinander sprechen.", color = MainText, lineHeight = 23.sp)
                }
            }
        }
        Spacer(Modifier.height(12.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
                value = message,
                onValueChange = { message = it },
                modifier = Modifier.weight(1f),
                placeholder = { Text("Nachricht eingeben…") },
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Teal,
                    unfocusedBorderColor = Surface,
                    focusedTextColor = MainText,
                    unfocusedTextColor = MainText
                )
            )
            Spacer(Modifier.width(8.dp))
            Button(onClick = { message = "" }, enabled = message.isNotBlank()) {
                Text("Senden")
            }
        }
    }
}

@Composable
fun PlaceholderScreen(title: String, description: String, modifier: Modifier = Modifier) {
    Column(
        modifier.fillMaxSize().padding(22.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(title, color = MainText, fontSize = 25.sp, fontWeight = FontWeight.Bold)
        Text(description, color = MutedText, lineHeight = 23.sp)
        Text("In Vorbereitung", color = Teal, fontWeight = FontWeight.SemiBold)
    }
}
