package id.nusawander.app.feature.itinerary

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
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.EditCalendar
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Luggage
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import id.nusawander.app.data.local.NusaImages
import id.nusawander.app.domain.model.SavedTrip
import id.nusawander.app.domain.model.TripStatus

@Composable
fun MyItineraryScreen(
    onNavigate: (String) -> Unit,
    onOpenPlan: () -> Unit,
    viewModel: MyItineraryViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    MainScaffold(currentRoute = AppDestinations.ITINERARY, pageTitle = "Itinerary", onNavigate = onNavigate) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .background(NusaColors.Surface)
                .padding(bottom = 24.dp)
        ) {
            Header(onCreateTrip = { onNavigate(AppDestinations.PLAN) })
            Spacer(Modifier.height(16.dp))
            FilterTabs(
                selected = uiState.filter,
                trips = uiState.trips,
                onSelected = viewModel::onFilterSelected
            )
            Spacer(Modifier.height(16.dp))
            uiState.visibleTrips.forEach { trip ->
                TripCard(
                    trip = trip,
                    onOpenDetail = onOpenPlan,
                    onEdit = { onNavigate(AppDestinations.PLAN) },
                    onDelete = { viewModel.onDeleteRequested(trip) }
                )
                Spacer(Modifier.height(16.dp))
            }
            EmptyStateBanner(onStart = { onNavigate(AppDestinations.PLAN) })
        }
    }

    val tripToDelete = uiState.tripToDelete
    if (tripToDelete != null) {
        AlertDialog(
            onDismissRequest = viewModel::onDeleteDismissed,
            icon = { Icon(Icons.Default.Delete, contentDescription = null, tint = NusaColors.Error) },
            title = { Text("Hapus Rencana?", color = NusaColors.Ocean) },
            text = {
                Text(
                    "Tindakan ini tidak dapat dibatalkan. Apakah Anda yakin ingin menghapus rencana liburan \"${tripToDelete.plan.title}\" dari daftar tersimpan?",
                    style = MaterialTheme.typography.bodyMedium,
                    color = NusaColors.OnSurfaceVariant
                )
            },
            confirmButton = {
                TextButton(
                    onClick = viewModel::confirmDelete,
                    colors = ButtonDefaults.textButtonColors(contentColor = NusaColors.Error)
                ) { Text("Hapus Rencana") }
            },
            dismissButton = {
                TextButton(onClick = viewModel::onDeleteDismissed) { Text("Batal") }
            },
            containerColor = NusaColors.Card
        )
    }
}

@Composable
private fun Header(onCreateTrip: () -> Unit) {
    Column(Modifier.padding(horizontal = 16.dp).padding(top = 16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text("KOLEKSI PETUALANGAN", style = MaterialTheme.typography.labelSmall, color = NusaColors.Teal)
                Text("Itinerary Saya", style = MaterialTheme.typography.displayMedium, color = NusaColors.Ocean)
                Text(
                    "Semua rencana perjalananmu tersimpan rapi di satu tempat.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = NusaColors.OnSurfaceVariant
                )
            }
            Box(
                Modifier.size(56.dp).clip(RoundedCornerShape(16.dp))
                    .background(NusaColors.Mint.copy(alpha = 0.4f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Luggage, contentDescription = null, tint = NusaColors.Teal, modifier = Modifier.size(28.dp))
            }
        }
        NusaPrimaryButton(
            text = "Buat Perjalanan Baru",
            onClick = onCreateTrip,
            modifier = Modifier.fillMaxWidth(),
            leadingIcon = { Icon(Icons.Default.AddCircle, contentDescription = null, modifier = Modifier.size(18.dp)) }
        )
    }
}

@Composable
private fun FilterTabs(selected: TripFilter, trips: List<SavedTrip>, onSelected: (TripFilter) -> Unit) {
    Row(
        Modifier.padding(horizontal = 16.dp).fillMaxWidth().clip(RoundedCornerShape(12.dp))
            .background(NusaColors.SurfaceContainer).padding(4.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        TripFilter.entries.forEach { filter ->
            val count = when (filter) {
                TripFilter.SEMUA -> trips.size
                TripFilter.MENDATANG -> trips.count { it.status == TripStatus.MENDATANG }
                TripFilter.SELESAI -> trips.count { it.status == TripStatus.SELESAI }
            }
            val active = filter == selected
            Box(
                Modifier.weight(1f).clip(RoundedCornerShape(10.dp))
                    .background(if (active) NusaColors.Card else Color.Transparent)
                    .padding(vertical = 10.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "${filter.label} ($count)",
                    style = MaterialTheme.typography.labelSmall,
                    color = if (active) NusaColors.Ocean else NusaColors.OnSurfaceVariant,
                    fontWeight = if (active) FontWeight.SemiBold else FontWeight.Normal
                )
            }
            if (filter != TripFilter.SELESAI) Spacer(Modifier.width(0.dp))
        }
    }
}

@Composable
private fun TripCard(
    trip: SavedTrip,
    onOpenDetail: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    val isCompleted = trip.status == TripStatus.SELESAI
    Column(
        Modifier.padding(horizontal = 16.dp).fillMaxWidth().clip(RoundedCornerShape(20.dp))
            .background(NusaColors.Card)
    ) {
        Box(Modifier.fillMaxWidth().height(if (isCompleted) 144.dp else 176.dp)) {
            AsyncImage(
                model = if (isCompleted) NusaImages.BATURRADEN else NusaImages.BOROBUDUR,
                contentDescription = trip.plan.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                Modifier.fillMaxSize().background(
                    Brush.verticalGradient(listOf(Color.Transparent, NusaColors.Ocean.copy(alpha = 0.8f)))
                )
            )
            Row(
                Modifier.align(Alignment.TopStart).padding(12.dp).clip(RoundedCornerShape(999.dp))
                    .background(NusaColors.Mint.copy(alpha = 0.85f)).padding(horizontal = 8.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    if (isCompleted) Icons.Default.CheckCircle else Icons.Default.Verified,
                    contentDescription = null,
                    tint = NusaColors.Teal,
                    modifier = Modifier.size(14.dp)
                )
                Spacer(Modifier.width(4.dp))
                Text(if (isCompleted) "Selesai" else "Tersimpan • Siap Jalan", style = MaterialTheme.typography.labelSmall, color = NusaColors.Ocean)
            }
            Row(Modifier.align(Alignment.BottomStart).padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.LocationOn, contentDescription = null, tint = Color.White, modifier = Modifier.size(14.dp))
                Text(trip.location, style = MaterialTheme.typography.labelSmall, color = Color.White)
            }
            Text(
                "${trip.plan.preferences.days} Hari • ${trip.plan.preferences.travelers} Peserta",
                style = MaterialTheme.typography.labelSmall,
                color = Color.White,
                modifier = Modifier.align(Alignment.BottomEnd).padding(12.dp)
                    .clip(RoundedCornerShape(999.dp)).background(NusaColors.Ocean.copy(alpha = 0.7f))
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            )
        }
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(trip.plan.title, style = MaterialTheme.typography.headlineSmall, color = NusaColors.Ocean)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    if (isCompleted) Icons.Default.History else Icons.Default.CalendarToday,
                    contentDescription = null,
                    tint = NusaColors.Outline,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(Modifier.width(6.dp))
                Text(trip.dateRange, style = MaterialTheme.typography.labelSmall, color = NusaColors.OnSurfaceVariant)
            }
            if (isCompleted) {
                Row(
                    Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp))
                        .background(NusaColors.SurfaceContainer).padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.ReceiptLong, contentDescription = null, tint = NusaColors.Ocean)
                    Spacer(Modifier.width(10.dp))
                    Column(Modifier.weight(1f)) {
                        Text("Total Realisasi", style = MaterialTheme.typography.labelSmall, color = NusaColors.OnSurfaceVariant)
                        Text(formatRupiah(trip.plan.budget.total), style = MaterialTheme.typography.titleMedium, color = NusaColors.Ocean)
                    }
                    Text("Hemat 12%", style = MaterialTheme.typography.labelSmall, color = NusaColors.Forest)
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    NusaSecondaryButton(text = "Lihat Catatan", onClick = onOpenDetail, modifier = Modifier.weight(1f))
                    NusaSecondaryButton(text = "Pesan Ulang", onClick = onEdit, modifier = Modifier.weight(1f))
                }
            } else {
                Column(Modifier.clip(RoundedCornerShape(12.dp)).background(NusaColors.SurfaceLow).padding(12.dp)) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Kesehatan Anggaran", style = MaterialTheme.typography.labelSmall, color = NusaColors.OnSurfaceVariant)
                        Text("72% Terkendali", style = MaterialTheme.typography.labelSmall, color = NusaColors.Teal)
                    }
                    Box(Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(999.dp)).background(NusaColors.SurfaceContainer)) {
                        Box(Modifier.fillMaxWidth(0.72f).fillMaxSize().clip(RoundedCornerShape(999.dp)).background(NusaColors.Teal))
                    }
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Total Estimasi ${formatRupiah(trip.plan.budget.total)}", style = MaterialTheme.typography.labelSmall, color = NusaColors.Ocean)
                        Text("Sisa Aman +${formatRupiah(trip.plan.budget.remaining)}", style = MaterialTheme.typography.labelSmall, color = NusaColors.Forest)
                    }
                }
                NusaPrimaryButton(text = "Lihat Detail Itinerary  →", onClick = onOpenDetail, modifier = Modifier.fillMaxWidth())
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    NusaSecondaryButton(
                        text = "Edit Rencana",
                        onClick = onEdit,
                        modifier = Modifier.weight(1f),
                        leadingIcon = { Icon(Icons.Default.EditCalendar, contentDescription = null, modifier = Modifier.size(16.dp)) }
                    )
                    NusaSecondaryButton(
                        text = "Hapus",
                        onClick = onDelete,
                        modifier = Modifier.weight(1f),
                        leadingIcon = { Icon(Icons.Default.Delete, contentDescription = null, modifier = Modifier.size(16.dp)) }
                    )
                }
            }
        }
    }
}

@Composable
private fun EmptyStateBanner(onStart: () -> Unit) {
    Column(
        Modifier.padding(16.dp).fillMaxWidth().clip(RoundedCornerShape(16.dp))
            .background(NusaColors.SurfaceLow).padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Icon(Icons.Default.Explore, contentDescription = null, tint = NusaColors.Teal, modifier = Modifier.size(32.dp))
        Text("Belum Ada Perjalanan Lain yang Tersimpan", style = MaterialTheme.typography.titleMedium, color = NusaColors.Ocean)
        Text(
            "Temukan pulau impian, atur budget harian otomatis, dan simpan rencana liburan berikutnya.",
            style = MaterialTheme.typography.bodySmall,
            color = NusaColors.OnSurfaceVariant
        )
        NusaPrimaryButton(text = "Mulai Rencanakan", onClick = onStart)
    }
}
