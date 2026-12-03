package id.nusawander.app.feature.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Directions
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.NearMe
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import id.nusawander.app.core.designsystem.NusaColors
import id.nusawander.app.core.designsystem.NusaPrimaryButton
import id.nusawander.app.core.designsystem.NusaSecondaryButton
import id.nusawander.app.core.designsystem.NusaTopBar
import id.nusawander.app.core.util.formatRupiah
import id.nusawander.app.data.local.NusaImages
import id.nusawander.app.domain.model.Destination
import kotlinx.coroutines.delay

@Composable
fun DestinationDetailScreen(
    destinationId: String,
    onBack: () -> Unit,
    onPlanTrip: () -> Unit,
    viewModel: DestinationDetailViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val destination = uiState.destination

    LaunchedEffect(uiState.showToast) {
        if (uiState.showToast) {
            delay(2400)
            viewModel.dismissToast()
        }
    }

    Scaffold(
        containerColor = NusaColors.Surface,
        topBar = {
            NusaTopBar(
                pageTitle = "Detail Destinasi",
                showBack = true,
                onBack = onBack
            )
        },
        bottomBar = {
            if (destination != null) {
                DetailActionTray(
                    destination = destination,
                    isSaved = uiState.isSaved,
                    onBack = onBack,
                    onToggleSaved = viewModel::toggleSaved,
                    onPlanTrip = onPlanTrip
                )
            }
        }
    ) { padding ->
        if (destination == null) {
            Box(Modifier.padding(padding).fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Memuat destinasi...", color = NusaColors.OnSurfaceVariant)
            }
            return@Scaffold
        }

        Box(modifier = Modifier.padding(padding).fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(bottom = 24.dp)
            ) {
                Breadcrumb()
                Gallery(
                    destination = destination,
                    selectedIndex = uiState.selectedPhotoIndex,
                    onSelect = viewModel::selectPhoto
                )
                TitleAndMeta(destination)
                TicketCard(destination)
                Spacer(Modifier.height(12.dp))
                QuickInfo(destination)
                Spacer(Modifier.height(12.dp))
                FacilitiesCard()
                Spacer(Modifier.height(20.dp))
                EditorialDescription()
                Spacer(Modifier.height(12.dp))
                MapCard(destination)
            }

            if (uiState.showToast) {
                Text(
                    uiState.toastMessage,
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White,
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 92.dp)
                        .clip(RoundedCornerShape(999.dp))
                        .background(NusaColors.Ocean.copy(alpha = 0.9f))
                        .padding(horizontal = 16.dp, vertical = 10.dp)
                )
            }
        }
    }
}

@Composable
private fun Breadcrumb() {
    Row(
        Modifier.fillMaxWidth().horizontalScrollFallback().padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(Icons.Default.Explore, contentDescription = null, modifier = Modifier.size(14.dp), tint = NusaColors.Teal)
        Text(" Beranda", style = MaterialTheme.typography.labelSmall, color = NusaColors.OnSurfaceVariant)
        Text(" › ", style = MaterialTheme.typography.labelSmall, color = NusaColors.Outline)
        Text("Destinasi", style = MaterialTheme.typography.labelSmall, color = NusaColors.OnSurfaceVariant)
        Text(" › ", style = MaterialTheme.typography.labelSmall, color = NusaColors.Outline)
        Text("Candi Borobudur", style = MaterialTheme.typography.labelSmall, color = NusaColors.Ocean, fontWeight = FontWeight.SemiBold)
    }
}

private fun Modifier.horizontalScrollFallback(): Modifier = this

@Composable
private fun Gallery(destination: Destination, selectedIndex: Int, onSelect: (Int) -> Unit) {
    val gallery = listOf(
        destination.imageUrl, NusaImages.TAMAN_SARI, NusaImages.HEHA, NusaImages.BATURRADEN
    )
    Column(Modifier.padding(horizontal = 16.dp)) {
        Box(
            Modifier
                .fillMaxWidth()
                .height(260.dp)
                .clip(RoundedCornerShape(20.dp))
        ) {
            AsyncImage(
                model = gallery[selectedIndex],
                contentDescription = destination.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                Modifier.fillMaxSize().background(
                    Brush.verticalGradient(listOf(Color.Transparent, NusaColors.Ocean.copy(alpha = 0.6f)))
                )
            )
            Row(
                Modifier.align(Alignment.TopStart).padding(12.dp).clip(RoundedCornerShape(999.dp))
                    .background(Color.White.copy(alpha = 0.9f)).padding(horizontal = 10.dp, vertical = 5.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Verified, contentDescription = null, tint = NusaColors.Teal, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(6.dp))
                Text(
                    "SITUS WARISAN DUNIA UNESCO",
                    style = MaterialTheme.typography.labelSmall,
                    color = NusaColors.Ocean
                )
            }
            Row(
                Modifier.align(Alignment.BottomEnd).padding(12.dp).clip(RoundedCornerShape(8.dp))
                    .background(NusaColors.OceanDeep.copy(alpha = 0.85f)).padding(horizontal = 8.dp, vertical = 5.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.PhotoCamera, contentDescription = null, tint = Color.White, modifier = Modifier.size(14.dp))
                Spacer(Modifier.width(4.dp))
                Text("${selectedIndex + 1}/4 Foto", style = MaterialTheme.typography.labelSmall, color = Color.White)
            }
        }
        Spacer(Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            gallery.forEachIndexed { index, url ->
                AsyncImage(
                    model = url,
                    contentDescription = "Foto ${index + 1}",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .weight(1f)
                        .height(64.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .border(
                            if (index == selectedIndex) 2.dp else 0.dp,
                            if (index == selectedIndex) NusaColors.Teal else Color.Transparent,
                            RoundedCornerShape(10.dp)
                        )
                        .clickable { onSelect(index) }
                )
            }
        }
    }
}

@Composable
private fun TitleAndMeta(destination: Destination) {
    Column(Modifier.padding(horizontal = 16.dp, vertical = 16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Chip("Sejarah & Budaya", NusaColors.SageDark, NusaColors.Mint)
            Chip("Ekowisata", NusaColors.OnMint, NusaColors.Sage)
        }
        Text(destination.name, style = MaterialTheme.typography.displayMedium, color = NusaColors.Ocean)
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.LocationOn, contentDescription = null, modifier = Modifier.size(16.dp), tint = NusaColors.Outline)
            Text(destination.location, style = MaterialTheme.typography.bodySmall, color = NusaColors.OnSurfaceVariant)
        }
        Row(
            Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).background(NusaColors.SurfaceLow).padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFE5A000), modifier = Modifier.size(20.dp))
            Spacer(Modifier.width(6.dp))
            Text(destination.rating.toString(), style = MaterialTheme.typography.titleMedium, color = NusaColors.Ocean)
            Spacer(Modifier.width(12.dp))
            Box(Modifier.width(1.dp).height(20.dp).background(NusaColors.OutlineVariant))
            Spacer(Modifier.width(12.dp))
            Text("3.420 ulasan wisatawan", style = MaterialTheme.typography.bodySmall, color = NusaColors.OnSurfaceVariant)
            Spacer(Modifier.weight(1f))
            Icon(Icons.Default.Explore, contentDescription = null, tint = NusaColors.Outline, modifier = Modifier.size(18.dp))
        }
    }
}

@Composable
private fun Chip(text: String, background: Color, content: Color) {
    Text(
        text,
        style = MaterialTheme.typography.labelSmall,
        color = content,
        modifier = Modifier.clip(RoundedCornerShape(999.dp)).background(background).padding(horizontal = 10.dp, vertical = 5.dp)
    )
}

@Composable
private fun TicketCard(destination: Destination) {
    Column(
        Modifier.padding(horizontal = 16.dp).fillMaxWidth().clip(RoundedCornerShape(16.dp))
            .background(NusaColors.Card).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(36.dp).clip(RoundedCornerShape(999.dp)).background(NusaColors.Mint.copy(alpha = 0.5f)),
                contentAlignment = Alignment.Center) {
                Icon(Icons.Default.Explore, contentDescription = null, tint = NusaColors.Teal)
            }
            Spacer(Modifier.width(10.dp))
            Text("Estimasi Tiket Masuk", style = MaterialTheme.typography.titleMedium, color = NusaColors.Ocean)
            Spacer(Modifier.weight(1f))
            Chip("Resmi", NusaColors.Mint, NusaColors.OnMint)
        }
        TicketRow("${formatRupiah(destination.ticketPrice)} / orang", "Wisatawan Domestik Dewasa")
        TicketRow("Rp25.000 / anak", "Usia 3 - 10 Tahun")
        InfoCard(
            "Harga merupakan estimasi resmi pelataran candi dan dapat berubah sewaktu-waktu tergantung kebijakan pengelola atau paket naik struktur candi."
        )
    }
}

@Composable
private fun TicketRow(price: String, label: String) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(price, style = MaterialTheme.typography.titleMedium, color = NusaColors.Teal)
        Text(label, style = MaterialTheme.typography.bodySmall, color = NusaColors.OnSurfaceVariant)
    }
}

@Composable
private fun InfoCard(text: String) {
    Row(Modifier.clip(RoundedCornerShape(10.dp)).background(NusaColors.SurfaceLow).padding(10.dp)) {
        Icon(Icons.Default.Info, contentDescription = null, modifier = Modifier.size(16.dp), tint = NusaColors.Outline)
        Spacer(Modifier.width(8.dp))
        Text(text, style = MaterialTheme.typography.bodySmall, color = NusaColors.OnSurfaceVariant)
    }
}

@Composable
private fun QuickInfo(destination: Destination) {
    Row(Modifier.padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        QuickInfoTile(
            icon = Icons.Default.Schedule,
            label = "JAM BUKA",
            value1 = "Setiap Hari",
            value2 = "${destination.openingHours} WIB",
            modifier = Modifier.weight(1f)
        )
        QuickInfoTile(
            icon = Icons.Default.WbSunny,
            label = "WAKTU IDEAL",
            value1 = "Pagi Hari",
            value2 = "06.30 - 09.00 WIB",
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun QuickInfoTile(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    value1: String,
    value2: String,
    modifier: Modifier = Modifier
) {
    Column(modifier.clip(RoundedCornerShape(14.dp)).background(NusaColors.Card).padding(14.dp)) {
        Icon(icon, contentDescription = null, tint = NusaColors.Teal, modifier = Modifier.size(20.dp))
        Spacer(Modifier.height(8.dp))
        Text(label, style = MaterialTheme.typography.labelSmall, color = NusaColors.OnSurfaceVariant)
        Text(value1, style = MaterialTheme.typography.titleMedium, color = NusaColors.Ocean)
        Text(value2, style = MaterialTheme.typography.labelSmall, color = NusaColors.OnSurfaceVariant)
    }
}

@Composable
private fun FacilitiesCard() {
    Column(
        Modifier.padding(horizontal = 16.dp).fillMaxWidth().clip(RoundedCornerShape(16.dp))
            .background(NusaColors.Card).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Fasilitas Tersedia", style = MaterialTheme.typography.titleMedium, color = NusaColors.Ocean)
        val facilities = listOf("Area Parkir Luas", "Musholla", "Pemandu Resmi", "Toilet Bersih", "Toko Suvenir", "Akses Kursi Roda")
        val columns = listOf(facilities.take(3), facilities.drop(3))
        columns.forEach { column ->
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                column.forEach { facility ->
                    Text(
                        facility,
                        style = MaterialTheme.typography.labelSmall,
                        color = NusaColors.Ocean,
                        modifier = Modifier.weight(1f).clip(RoundedCornerShape(10.dp))
                            .background(NusaColors.SurfaceLow).padding(10.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun EditorialDescription() {
    Column(Modifier.padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text("Maha Karya Dinasti Syailendra", style = MaterialTheme.typography.headlineMedium, color = NusaColors.Ocean)
        Text(
            "Candi Borobudur merupakan mahakarya monumen Buddha terbesar di dunia yang dibangun pada abad ke-8 hingga ke-9 oleh Dinasti Syailendra. Struktur megah ini tersusun dari lebih dari dua juta blok batu andesit tanpa perekat.",
            style = MaterialTheme.typography.bodyMedium,
            color = NusaColors.OnSurfaceVariant
        )
        Text(
            "Dinding-dinding lorong dihiasi oleh ribuan panel relief pahatan batu andesit yang menceritakan perjalanan hidup Sang Buddha, menjadikannya tidak hanya situs sejarah, tetapi juga perpustakaan visual budaya Nusantara.",
            style = MaterialTheme.typography.bodyMedium,
            color = NusaColors.OnSurfaceVariant
        )
        Row(Modifier.clip(RoundedCornerShape(12.dp)).background(NusaColors.Mint.copy(alpha = 0.3f)).padding(12.dp)) {
            Icon(Icons.Default.Lightbulb, contentDescription = null, tint = NusaColors.Teal, modifier = Modifier.size(20.dp))
            Spacer(Modifier.width(10.dp))
            Column {
                Text("Tips Waktu Berkunjung", style = MaterialTheme.typography.titleMedium, color = NusaColors.Ocean)
                Text(
                    "Tiba sebelum 07.30 WIB untuk menyaksikan kabut pagi di gunung Merapi dan Menoreh. Gunakan pakaian sopan dan alas kaki yang nyaman.",
                    style = MaterialTheme.typography.bodySmall,
                    color = NusaColors.OnSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun MapCard(destination: Destination) {
    Column(
        Modifier.padding(16.dp).fillMaxWidth().clip(RoundedCornerShape(16.dp))
            .background(NusaColors.Card).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Map, contentDescription = null, tint = NusaColors.OceanDeep)
            Spacer(Modifier.width(8.dp))
            Text("Peta & Navigasi", style = MaterialTheme.typography.titleMedium, color = NusaColors.Ocean)
            Spacer(Modifier.weight(1f))
            Text("Magelang, Jateng", style = MaterialTheme.typography.labelSmall, color = NusaColors.OnSurfaceVariant)
        }
        Box(
            Modifier.fillMaxWidth().height(120.dp).clip(RoundedCornerShape(12.dp))
                .background(Brush.linearGradient(listOf(NusaColors.OceanDeep, NusaColors.TealDark))),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(Icons.Default.NearMe, contentDescription = null, tint = Color.White)
                Text("42 km dari Pusat Kota Yogyakarta", style = MaterialTheme.typography.bodySmall, color = Color.White)
            }
        }
        NusaSecondaryButton(
            text = "Buka Petunjuk Arah / Google Maps",
            onClick = {},
            modifier = Modifier.fillMaxWidth(),
            leadingIcon = { Icon(Icons.Default.Directions, contentDescription = null) }
        )
    }
}

@Composable
private fun DetailActionTray(
    destination: Destination,
    isSaved: Boolean,
    onBack: () -> Unit,
    onToggleSaved: () -> Unit,
    onPlanTrip: () -> Unit
) {
    Surface(color = NusaColors.Card.copy(alpha = 0.96f), shadowElevation = 8.dp) {
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Text("Mulai Dari", style = MaterialTheme.typography.labelSmall, color = NusaColors.OnSurfaceVariant)
                Text(
                    "${formatRupiah(destination.ticketPrice)} /org",
                    style = MaterialTheme.typography.titleMedium,
                    color = NusaColors.Ocean
                )
            }
            IconButton(onClick = onBack) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Kembali ke Destinasi", tint = NusaColors.Ocean)
            }
            Spacer(Modifier.width(8.dp))
            NusaPrimaryButton(
                text = if (isSaved) "Tersimpan" else "Rencana Perjalanan",
                onClick = if (isSaved) onToggleSaved else onPlanTrip,
                leadingIcon = {
                    if (isSaved) Icon(Icons.Default.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
                }
            )
        }
    }
}
