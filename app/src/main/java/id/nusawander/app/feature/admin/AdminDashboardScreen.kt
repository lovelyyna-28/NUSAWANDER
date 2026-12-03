package id.nusawander.app.feature.admin

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.CloudUpload
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.PieChart
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import id.nusawander.app.core.designsystem.NusaColors
import id.nusawander.app.core.designsystem.NusaPrimaryButton
import id.nusawander.app.core.util.formatRupiah
import id.nusawander.app.domain.model.Destination

@Composable
fun AdminDashboardScreen(
    onBack: () -> Unit,
    viewModel: AdminViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        containerColor = NusaColors.Surface,
        topBar = {
            Surface(color = NusaColors.Card, shadowElevation = 1.dp) {
                Row(Modifier.fillMaxWidth().height(64.dp).padding(horizontal = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                    androidx.compose.material3.IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Kembali")
                    }
                    Text("Dashboard Admin • Kelola Destinasi", style = MaterialTheme.typography.titleMedium, color = NusaColors.Ocean)
                }
            }
        }
    ) { padding ->
        Column(
            Modifier.padding(padding).fillMaxSize().verticalScroll(rememberScrollState()).padding(bottom = 24.dp)
        ) {
            WelcomeBanner()
            Spacer(Modifier.height(14.dp))
            MetricGrid()
            Spacer(Modifier.height(16.dp))
            DirectoryCard(destinations = uiState.destinations)
            Spacer(Modifier.height(16.dp))
            CategoryDistribution()
            Spacer(Modifier.height(16.dp))
            ActivityLog()
            Spacer(Modifier.height(16.dp))
            QuickAddForm(
                name = uiState.formName,
                onNameChange = viewModel::onFormNameChange,
                ticket = uiState.formTicket,
                onTicketChange = viewModel::onFormTicketChange,
                onSave = viewModel::saveForm
            )
        }
    }
}

@Composable
private fun WelcomeBanner() {
    Column(
        Modifier.padding(16.dp).fillMaxWidth().clip(RoundedCornerShape(20.dp))
            .background(NusaColors.Ocean).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text("Sistem Kurasi Aktif • Sinkronisasi Cloud Otomatis", style = MaterialTheme.typography.labelSmall, color = NusaColors.Mint)
        Text("Selamat Datang Kembali, Riana Danuputri!", style = MaterialTheme.typography.headlineMedium, color = Color.White)
        Text(
            "Kelola 48 destinasi nusantara terdaftar, pantau pembaruan tiket berkala, dan verifikasi kurasi foto publik beresolusi tinggi.",
            style = MaterialTheme.typography.bodyMedium,
            color = NusaColors.OnOceanContainer
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            NusaPrimaryButton(
                text = "Tambah Destinasi",
                onClick = {},
                leadingIcon = { Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(18.dp)) }
            )
            androidx.compose.material3.OutlinedButton(
                onClick = {},
                shape = RoundedCornerShape(12.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color.White.copy(alpha = 0.5f)),
                colors = androidx.compose.material3.ButtonDefaults.outlinedButtonColors(contentColor = Color.White)
            ) {
                Icon(Icons.Default.Download, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text("Ekspor Data")
            }
        }
    }
}

@Composable
private fun MetricGrid() {
    val metrics = listOf(
        Quad("48 Destinasi", "Terverifikasi", Icons.Default.Explore),
        Quad("6 Kategori", "Kategori Aktif", Icons.Default.Category),
        Quad("192 Foto", "100% HD & Berlisensi", Icons.Default.PhotoCamera),
        Quad("10:45 WIB", "Pembaruan Terakhir", Icons.Default.Sync)
    )
    Column(Modifier.padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        metrics.chunked(2).forEach { row ->
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                row.forEach { metric ->
                    Column(
                        Modifier.weight(1f).clip(RoundedCornerShape(14.dp))
                            .background(NusaColors.Card).padding(14.dp)
                    ) {
                        Icon(metric.icon, contentDescription = null, tint = NusaColors.Teal, modifier = Modifier.size(20.dp))
                        Text(metric.value, style = MaterialTheme.typography.titleLarge, color = NusaColors.Ocean)
                        Text(metric.label, style = MaterialTheme.typography.labelSmall, color = NusaColors.OnSurfaceVariant)
                    }
                }
            }
        }
    }
}

private data class Quad(val value: String, val label: String, val icon: ImageVector)

@Composable
private fun DirectoryCard(destinations: List<Destination>) {
    Column(
        Modifier.padding(horizontal = 16.dp).fillMaxWidth().clip(RoundedCornerShape(16.dp))
            .background(NusaColors.Card).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Kelola Direktori Destinasi", style = MaterialTheme.typography.headlineSmall, color = NusaColors.Ocean)
        Text("Menampilkan ${destinations.size} dari 48 Destinasi", style = MaterialTheme.typography.labelSmall, color = NusaColors.OnSurfaceVariant)
        OutlinedTextField(
            value = "",
            onValueChange = {},
            placeholder = { Text("Cari nama destinasi, kota, atau ID...") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = NusaColors.SurfaceLow,
                unfocusedContainerColor = NusaColors.SurfaceLow
            )
        )
        destinations.forEach { destination ->
            Row(
                Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp))
                    .background(NusaColors.SurfaceLow).padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                AsyncImage(
                    model = destination.imageUrl,
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.size(44.dp).clip(RoundedCornerShape(8.dp))
                )
                Spacer(Modifier.width(8.dp))
                Column(Modifier.weight(1f)) {
                    Text(destination.name, style = MaterialTheme.typography.labelMedium, color = NusaColors.Ocean)
                    Text(destination.location, style = MaterialTheme.typography.labelSmall, color = NusaColors.OnSurfaceVariant)
                    Text("${formatRupiah(destination.ticketPrice)} / org", style = MaterialTheme.typography.labelSmall, color = NusaColors.Teal)
                }
                Text("Publik", style = MaterialTheme.typography.labelSmall, color = NusaColors.Forest)
            }
        }
        Text("Menampilkan 1–${destinations.size} dari 48 destinasi nusantara", style = MaterialTheme.typography.labelSmall,
            color = NusaColors.OnSurfaceVariant)
    }
}

@Composable
private fun CategoryDistribution() {
    val data = listOf(
        "Wisata Alam & Safari" to 37,
        "Cagar Budaya & Tradisi" to 25,
        "Situs Sejarah Monumen" to 19,
        "Kuliner Tradisional" to 15,
        "Wisata Modern & Selfie" to 4
    )
    Column(
        Modifier.padding(horizontal = 16.dp).fillMaxWidth().clip(RoundedCornerShape(16.dp))
            .background(NusaColors.Card).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.PieChart, contentDescription = null, tint = NusaColors.Teal)
            Spacer(Modifier.width(8.dp))
            Text("Distribusi Kategori Wisata", style = MaterialTheme.typography.titleMedium, color = NusaColors.Ocean)
        }
        data.forEachIndexed { index, (label, percent) ->
            Column {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(label, style = MaterialTheme.typography.labelSmall, color = NusaColors.OnSurface)
                    Text("$percent%", style = MaterialTheme.typography.labelSmall, color = NusaColors.Ocean)
                }
                Box(Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(999.dp))
                    .background(NusaColors.SurfaceContainer)) {
                    Box(
                        Modifier.fillMaxWidth(percent / 100f).fillMaxSize().clip(RoundedCornerShape(999.dp))
                            .background(
                                listOf(NusaColors.Teal, NusaColors.OceanDeep, NusaColors.ForestContainer,
                                    NusaColors.Ocean, NusaColors.Outline)[index]
                            )
                    )
                }
            }
        }
    }
}

@Composable
private fun ActivityLog() {
    val logs = listOf(
        "Riana Danuputri memperbarui tiket Candi Borobudur" to "2 jam lalu • Penyesuaian HTM Domestik",
        "Sistem mengimpor 1 usulan dari kurasi AI (Curug Gomblang)" to "3 jam lalu • Menunggu Verifikasi",
        "Admin Regional menambahkan foto resolusi tinggi Tebing Breksi" to "Kemarin • 8 Foto Baru Terlisensi"
    )
    Column(
        Modifier.padding(horizontal = 16.dp).fillMaxWidth().clip(RoundedCornerShape(16.dp))
            .background(NusaColors.Card).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.History, contentDescription = null, tint = NusaColors.Teal)
            Spacer(Modifier.width(8.dp))
            Text("Aktivitas Admin Terkini", style = MaterialTheme.typography.titleMedium, color = NusaColors.Ocean)
        }
        logs.forEach { (title, sub) ->
            Row {
                Box(Modifier.size(8.dp).padding(top = 6.dp).clip(RoundedCornerShape(999.dp)).background(NusaColors.Teal))
                Spacer(Modifier.width(10.dp))
                Column {
                    Text(title, style = MaterialTheme.typography.labelMedium, color = NusaColors.Ocean)
                    Text(sub, style = MaterialTheme.typography.labelSmall, color = NusaColors.OnSurfaceVariant)
                }
            }
        }
    }
}

@Composable
private fun QuickAddForm(
    name: String,
    onNameChange: (String) -> Unit,
    ticket: String,
    onTicketChange: (String) -> Unit,
    onSave: () -> Unit
) {
    Column(
        Modifier.padding(16.dp).fillMaxWidth().clip(RoundedCornerShape(16.dp))
            .background(NusaColors.SurfaceLow).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text("Formulir Tambah Destinasi Cepat", style = MaterialTheme.typography.titleMedium, color = NusaColors.Ocean)
        OutlinedTextField(
            value = name,
            onValueChange = onNameChange,
            placeholder = { Text("Contoh: Goa Jomblang, Telaga Warna...") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = NusaColors.Card,
                unfocusedContainerColor = NusaColors.Card
            )
        )
        OutlinedTextField(
            value = ticket,
            onValueChange = onTicketChange,
            placeholder = { Text("Estimasi tiket (Rp)") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = NusaColors.Card,
                unfocusedContainerColor = NusaColors.Card
            )
        )
        Box(
            Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).background(NusaColors.Card).padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(Icons.Default.CloudUpload, contentDescription = null, tint = NusaColors.Teal)
                Text("Tarik & Letakkan Foto Disini", style = MaterialTheme.typography.labelMedium, color = NusaColors.Ocean)
                Text("Format JPG, WebP, PNG (Maks 5 MB)", style = MaterialTheme.typography.labelSmall, color = NusaColors.OnSurfaceVariant)
            }
        }
        NusaPrimaryButton(
            text = "Simpan ke Katalog Destinasi",
            onClick = onSave,
            modifier = Modifier.fillMaxWidth(),
            leadingIcon = { Icon(Icons.Default.Save, contentDescription = null, modifier = Modifier.size(18.dp)) }
        )
    }
}
