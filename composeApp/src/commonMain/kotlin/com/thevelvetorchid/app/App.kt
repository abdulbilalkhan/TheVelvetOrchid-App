package com.thevelvetorchid.app

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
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

private val tabs = listOf("Home", "Analyse", "Bookings", "Shop", "Profile")
private val tabGlyphs = listOf("⌂", "✧", "▦", "◇", "○")

@Composable
fun App() {
    var selectedTab by remember { mutableIntStateOf(0) }
    var showDiva by remember { mutableStateOf(false) }

    MaterialTheme(colorScheme = lightColorScheme(
        background = Ivory,
        surface = Color.White,
        primary = Orchid,
        secondary = Rose,
        tertiary = Gold
    )) {
        Scaffold(
            containerColor = Ivory,
            bottomBar = {
                NavigationBar(containerColor = Color.White) {
                    tabs.forEachIndexed { index, label ->
                        NavigationBarItem(
                            selected = selectedTab == index,
                            onClick = { selectedTab = index },
                            icon = { Text(tabGlyphs[index], fontSize = 18.sp) },
                            label = { Text(label, fontSize = 10.sp) }
                        )
                    }
                }
            }
        ) { insets ->
            Box(Modifier.fillMaxSize().padding(insets)) {
                when (selectedTab) {
                    0 -> HomeDashboard(
                        onAnalyse = { selectedTab = 1 },
                        onBookings = { selectedTab = 2 },
                        onShop = { selectedTab = 3 }
                    )
                    1 -> FeatureScreen("Skin & hair analysis", "Start with a guided photo journey. Your images are private and are reviewed only according to your consent and clinic permissions.", "Start an analysis", "Analysis tools are being connected to the secure assessment service.")
                    2 -> FeatureScreen("Your appointments", "Request a consultation and follow its status. The clinic confirms appointment availability.", "Request an appointment", "Appointment booking will be connected to the clinic scheduling service.")
                    3 -> FeatureScreen("The clinic shop", "Explore clinic-approved skincare and haircare products. Phase 1 supports reservation and collection at the clinic with payment at collection.", "Explore products", "The product catalogue and collection checkout are being built.")
                    else -> FeatureScreen("Your profile", "Manage your contact details, privacy choices, consent, care history and account settings.", "Account & privacy", "Secure sign-in and patient profile services are being implemented.")
                }

                Button(
                    onClick = { showDiva = true },
                    modifier = Modifier.align(Alignment.BottomStart).padding(start = 16.dp, bottom = 10.dp),
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(containerColor = Orchid, contentColor = Color.White)
                ) {
                    Text("✧  Ask Diva", fontWeight = FontWeight.SemiBold)
                }
            }
        }

        if (showDiva) {
            AlertDialog(
                onDismissRequest = { showDiva = false },
                title = { Text("Hello, I'm Diva ✧", color = Orchid) },
                text = { Text("I can help you explore clinic services, skincare and haircare information, products and appointment guidance. I don't diagnose conditions or prescribe medicines.") },
                confirmButton = {
                    TextButton(onClick = { showDiva = false }) { Text("Got it", color = Orchid) }
                }
            )
        }
    }
}

@Composable
private fun HomeDashboard(
    onAnalyse: () -> Unit,
    onBookings: () -> Unit,
    onShop: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 20.dp, vertical = 18.dp),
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
                Text("Thoughtful skin, hair and wellness care, with your clinic by your side.", color = Color.White.copy(alpha = .86f), fontSize = 13.sp)
                Button(onClick = onBookings, colors = ButtonDefaults.buttonColors(containerColor = Rose, contentColor = Orchid)) {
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
            QuickAction("Skin analysis", Modifier.weight(1f), onAnalyse)
            QuickAction("Hair analysis", Modifier.weight(1f), onAnalyse)
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            QuickAction("Appointments", Modifier.weight(1f), onBookings)
            QuickAction("Clinic shop", Modifier.weight(1f), onShop)
        }

        Surface(shape = RoundedCornerShape(22.dp), color = Rose.copy(alpha = .48f)) {
            Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                Text("PATIENT STORIES", color = Orchid, fontSize = 10.sp, letterSpacing = 1.4.sp)
                Text("Real experiences, shared with permission.", color = Orchid, fontSize = 17.sp, fontWeight = FontWeight.SemiBold)
                Text("Read feedback from patients who have chosen to share their clinic experience.", color = Muted, fontSize = 12.sp)
                TextButton(onClick = { }) { Text("View patient stories", color = Orchid) }
            }
        }

        Text("Skin & hair treatment plans", color = Orchid, fontSize = 19.sp, fontWeight = FontWeight.SemiBold)
        Surface(shape = RoundedCornerShape(22.dp), color = Color.White, modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("CARE INFORMATION", color = Gold, fontSize = 10.sp, letterSpacing = 1.4.sp, fontWeight = FontWeight.Bold)
                Text("Understand your treatment options", color = Orchid, fontSize = 17.sp, fontWeight = FontWeight.SemiBold)
                Text("Explore skin and hair treatment details, session estimates, expected timelines, aftercare, possible risks and personalised cost estimates shared securely after consultation.", color = Muted, fontSize = 12.sp)
                Text("Only packages reviewed and published by the clinic doctor will appear here. Your suitability and final plan are confirmed after consultation.", color = Muted, fontSize = 11.sp)
                Text("Treatment details are being prepared by the clinic team. Personalised costs are shared securely after consultation.", color = Orchid, fontSize = 12.sp, fontWeight = FontWeight.Medium)
            }
        }

        Text("From the clinic shop", color = Orchid, fontSize = 19.sp, fontWeight = FontWeight.SemiBold)
        Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            ProductTeaser("Skin essentials", "Thoughtfully selected skincare")
            ProductTeaser("Hair care", "Explore hair and scalp care")
            ProductTeaser("New arrivals", "Discover clinic favourites")
        }

        Surface(shape = RoundedCornerShape(18.dp), color = Color.White) {
            Text(
                "Your privacy matters. Your personal information and photos are protected using access controls and private storage. Learn how your information is used in Privacy & Consent.",
                color = Muted, fontSize = 12.sp, modifier = Modifier.padding(16.dp)
            )
        }
        Spacer(Modifier.width(1.dp))
    }
}

@Composable
private fun ProductTeaser(title: String, subtitle: String) {
    Surface(shape = RoundedCornerShape(18.dp), color = Color.White, modifier = Modifier.width(190.dp)) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
            Text("✧", color = Gold, fontSize = 22.sp)
            Text(title, color = Orchid, fontWeight = FontWeight.SemiBold)
            Text(subtitle, color = Muted, fontSize = 11.sp)
        }
    }
}

@Composable
private fun FeatureScreen(title: String, description: String, action: String, status: String) {
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(22.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        Text("THE VELVET ORCHID", color = Orchid, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
        Text(title, color = Orchid, fontSize = 27.sp, fontWeight = FontWeight.SemiBold)
        Text(description, color = Muted, fontSize = 14.sp)
        Button(onClick = { }, colors = ButtonDefaults.buttonColors(containerColor = Orchid)) { Text(action) }
        Surface(color = Rose.copy(alpha = .45f), shape = RoundedCornerShape(18.dp)) {
            Text(status, color = Orchid, fontSize = 13.sp, modifier = Modifier.padding(18.dp))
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
