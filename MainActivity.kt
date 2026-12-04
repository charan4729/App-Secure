package com.appsecure

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF071426)
private val Panel = Color(0xFF10243D)
private val Blue = Color(0xFF60A5FA)
private val Muted = Color(0xFFA9BDD5)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { AppSecureApp() }
    }
}

private data class Feature(val title: String, val subtitle: String, val icon: ImageVector)

@Composable
fun AppSecureApp() {
    val features = listOf(
        Feature("Location", "Location details", Icons.Default.LocationOn),
        Feature("Screen Time", "Usage overview", Icons.Default.AccessTime),
        Feature("App Usage", "Activity details", Icons.Default.Apps),
        Feature("Website Control", "Web settings", Icons.Default.Language),
        Feature("Screen", "Screen access", Icons.Default.Monitor),
        Feature("Camera", "Front & Back", Icons.Default.CameraAlt),
        Feature("Device Status", "Battery & network", Icons.Default.BatteryFull),
        Feature("Emergency SOS", "Emergency alerts", Icons.Default.Sos)
    )
    var selected by remember { mutableStateOf<String?>(null) }

    MaterialTheme(colorScheme = darkColorScheme(
        background = Navy, surface = Panel, primary = Blue,
        onBackground = Color.White, onSurface = Color.White
    )) {
        Surface(Modifier.fillMaxSize(), color = Navy) {
            if (selected == null) {
                Column(
                    Modifier.fillMaxSize().padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Security, null, tint = Blue, modifier = Modifier.size(38.dp))
                        Spacer(Modifier.width(10.dp))
                        Column {
                            Text("APP SECURE", fontSize = 22.sp, fontWeight = FontWeight.Bold)
                            Text("Your Family. Your Safety.", color = Muted, fontSize = 12.sp)
                        }
                        Spacer(Modifier.weight(1f))
                        Icon(Icons.Default.NotificationsNone, null, tint = Color.White)
                    }
                    Card(colors = CardDefaults.cardColors(containerColor = Panel),
                        shape = RoundedCornerShape(18.dp)) {
                        Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text("SAFETY DASHBOARD", fontWeight = FontWeight.Bold)
                                Spacer(Modifier.weight(1f))
                                Text("Protected", color = Color(0xFF86EFAC), fontSize = 12.sp)
                            }
                            Text("Welcome Back!", fontSize = 25.sp, fontWeight = FontWeight.Bold)
                            Text("Your connected devices at a glance.", color = Muted, fontSize = 13.sp)
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.PhoneAndroid, null, tint = Blue)
                                Spacer(Modifier.width(10.dp))
                                Column(Modifier.weight(1f)) {
                                    Text("Device 01", fontWeight = FontWeight.SemiBold)
                                    Text("Connected device", color = Muted, fontSize = 12.sp)
                                }
                                Text("Online", color = Color(0xFF86EFAC), fontSize = 12.sp)
                            }
                        }
                    }
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(features) { feature ->
                            Card(
                                modifier = Modifier.fillMaxWidth().height(112.dp)
                                    .clickable { selected = feature.title },
                                colors = CardDefaults.cardColors(containerColor = Panel),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Icon(feature.icon, null, tint = Blue, modifier = Modifier.size(25.dp))
                                    Text(feature.title, fontWeight = FontWeight.SemiBold)
                                    Text(feature.subtitle, color = Muted, fontSize = 11.sp)
                                }
                            }
                        }
                    }
                    Row(
                        Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(14.dp)).padding(14.dp),
                        horizontalArrangement = Arrangement.SpaceAround
                    ) {
                        BottomItem("Home", Icons.Default.Home)
                        BottomItem("Devices", Icons.Default.PhoneAndroid)
                        BottomItem("Safety", Icons.Default.Shield)
                        BottomItem("Settings", Icons.Default.Settings)
                    }
                }
            } else {
                Column(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    TextButton(onClick = { selected = null }) { Text("← Back", color = Blue) }
                    Text(selected!!, fontSize = 26.sp, fontWeight = FontWeight.Bold)
                    Text(
                        "This section is a UI prototype. Its real Android functionality will be added in later stages.",
                        color = Muted
                    )
                    if (selected == "Screen" || selected == "Camera") {
                        Text(
                            "Access must be started transparently with the device owner's permission and Android's required visible indicators.",
                            color = Muted
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun BottomItem(label: String, icon: ImageVector) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Icon(icon, null, tint = Muted)
        Text(label, color = Muted, fontSize = 11.sp)
    }
}
