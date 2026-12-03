package id.nusawander.app.feature.result

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.EditCalendar
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.SyncAlt
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import id.nusawander.app.core.designsystem.MainScaffold
import id.nusawander.app.core.designsystem.NusaColors
import id.nusawander.app.core.designsystem.NusaPrimaryButton
import id.nusawander.app.core.designsystem.NusaSecondaryButton
import id.nusawander.app.core.navigation.AppDestinations
import id.nusawander.app.core.util.formatRupiah
import id.nusawander.app.domain.model.BudgetBreakdown
import id.nusawander.app.domain.model.ItineraryItem
import id.nusawander.app.domain.model.ItineraryPlan

@Composable
fun ItineraryResultScreen(
    onNavigate: (String) -> Unit,
    onBack: () -> Unit,
    onEditPlan: () -> Unit,
    viewModel: ItineraryResultViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val plan = uiState.plan

    MainScaffold(currentRoute = AppDestinations.ITINERARY, pageTitle = "Itinerary", onNavigate = onNavigate) { padding ->
        if (plan == null) {
            Box(Modifier.padding(padding).fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Menyusun rencana perjalanan...", color = NusaColors.OnSurfaceVariant)
            }
            return@MainScaffold
        }

        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .background(NusaColors.Surface)
                .padding(bottom = 24.dp)
        ) {
            IntroSection()
            Spacer(Modifier.height(12.dp))
            TripSummaryCard(plan)
            Spacer(Modifier.height(16.dp))
            BudgetCard(plan.budget)
            Spacer(Modifier.height(20.dp))
            TimelineSection(plan)
            Spacer(Modifier.height(16.dp))
            AiAlternativeCard(
                buttonLabel = uiState.aiButtonLabel,
                resultVisible = uiState.aiResultVisible,
                onRegenerate = viewModel::regenerateAlternatives
            )
            Spacer(Modifier.height(16.dp))
            Column(Modifier.padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                NusaPrimaryButton(
                    text = if (uiState.isSaved) "Itinerary Tersimpan" else "Simpan Itinerary",
                    onClick = viewModel::savePlan,
                    modifier = Modifier.fillMaxWidth(),
                    leadingIcon = { Icon(Icons.Default.Bookmark, contentDescription = null, modifier = Modifier.size(18.dp)) }
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    NusaSecondaryButton(
                        text = "Ubah Rencana",
                        onClick = onEditPlan,
                        modifier = Modifier.weight(1f),
                        leadingIcon = { Icon(Icons.Default.EditCalendar, contentDescription = null, modifier = Modifier.size(18.dp)) }
                    )
                    NusaSecondaryButton(
                        text = "Unduh PDF",
                        onClick = {},
                        modifier = Modifier.weight(1f)
                    )
                }
                NusaSecondaryButton(text = "Kembali ke Itinerary Saya", onClick = onBack, modifier = Modifier.fillMaxWidth())
            }
        }
    }
}

@Composable
private fun IntroSection() {
    Column(Modifier.padding(horizontal = 16.dp).padding(top = 16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = NusaColors.Teal, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(6.dp))
            Text("TERSUSUN OTOMATIS SESUAI PREFERENSI", style = MaterialTheme.typography.labelSmall, color = NusaColors.Teal)
        }
        Text("Rencana Perjalananmu Siap!", style = MaterialTheme.typography.displayMedium, color = NusaColors.Ocean)
        Text(
            "Berikut susunan perjalanan dan estimasi keuangan yang disesuaikan dengan ritme santai dan anggaranmu.",
            style = MaterialTheme.typography.bodyMedium,
            color = NusaColors.OnSurfaceVariant
        )
    }
}

@Composable
private fun TripSummaryCard(plan: ItineraryPlan) {
    Column(
        Modifier.padding(horizontal = 16.dp).fillMaxWidth().clip(RoundedCornerShape(16.dp))
            .background(NusaColors.Card).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(plan.theme, style = MaterialTheme.typography.labelSmall, color = NusaColors.Teal)
            Spacer(Modifier.weight(1f))
            IconButton(onClick = {}) { Icon(Icons.Default.Share, contentDescription = "Bagikan") }
        }
        Text(plan.title, style = MaterialTheme.typography.headlineMedium, color = NusaColors.Ocean)
        val details = listOf(
            Icons.Default.LocationOn to ("Destinasi" to plan.destinationLocation),
            Icons.Default.Schedule to ("Durasi" to "${plan.preferences.days} Hari (12-14 Des)"),
            Icons.Default.Group to ("Peserta" to "${plan.preferences.travelers} Orang"),
            Icons.Default.Payments to ("Total Plafon" to formatRupiah(plan.budget.ceiling))
        )
        details.chunked(2).forEach { row ->
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                row.forEach { (icon, labelValue) ->
                    DetailTile(
                        icon = icon,
                        label = labelValue.first,
                        value = labelValue.second,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
private fun DetailTile(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Row(modifier.clip(RoundedCornerShape(12.dp)).background(NusaColors.SurfaceLow).padding(10.dp),
        verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, contentDescription = null, tint = NusaColors.Teal, modifier = Modifier.size(18.dp))
        Spacer(Modifier.width(8.dp))
        Column {
            Text(label, style = MaterialTheme.typography.labelSmall, color = NusaColors.OnSurfaceVariant)
            Text(value, style = MaterialTheme.typography.labelMedium, color = NusaColors.Ocean)
        }
    }
}

@Composable
private fun BudgetCard(budget: BudgetBreakdown) {
    Column(
        Modifier.padding(horizontal = 16.dp).fillMaxWidth().clip(RoundedCornerShape(16.dp))
            .background(NusaColors.Card).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Payments, contentDescription = null, tint = NusaColors.Teal)
            Spacer(Modifier.width(8.dp))
            Text("Kalkulasi Anggaran", style = MaterialTheme.typography.headlineSmall, color = NusaColors.Ocean)
            Spacer(Modifier.weight(1f))
            Row(
                Modifier.clip(RoundedCornerShape(999.dp)).background(NusaColors.Mint.copy(alpha = 0.5f))
                    .padding(horizontal = 8.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.CheckCircle, contentDescription = null, tint = NusaColors.Teal, modifier = Modifier.size(14.dp))
                Spacer(Modifier.width(4.dp))
                Text("${String.format("%.1f", budget.usedPercent)}% Terpakai",
                    style = MaterialTheme.typography.labelSmall, color = NusaColors.Teal)
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Column(Modifier.weight(1f).clip(RoundedCornerShape(12.dp)).background(NusaColors.Surface).padding(12.dp)) {
                Text("Estimasi Total", style = MaterialTheme.typography.labelSmall, color = NusaColors.OnSurfaceVariant)
                Text(formatRupiah(budget.total), style = MaterialTheme.typography.headlineSmall, color = NusaColors.Teal)
                Text("dari pagu ${formatRupiah(budget.ceiling)}", style = MaterialTheme.typography.labelSmall, color = NusaColors.OnSurfaceVariant)
            }
            Column(Modifier.weight(1f).clip(RoundedCornerShape(12.dp)).background(NusaColors.SurfaceLow).padding(12.dp)) {
                Text("Sisa Aman", style = MaterialTheme.typography.labelSmall, color = NusaColors.OnSurfaceVariant)
                Text(formatRupiah(budget.remaining), style = MaterialTheme.typography.headlineSmall, color = NusaColors.Forest)
                Text("Dana darurat / sisa", style = MaterialTheme.typography.labelSmall, color = NusaColors.OnSurfaceVariant)
            }
        }
        Text("Komposisi Alokasi", style = MaterialTheme.typography.labelMedium, color = NusaColors.Ocean)
        SegmentedBudgetBar(budget)
        BudgetLine("Tiket Masuk & Wisata", "4 Destinasi terpilih", budget.tickets, NusaColors.Teal)
        BudgetLine("Estimasi Kuliner", "Makan siang, malam, angkringan (3 hari)", budget.food, NusaColors.MintDim)
        BudgetLine("Estimasi Penginapan", "Hotel Bintang 3 Malioboro (2 Malam)", budget.lodging, NusaColors.OceanDeep)
        BudgetLine("Transportasi & Bahan Bakar", "Sewa motor & bensin lokal", budget.transport, NusaColors.Sage)
        Row(Modifier.clip(RoundedCornerShape(10.dp)).background(NusaColors.SurfaceLow).padding(10.dp)) {
            Icon(Icons.Default.Info, contentDescription = null, modifier = Modifier.size(16.dp), tint = NusaColors.Outline)
            Spacer(Modifier.width(8.dp))
            Text(
                "Seluruh biaya merupakan estimasi berdasarkan data rata-rata terkini, bukan harga mutlak. Fluktuasi tarif tiket musiman dapat mempengaruhi total pengeluaran akhir.",
                style = MaterialTheme.typography.bodySmall,
                color = NusaColors.OnSurfaceVariant
            )
        }
    }
}

@Composable
private fun SegmentedBudgetBar(budget: BudgetBreakdown) {
    val total = budget.total.coerceAtLeast(1).toFloat()
    val segments = listOf(
        budget.tickets / total to NusaColors.Teal,
        budget.food / total to NusaColors.MintDim,
        budget.lodging / total to NusaColors.OceanDeep,
        budget.transport / total to NusaColors.Sage
    )
    Row(Modifier.fillMaxWidth().height(12.dp).clip(RoundedCornerShape(999.dp)).background(NusaColors.SurfaceContainer)) {
        segments.forEach { (fraction, color) ->
            Box(Modifier.weight(fraction.coerceAtLeast(0.01f)).fillMaxSize().background(color))
        }
    }
}

@Composable
private fun BudgetLine(label: String, sub: String, amount: Int, color: Color) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(8.dp).clip(RoundedCornerShape(999.dp)).background(color))
        Spacer(Modifier.width(8.dp))
        Column(Modifier.weight(1f)) {
            Text(label, style = MaterialTheme.typography.bodySmall, color = NusaColors.OnSurface)
            Text(sub, style = MaterialTheme.typography.labelSmall, color = NusaColors.OnSurfaceVariant)
        }
        Text(formatRupiah(amount), style = MaterialTheme.typography.labelMedium, color = NusaColors.Ocean)
    }
}

@Composable
private fun TimelineSection(plan: ItineraryPlan) {
    Column(Modifier.padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Jadwal Perjalanan", style = MaterialTheme.typography.headlineMedium, color = NusaColors.Ocean)
        Text("Rute optimal berurutan untuk menghindari macet", style = MaterialTheme.typography.bodySmall, color = NusaColors.OnSurfaceVariant)
        plan.days.forEach { day ->
            val dayItems = plan.items.filter { it.day == day }
            Text(
                "HARI $day",
                style = MaterialTheme.typography.labelMedium,
                color = Color.White,
                modifier = Modifier.clip(RoundedCornerShape(999.dp)).background(NusaColors.Ocean)
                    .padding(horizontal = 12.dp, vertical = 6.dp)
            )
            Text(
                if (day == 1) "Eksplorasi Sejarah & Kebudayaan — Jumat, 12 Desember • ${dayItems.size} Titik Kunjungan"
                else "Pesona Panorama & Senja Pesisir — Sabtu, 13 Desember • ${dayItems.size} Titik Kunjungan",
                style = MaterialTheme.typography.labelSmall,
                color = NusaColors.OnSurfaceVariant
            )
            dayItems.forEach { item -> TimelineItemCard(item) }
        }
    }
}

@Composable
private fun TimelineItemCard(item: ItineraryItem) {
    Row(
        Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp))
            .background(NusaColors.Card)
            .border(1.dp, NusaColors.Sage.copy(alpha = 0.5f), RoundedCornerShape(16.dp))
            .padding(12.dp),
        verticalAlignment = Alignment.Top
    ) {
        AsyncImage(
            model = item.imageUrl,
            contentDescription = item.title,
            contentScale = ContentScale.Crop,
            modifier = Modifier.size(64.dp).clip(RoundedCornerShape(10.dp))
        )
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(item.time, style = MaterialTheme.typography.labelSmall, color = NusaColors.Ocean, fontWeight = FontWeight.SemiBold)
            Text(item.typeLabel, style = MaterialTheme.typography.labelSmall, color = NusaColors.Teal)
            Text(item.title, style = MaterialTheme.typography.titleMedium, color = NusaColors.Ocean)
            Text(item.description, style = MaterialTheme.typography.bodySmall, color = NusaColors.OnSurfaceVariant)
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                item.tags.forEach { tag ->
                    Text(
                        tag,
                        style = MaterialTheme.typography.labelSmall,
                        color = NusaColors.OnSurfaceVariant,
                        modifier = Modifier.clip(RoundedCornerShape(999.dp)).background(NusaColors.SurfaceLow)
                            .padding(horizontal = 6.dp, vertical = 3.dp)
                    )
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Hapus", style = MaterialTheme.typography.labelSmall, color = NusaColors.Error)
                Text("Ganti Destinasi ⇄", style = MaterialTheme.typography.labelSmall, color = NusaColors.Teal)
            }
        }
    }
}

@Composable
private fun AiAlternativeCard(
    buttonLabel: String,
    resultVisible: Boolean,
    onRegenerate: () -> Unit
) {
    Column(
        Modifier.padding(horizontal = 16.dp).fillMaxWidth().clip(RoundedCornerShape(16.dp))
            .background(Brush.linearGradient(listOf(NusaColors.SurfaceContainer, NusaColors.SurfaceLow)))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(40.dp).clip(RoundedCornerShape(999.dp)).background(NusaColors.Teal),
                contentAlignment = Alignment.Center) {
                Icon(Icons.Default.Psychology, contentDescription = null, tint = Color.White)
            }
            Spacer(Modifier.width(10.dp))
            Column {
                Text("Belum Cocok dengan Rekomendasi Ini?", style = MaterialTheme.typography.titleMedium, color = NusaColors.Ocean)
                Text(
                    "AI Nusa Wander siap mengacak ulang urutan rute atau mencari destinasi alternatif yang lebih hemat & ramah keluarga.",
                    style = MaterialTheme.typography.bodySmall,
                    color = NusaColors.OnSurfaceVariant
                )
            }
        }
        NusaPrimaryButton(text = buttonLabel, onClick = onRegenerate, modifier = Modifier.fillMaxWidth())
        if (resultVisible) {
            Column(Modifier.clip(RoundedCornerShape(12.dp)).background(NusaColors.Card).padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("REKOMENDASI EKSTERNAL — PERLU DIVERIFIKASI", style = MaterialTheme.typography.labelSmall, color = NusaColors.Error)
                Text("Opsi Pengganti: Hutan Pinus Mangunan & Goa Pindul", style = MaterialTheme.typography.titleMedium, color = NusaColors.Ocean)
                Text(
                    "Alternatif wisata teduh dengan tarif terjangkau (+/- Rp10.000 - Rp40.000/orang) cocok untuk rute hari kedua.",
                    style = MaterialTheme.typography.bodySmall,
                    color = NusaColors.OnSurfaceVariant
                )
                Text("Sumber: Dinas Pariwisata DIY", style = MaterialTheme.typography.labelSmall, color = NusaColors.OnSurfaceVariant)
            }
        }
    }
}
