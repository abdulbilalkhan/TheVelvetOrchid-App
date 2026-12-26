package com.thevelvetorchid.app

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ivory = Color(0xFFFFFAF6)
private val Orchid = Color(0xFF573747)
private val Rose = Color(0xFFECCEDB)
private val PaleRose = Color(0xFFF8EAF0)
private val Gold = Color(0xFFC5A46D)
private val Muted = Color(0xFF81747A)
private val Ink = Color(0xFF282329)
private val navLabels = listOf("Home", "Care", "Bookings", "Shop", "Profile")
private val navIcons = listOf("⌂", "✧", "▦", "♡", "○")

private data class ClinicProduct(val name: String, val detail: String, val price: Int, val category: String)
private val clinicProducts = listOf(
    ClinicProduct("Gentle Skin Cleanser", "Daily skincare · 150 ml", 650, "Skin"),
    ClinicProduct("Hydrating Face Cream", "Moisture support · 50 g", 890, "Skin"),
    ClinicProduct("Scalp Care Shampoo", "Hair & scalp care · 200 ml", 720, "Hair"),
    ClinicProduct("Nourishing Hair Serum", "Lightweight care · 50 ml", 780, "Hair")
)

@Composable
fun App(authStatus: String = "Not signed in", onSignIn: () -> Unit = {}, onSignOut: () -> Unit = {}) {
    var tab by remember { mutableIntStateOf(0) }
    var diva by remember { mutableStateOf(false) }
    var booking by remember { mutableStateOf(false) }
    var cartOpen by remember { mutableStateOf(false) }
    var privacy by remember { mutableStateOf(false) }
    var notifications by remember { mutableStateOf(false) }
    var language by remember { mutableStateOf("English") }
    val bag = remember { mutableStateListOf<ClinicProduct>() }
    var requests by remember { mutableIntStateOf(0) }

    MaterialTheme(colorScheme = lightColorScheme(primary = Orchid, secondary = Rose, background = Ivory, surface = Color.White, tertiary = Gold)) {
        Scaffold(
            containerColor = Ivory,
            bottomBar = {
                NavigationBar(containerColor = Color.White) {
                    navLabels.forEachIndexed { index, label ->
                        NavigationBarItem(
                            selected = tab == index,
                            onClick = { tab = index },
                            icon = { Text(navIcons[index], fontSize = 19.sp, color = Orchid) },
                            label = { Text(label, fontSize = 10.sp) }
                        )
                    }
                }
            }
        ) { padding ->
            Box(Modifier.fillMaxSize().padding(padding)) {
                when (tab) {
                    0 -> HomePage(language, requests, bag.size, { tab = 1 }, { booking = true }, { tab = 3 }, { diva = true }, { notifications = true })
                    1 -> CarePage({ diva = true })
                    2 -> BookingsPage(requests, { booking = true })
                    3 -> ShopPage(bag, { bag.add(it) }, { cartOpen = true })
                    else -> ProfilePage(language, { language = it }, { privacy = true }, { tab = 2 }, authStatus, onSignIn, onSignOut)
                }
                if (tab != 0) {
                    Surface(color = Orchid, shape = CircleShape, modifier = Modifier.align(Alignment.BottomEnd).padding(12.dp)) {
                        TextButton(onClick = { diva = true }) { Text("✧ Ask Diva", color = Color.White) }
                    }
                }
            }
        }
    }
    if (diva) DivaChat { diva = false }
    if (booking) BookingForm({ booking = false }) { requests += 1; booking = false }
    if (cartOpen) CartSheet(bag, { bag.remove(it) }) { cartOpen = false }
    if (privacy) InfoDialog("Privacy & consent", "Photos require your explicit consent. This preview does not upload or store patient photos. A secure authenticated upload and clinic review are required before a real assessment.") { privacy = false }
    if (notifications) InfoDialog("Notifications", "You're all caught up. Appointment reminders, collection updates and clinic announcements will appear here when notification services are connected.") { notifications = false }
}

@Composable
private fun HomePage(language: String, requests: Int, cart: Int, care: () -> Unit, book: () -> Unit, shop: () -> Unit, diva: () -> Unit, notifications: () -> Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(18.dp), verticalArrangement = Arrangement.spacedBy(15.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                VelvetOrchidBrandLogo()
                Text("A little care, just for you.", color = Muted, fontSize = 12.sp, modifier = Modifier.padding(start = 4.dp, top = 4.dp))
            }
            TextButton(onClick = notifications) { Text("♧", color = Orchid, fontSize = 24.sp) }
        }
        Surface(shape = RoundedCornerShape(27.dp), color = Color.Transparent, modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.background(Brush.linearGradient(listOf(Color(0xFFF1DCE5), Color(0xFFF8EDE5), Color(0xFFE7DCEB)))).padding(21.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
                Text("PERSONALISED SKIN & HAIR CARE", color = Orchid, fontSize = 10.sp, letterSpacing = 1.5.sp, fontWeight = FontWeight.Bold)
                Text("Your journey to feeling beautifully you.", color = Ink, fontSize = 27.sp, lineHeight = 32.sp, fontWeight = FontWeight.Medium)
                Text("Thoughtful care, expert guidance and a little more confidence every day.", color = Muted, fontSize = 13.sp)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(onClick = book, colors = ButtonDefaults.buttonColors(containerColor = Orchid), shape = RoundedCornerShape(14.dp)) { Text("Book consultation") }
                    OutlinedButton(onClick = care, shape = RoundedCornerShape(14.dp)) { Text("Explore care", color = Orchid) }
                }
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Metric("My bookings", requests.toString(), "Requests on this device", Modifier.weight(1f), book)
            Metric("My bag", cart.toString(), "Clinic collection", Modifier.weight(1f), shop)
        }
        Heading("Your care, your way", "EXPLORE")
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            CareTile("Skin analysis", "Guided photo capture", Modifier.weight(1f), care)
            CareTile("Hair analysis", "Scalp & hair journey", Modifier.weight(1f), care)
        }
        Heading("A note from the clinic", "DAILY REMINDER")
        WhiteCard {
            Text("“Beauty is a form of self-care.”", color = Orchid, fontSize = 20.sp, fontWeight = FontWeight.Medium)
            Text("Make a little time for yourself today. Consistency and gentle care matter.", color = Muted, fontSize = 12.sp)
        }
        Heading("Meet your care companion", "DIVA")
        Surface(color = PaleRose, shape = RoundedCornerShape(21.dp), modifier = Modifier.fillMaxWidth()) {
            Row(Modifier.padding(15.dp), verticalAlignment = Alignment.CenterVertically) {
                Surface(color = Rose, shape = CircleShape, modifier = Modifier.size(48.dp)) { Box(contentAlignment = Alignment.Center) { Text("✧", color = Orchid, fontSize = 25.sp) } }
                Column(Modifier.weight(1f).padding(horizontal = 10.dp)) {
                    Text("Hello, I'm Diva", color = Orchid, fontWeight = FontWeight.SemiBold)
                    Text("Your guide for clinic services, aftercare and appointments.", color = Muted, fontSize = 11.sp)
                }
                Button(onClick = diva) { Text("Chat") }
            }
        }
        Heading("Clinic favourites", "SHOP")
        clinicProducts.take(2).forEach { ProductLine(it, shop) }
        Heading("Your treatment journey", "CARE PLANS")
        WhiteCard {
            Text("Skin & hair care information", color = Orchid, fontSize = 17.sp, fontWeight = FontWeight.SemiBold)
            Text("Explore treatment steps, suitability, session estimates, risks and aftercare. Personalised recommendations and costs are shared privately after consultation.", color = Muted, fontSize = 12.sp)
            TextButton(onClick = care) { Text("Explore care options →", color = Orchid) }
        }
        Text("Language: " + language + " · The Velvet Orchid Clinic, Mira Road", color = Muted, fontSize = 10.sp)
    }
}

@Composable
private fun CarePage(askDiva: () -> Unit) {
    var type by remember { mutableStateOf("Skin") }
    var consent by remember { mutableStateOf(false) }
    var capturedBytes by remember { mutableStateOf<ByteArray?>(null) }
    var unavailable by remember { mutableStateOf(false) }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(18.dp), verticalArrangement = Arrangement.spacedBy(13.dp)) {
        VelvetOrchidBrandLogo()
        Text("Your care journey", color = Orchid, fontSize = 27.sp, fontWeight = FontWeight.SemiBold)
        Text("A guided starting point for skin and hair concerns.", color = Muted, fontSize = 13.sp)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Pill("Skin", type == "Skin") { type = "Skin"; capturedBytes = null }
            Pill("Hair & scalp", type == "Hair") { type = "Hair"; capturedBytes = null }
        }
        WhiteCard {
            Text(if (type == "Skin") "Skin photo journey" else "Hair & scalp photo journey", color = Orchid, fontSize = 19.sp, fontWeight = FontWeight.SemiBold)
            Text(if (type == "Skin") "Use soft natural light, a clean face and no beauty filters. Keep your face centred." else "Part your hair to show the scalp area. Use bright, even light and avoid filters.", color = Muted, fontSize = 12.sp)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = consent, onCheckedChange = { consent = it; capturedBytes = null })
                Text("I consent to capture this photo for my clinic assessment.", color = Orchid, fontSize = 11.sp)
            }
            CameraCaptureControl(enabled = consent, onCaptured = { capturedBytes = it }, onUnavailable = { unavailable = true })
            if (capturedBytes != null) Text("Photo captured in temporary app memory (" + capturedBytes!!.size + " bytes). It has not been uploaded or analysed.", color = Orchid, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
            Text("Preview mode: photos are not uploaded. Secure upload, analysis service and doctor review are not connected yet.", color = Muted, fontSize = 11.sp)
        }
        Heading("What happens next", "YOUR JOURNEY")
        Step("01", "Capture", "Take a clear photo with your consent.")
        Step("02", "Review", "A clinic professional reviews your information and may ask follow-up questions.")
        Step("03", "Care plan", "Your doctor discusses suitable options. This app does not diagnose or prescribe.")
        WhiteCard { Text("Need help preparing?", color = Orchid, fontWeight = FontWeight.SemiBold); Text("Diva can share general photo tips and explain the clinic process.", color = Muted, fontSize = 12.sp); TextButton(onClick = askDiva) { Text("Ask Diva →", color = Orchid) } }
    }
    if (unavailable) InfoDialog("Camera unavailable", "The device could not open the camera. Check camera availability and permissions, then try again.") { unavailable = false }
}

@Composable
private fun BookingsPage(count: Int, book: () -> Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(18.dp), verticalArrangement = Arrangement.spacedBy(13.dp)) {
        VelvetOrchidBrandLogo()
        Text("My bookings", color = Orchid, fontSize = 28.sp, fontWeight = FontWeight.SemiBold)
        Text("Request a consultation and keep track of clinic visits.", color = Muted, fontSize = 13.sp)
        Button(onClick = book, modifier = Modifier.fillMaxWidth()) { Text("＋ Request an appointment") }
        WhiteCard {
            Text("UPCOMING / REQUESTS", color = Gold, fontSize = 10.sp, letterSpacing = 1.4.sp, fontWeight = FontWeight.Bold)
            Text(if (count == 0) "No appointment requests yet" else count.toString() + " appointment request(s) saved on this device", color = Orchid, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
            Text(if (count == 0) "Your appointment requests will appear here after you create one." else "Status: REQUESTED · Awaiting clinic confirmation", color = Muted, fontSize = 12.sp)
        }
        Step("01", "Choose a service", "Skin consultation, hair consultation or follow-up.")
        Step("02", "Request a preferred time", "Your request is not confirmed until the clinic responds.")
        Step("03", "Visit the clinic", "The Velvet Orchid Clinic, Mira Road, Thane.")
        Text("Requests are saved locally in this preview only. Live clinic scheduling is not connected.", color = Muted, fontSize = 11.sp)
    }
}

@Composable
private fun ShopPage(bag: List<ClinicProduct>, add: (ClinicProduct) -> Unit, openCart: () -> Unit) {
    var filter by remember { mutableStateOf("All") }
    Column(Modifier.fillMaxSize().padding(18.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) { VelvetOrchidBrandLogo() }
            Button(onClick = openCart) { Text("Bag (" + bag.size + ")") }
        }
        Text("The clinic edit", color = Orchid, fontSize = 28.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(top = 12.dp))
        Text("A curated demo catalogue for skin and hair care.", color = Muted, fontSize = 12.sp)
        Row(Modifier.horizontalScroll(rememberScrollState()).padding(vertical = 12.dp), horizontalArrangement = Arrangement.spacedBy(7.dp)) {
            listOf("All", "Skin", "Hair").forEach { Pill(it, filter == it) { filter = it } }
        }
        Column(Modifier.weight(1f).verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(9.dp)) {
            clinicProducts.filter { filter == "All" || it.category == filter }.forEach { ProductLine(it) { add(it) } }
        }
        Surface(color = PaleRose, shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()) {
            Text("Phase 1: reserve at the clinic, collect in person and pay at the clinic. No online payment or delivery. Demo products and prices are not live clinic offers.", color = Orchid, fontSize = 11.sp, modifier = Modifier.padding(12.dp))
        }
    }
}

@Composable
private fun ProfilePage(language: String, setLanguage: (String) -> Unit, privacy: () -> Unit, bookings: () -> Unit, authStatus: String, onSignIn: () -> Unit, onSignOut: () -> Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        VelvetOrchidBrandLogo()
        Text("Your space", color = Orchid, fontSize = 28.sp, fontWeight = FontWeight.SemiBold)
        WhiteCard {
            Text("Your clinic profile", color = Orchid, fontSize = 19.sp, fontWeight = FontWeight.SemiBold)
            Text(authStatus, color = Muted, fontSize = 12.sp)
            if (authStatus == "Signed in") {
                Button(onClick = onSignOut, modifier = Modifier.fillMaxWidth()) { Text("Sign out") }
            } else {
                Button(onClick = onSignIn, modifier = Modifier.fillMaxWidth()) { Text("Sign in securely") }
                Text("Sign in with your clinic account to access your private records.", color = Muted, fontSize = 11.sp)
            }
        }
        ProfileAction("My appointments", "Review your requests and visit history", bookings)
        ProfileAction("Assessment history", "Your skin and hair photo journey", privacy)
        ProfileAction("Care plans & estimates", "Doctor-shared care information and private estimates", privacy)
        ProfileAction("Privacy & consent", "Photo and information permissions", privacy)
        Text("App language", color = Orchid, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            listOf("English", "हिन्दी", "اردو").forEach { Pill(it, language == it) { setLanguage(it) } }
        }
        Text("Language selection is interactive; complete translations are still pending.", color = Muted, fontSize = 11.sp)
        Text("Mira Road, Thane · +91 9987343964", color = Muted, fontSize = 11.sp)
        Text("drdivyaguptaa@gmail.com", color = Muted, fontSize = 11.sp)
    }
}

@Composable
private fun DivaChat(close: () -> Unit) {
    val chat = remember { mutableStateListOf("Hello, I'm Diva ✧", "I can guide you around clinic services, skin and hair care basics, appointments and aftercare. What would you like help with?") }
    var text by remember { mutableStateOf("") }
    AlertDialog(
        onDismissRequest = close,
        title = { Column { Text("Diva", color = Orchid, fontSize = 25.sp, fontWeight = FontWeight.SemiBold); Text("Your Velvet Orchid care companion", color = Muted, fontSize = 11.sp) } },
        text = {
            Column(Modifier.fillMaxWidth().height(370.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Column(Modifier.weight(1f).verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(7.dp)) {
                    chat.forEachIndexed { index, line ->
                        Surface(color = if (index % 2 == 0) PaleRose else Color(0xFFF7F4F1), shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()) {
                            Text(line, color = Orchid, fontSize = 12.sp, modifier = Modifier.padding(11.dp))
                        }
                    }
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    OutlinedTextField(value = text, onValueChange = { text = it }, modifier = Modifier.weight(1f), placeholder = { Text("Ask Diva…") }, singleLine = true)
                    TextButton(onClick = {
                        val q = text.trim()
                        if (q.isNotEmpty()) { chat.add(q); chat.add(divaAnswer(q)); text = "" }
                    }) { Text("Send", color = Orchid) }
                }
            }
        },
        confirmButton = { TextButton(onClick = close) { Text("Close", color = Orchid) } }
    )
}

private fun divaAnswer(question: String): String {
    val q = question.lowercase()
    return when {
        q.contains("book") || q.contains("appointment") -> "Request a skin or hair consultation in Bookings. Your time is only confirmed after the clinic responds."
        q.contains("hair") || q.contains("scalp") -> "For a scalp photo, use bright even light, part the hair gently and avoid filters. A doctor must review your concern before treatment advice."
        q.contains("skin") || q.contains("photo") || q.contains("analysis") -> "For a skin photo, use natural light, a clean face and no beauty filters. I cannot diagnose from a photo."
        q.contains("price") || q.contains("cost") || q.contains("package") -> "The clinic can discuss suitable options and a private estimate after consultation. The doctor confirms suitability and costs."
        q.contains("shop") || q.contains("product") -> "Browse the Shop tab. Phase 1 is clinic collection and payment at the clinic; this preview uses sample products."
        q.contains("aftercare") -> "Follow the instructions from your treating doctor. Contact the clinic promptly if you experience an unexpected reaction or worsening symptoms."
        else -> "I can help with clinic services, photo preparation, appointments, shop reservations and general aftercare. For personal medical advice, please speak with Dr. Divya. This is a guided demo assistant; live AI is not connected yet."
    }
}

@Composable
private fun BookingForm(close: () -> Unit, save: () -> Unit) {
    var service by remember { mutableStateOf("Skin consultation") }
    var day by remember { mutableStateOf("Next available") }
    var time by remember { mutableStateOf("11:00 AM") }
    var note by remember { mutableStateOf("") }
    AlertDialog(
        onDismissRequest = close,
        title = { Text("Request a consultation", color = Orchid) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(7.dp)) {
                Text("Choose a service", color = Muted, fontSize = 12.sp)
                listOf("Skin consultation", "Hair consultation", "Follow-up visit").forEach { Pill(it, service == it) { service = it } }
                Text("Preferred day", color = Muted, fontSize = 12.sp)
                Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) { listOf("Next available", "This week").forEach { Pill(it, day == it) { day = it } } }
                Text("Preferred time", color = Muted, fontSize = 12.sp)
                Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) { listOf("11:00 AM", "3:00 PM", "5:00 PM").forEach { Pill(it, time == it) { time = it } } }
                OutlinedTextField(value = note, onValueChange = { note = it }, label = { Text("Optional note") }, minLines = 2)
                Text("Local demo request only. The clinic has not received it.", color = Muted, fontSize = 10.sp)
            }
        },
        confirmButton = { Button(onClick = save) { Text("Save demo request") } },
        dismissButton = { TextButton(onClick = close) { Text("Cancel") } }
    )
}

@Composable
private fun CartSheet(bag: List<ClinicProduct>, remove: (ClinicProduct) -> Unit, close: () -> Unit) {
    AlertDialog(
        onDismissRequest = close,
        title = { Text("Your collection bag", color = Orchid) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                if (bag.isEmpty()) Text("Your bag is empty.", color = Muted)
                bag.toList().forEach { p ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) { Text(p.name, color = Orchid, fontWeight = FontWeight.SemiBold); Text("₹" + p.price, color = Muted, fontSize = 11.sp) }
                        TextButton(onClick = { remove(p) }) { Text("Remove", color = Orchid) }
                    }
                }
                if (bag.isNotEmpty()) {
                    Divider()
                    Text("Total: ₹" + bag.sumOf { it.price }, color = Orchid, fontWeight = FontWeight.Bold)
                    Text("Basket is local demo data. Reservation API is not connected.", color = Muted, fontSize = 10.sp)
                }
            }
        },
        confirmButton = { TextButton(onClick = close) { Text("Done", color = Orchid) } }
    )
}

@Composable
private fun ProductLine(product: ClinicProduct, action: () -> Unit) {
    Surface(color = Color.White, shape = RoundedCornerShape(17.dp), modifier = Modifier.fillMaxWidth()) {
        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Surface(color = if (product.category == "Skin") PaleRose else Color(0xFFF5EBD8), shape = RoundedCornerShape(12.dp), modifier = Modifier.size(52.dp)) {
                Box(contentAlignment = Alignment.Center) { Text(if (product.category == "Skin") "✧" else "♡", color = Orchid, fontSize = 23.sp) }
            }
            Column(Modifier.weight(1f).padding(horizontal = 10.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(product.name, color = Orchid, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                Text(product.detail, color = Muted, fontSize = 10.sp)
                Text("₹" + product.price + " · demo item", color = Ink, fontWeight = FontWeight.Bold, fontSize = 11.sp)
            }
            TextButton(onClick = action) { Text("Add", color = Orchid) }
        }
    }
}

@Composable
private fun Heading(title: String, eyebrow: String) {
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Text(eyebrow, color = Gold, fontSize = 9.sp, letterSpacing = 1.4.sp, fontWeight = FontWeight.Bold)
        Text(title, color = Orchid, fontSize = 19.sp, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
private fun WhiteCard(content: @Composable ColumnScope.() -> Unit) {
    Surface(color = Color.White, shape = RoundedCornerShape(20.dp), modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(7.dp), content = content)
    }
}

@Composable
private fun Metric(title: String, value: String, detail: String, modifier: Modifier, action: () -> Unit) {
    Surface(color = Color.White, shape = RoundedCornerShape(20.dp), modifier = modifier) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(value, color = Orchid, fontSize = 24.sp, fontWeight = FontWeight.SemiBold)
            Text(title, color = Orchid, fontWeight = FontWeight.SemiBold, fontSize = 12.sp)
            Text(detail, color = Muted, fontSize = 10.sp)
            TextButton(onClick = action) { Text("Open →", color = Orchid) }
        }
    }
}

@Composable
private fun CareTile(title: String, detail: String, modifier: Modifier, action: () -> Unit) {
    Surface(color = PaleRose, shape = RoundedCornerShape(18.dp), modifier = modifier) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
            Text("✧", color = Orchid, fontSize = 24.sp)
            Text(title, color = Orchid, fontWeight = FontWeight.SemiBold, fontSize = 12.sp)
            Text(detail, color = Muted, fontSize = 10.sp)
            TextButton(onClick = action) { Text("Start →", color = Orchid) }
        }
    }
}

@Composable
private fun Step(number: String, title: String, detail: String) {
    Surface(color = Color.White, shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Surface(color = Rose, shape = CircleShape, modifier = Modifier.size(38.dp)) { Box(contentAlignment = Alignment.Center) { Text(number, color = Orchid, fontWeight = FontWeight.Bold) } }
            Column(Modifier.padding(start = 11.dp)) { Text(title, color = Orchid, fontWeight = FontWeight.SemiBold); Text(detail, color = Muted, fontSize = 11.sp) }
        }
    }
}

@Composable
private fun ProfileAction(title: String, detail: String, action: () -> Unit) {
    Surface(color = Color.White, shape = RoundedCornerShape(15.dp), modifier = Modifier.fillMaxWidth()) {
        TextButton(onClick = action, modifier = Modifier.padding(7.dp)) {
            Column(Modifier.fillMaxWidth().padding(7.dp)) { Text(title, color = Orchid, fontWeight = FontWeight.SemiBold); Text(detail, color = Muted, fontSize = 10.sp) }
        }
    }
}

@Composable
private fun Pill(label: String, selected: Boolean, action: () -> Unit) {
    Surface(color = if (selected) Orchid else Color.White, shape = RoundedCornerShape(13.dp)) {
        TextButton(onClick = action) { Text(label, color = if (selected) Color.White else Orchid, fontSize = 10.sp) }
    }
}

@Composable
private fun InfoDialog(title: String, body: String, close: () -> Unit) {
    AlertDialog(onDismissRequest = close, title = { Text(title, color = Orchid) }, text = { Text(body, color = Muted, fontSize = 12.sp) }, confirmButton = { TextButton(onClick = close) { Text("Close", color = Orchid) } })
}

@Composable
private fun CameraCaptureControl(enabled: Boolean, onCaptured: (ByteArray) -> Unit, onUnavailable: () -> Unit) {
    PlatformCameraCapture(enabled, onCaptured, onUnavailable)
}
