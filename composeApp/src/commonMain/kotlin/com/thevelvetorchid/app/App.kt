package com.thevelvetorchid.app

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ivory = Color(0xFFF6F0E9)
private val Orchid = Color(0xFF49323B)
private val Rose = Color(0xFFDCC2CC)
private val Gold = Color(0xFFC5A46D)
private val Muted = Color(0xFF786B68)

@Composable
fun App() {
    MaterialTheme(colorScheme = lightColorScheme(
        background = Ivory,
        surface = Color.White,
        primary = Orchid,
        secondary = Rose,
        tertiary = Gold
    )) {
        var selectedTab by remember { mutableIntStateOf(0) }
        Scaffold(
            containerColor = Ivory,
            bottomBar = {
                NavigationBar(containerColor = Color.White) {
                    listOf("Home", "Analyse", "Bookings", "Shop", "Profile").forEachIndexed { index, label ->
                        NavigationBarItem(
                            selected = selectedTab == index,
                            onClick = { selectedTab = index },
                            icon = { Text(listOf("⌂", "✧", "▦", "◇", "○")[index], fontSize = 18.sp) },
                            label = { Text(label, fontSize = 10.sp) }
                        )
                    }
                }
            }
        ) { insets ->
            Box(Modifier.fillMaxSize().padding(insets)) {
                Column(
                    modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 18.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text("THE VELVET ORCHID", color = Orchid, fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                            Text("A little care, just for you.", color = Muted, fontSize = 13.sp)
                        }
                        Text("♡", color = Orchid, fontSize = 26.sp)
                    }
                    Surface(shape = RoundedCornerShape(28.dp), color = Orchid, modifier = Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(22.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text("YOUR WELLNESS, BEAUTIFULLY PERSONAL", color = Rose, fontSize = 10.sp, letterSpacing = 1.5.sp)
                            Text("Feel confident in your own skin.", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.SemiBold, lineHeight = 31.sp)
                            Text("Explore thoughtful skin, hair and wellness care.", color = Color.White.copy(alpha = .82f), fontSize = 13.sp)
                            Button(onClick = { selectedTab = 2 }, colors = ButtonDefaults.buttonColors(containerColor = Rose, contentColor = Orchid)) {
                                Text("Book a consultation")
                            }
                        }
                    }
                    Surface(shape = RoundedCornerShape(22.dp), color = Color.White) {
                        Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
                            Text("TODAY'S LITTLE REMINDER", color = Muted, fontSize = 10.sp, letterSpacing = 1.4.sp)
                            Text("Make time for the care you deserve.", color = Orchid, fontSize = 18.sp, fontWeight = FontWeight.Medium)
                            Text("A daily moment of self-care from The Velvet Orchid Clinic.", color = Muted, fontSize = 12.sp)
                        }
                    }
                    Text("Explore your care", color = Orchid, fontSize = 19.sp, fontWeight = FontWeight.SemiBold)
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        QuickAction("Skin analysis", Modifier.weight(1f)) { selectedTab = 1 }
                        QuickAction("Hair analysis", Modifier.weight(1f)) { selectedTab = 1 }
                    }
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        QuickAction("Appointments", Modifier.weight(1f)) { selectedTab = 2 }
                        QuickAction("Clinic shop", Modifier.weight(1f)) { selectedTab = 3 }
                    }
                    Surface(shape = RoundedCornerShape(22.dp), color = Rose.copy(alpha = .45f)) {
                        Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                            Text("PATIENT STORIES", color = Orchid, fontSize = 10.sp, letterSpacing = 1.4.sp)
                            Text("Real experiences, shared with permission.", color = Orchid, fontSize = 17.sp, fontWeight = FontWeight.SemiBold)
                            Text("Discover feedback from patients who have chosen to share their clinic experience.", color = Muted, fontSize = 12.sp)
                        }
                    }
                    Surface(shape = RoundedCornerShape(18.dp), color = Color.White) {
                        Text("Your privacy matters. Your personal information and photos are protected by access controls and private storage.", color = Muted, fontSize = 12.sp, modifier = Modifier.padding(16.dp))
                    }
                }
                Button(
                    onClick = { /* Diva chat route will be connected in the navigation layer. */ },
                    modifier = Modifier.align(Alignment.BottomStart).padding(start = 16.dp, bottom = 12.dp),
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(containerColor = Orchid, contentColor = Color.White)
                ) {
                    Text("✧  Diva", fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}

@Composable
private fun QuickAction(label: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = Orchid)
    ) {
        Text(label, fontSize = 12.sp, modifier = Modifier.padding(vertical = 8.dp))
    }
}
