package id.nusawander.app.feature.admin

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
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
import id.nusawander.app.domain.model.Destination

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminPortalScreen(
    onBack: () -> Unit,
    onOpenDashboard: () -> Unit,
    viewModel: AdminViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    Scaffold(
        containerColor = NusaColors.Surface,
        topBar = {
            Surface(color = NusaColors.Card.copy(alpha = 0.95f), shadowElevation = 1.dp) {
                Row(
                    Modifier.fillMaxWidth().height(64.dp).padding(horizontal = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, contentDescription = "Kembali") }
                    Text("Admin Portal Pengelola", style = MaterialTheme.typography.titleMedium, color = NusaColors.Ocean)
                    Spacer(Modifier.weight(1f))
                    IconButton(onClick = onOpenDashboard) {
                        Icon(Icons.Default.Visibility, contentDescription = "Tinjau Web", tint = NusaColors.Teal)
                    }
                }
            }
        }
    ) { padding ->
        Column(
            Modifier.padding(padding).fillMaxSize().verticalScroll(rememberScrollState()).padding(bottom = 24.dp)
        ) {
            AdminRibbon(onOpenDashboard)
            Spacer(Modifier.height(12.dp))
            AdminIdentity()
            Spacer(Modifier.height(16.dp))
            StatsGrid()
            Spacer(Modifier.height(16.dp))
            QuickActionCard(onAdd = viewModel::openCreateForm)
            Spacer(Modifier.height(16.dp))
            CategoryFilterRow(selected = uiState.category, onSelected = viewModel::onCategorySelected)
            Spacer(Modifier.height(12.dp))
            SearchField(query = uiState.query, onQueryChange = viewModel::onQueryChange)
            Spacer(Modifier.height(16.dp))
            Text(
                "Daftar Destinasi",
                style = MaterialTheme.typography.titleMedium,
                color = NusaColors.Ocean,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            Spacer(Modifier.height(8.dp))
            viewModel.visibleDestinations.forEach { destination ->
                AdminDestinationRow(
                    destination = destination,
                    onEdit = { viewModel.openEditForm(destination) },
                    onDelete = { viewModel.deleteDestination(destination) }
                )
            }
            Spacer(Modifier.height(12.dp))
            PaginationRow()
        }
    }

    if (uiState.showForm) {
        ModalBottomSheet(
            onDismissRequest = viewModel::closeForm,
            sheetState = sheetState,
            containerColor = NusaColors.Surface
        ) {
            DestinationFormSheet(
                uiState = uiState,
                onNameChange = viewModel::onFormNameChange,
                onCategoryChange = viewModel::onFormCategoryChange,
                onRegionChange = viewModel::onFormRegionChange,
                onTicketChange = viewModel::onFormTicketChange,
                onHoursChange = viewModel::onFormHoursChange,
                onClose = viewModel::closeForm,
                onSave = viewModel::saveForm
            )
        }
    }
}

@Composable
private fun AdminRibbon(onOpenDashboard: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().background(NusaColors.SurfaceHigh).padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(Modifier.size(8.dp).clip(RoundedCornerShape(999.dp)).background(NusaColors.Teal))
        Spacer(Modifier.width(8.dp))
        Text("Administrator Portal", style = MaterialTheme.typography.labelMedium, color = NusaColors.Ocean)
        Spacer(Modifier.width(8.dp))
        Text("v2.4", style = MaterialTheme.typography.labelSmall, color = NusaColors.Teal)
        Spacer(Modifier.weight(1f))
        Text("Tinjau Web", style = MaterialTheme.typography.labelSmall, color = NusaColors.Teal,
            modifier = Modifier.clickable(onClick = onOpenDashboard))
    }
}

@Composable
private fun AdminIdentity() {
    Row(
        Modifier.padding(horizontal = 16.dp).fillMaxWidth().clip(RoundedCornerShape(16.dp))
            .background(NusaColors.Card).padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(Modifier.size(56.dp).clip(RoundedCornerShape(999.dp)).background(NusaColors.SurfaceContainer),
            contentAlignment = Alignment.Center) {
            Icon(Icons.Default.Person, contentDescription = null, tint = NusaColors.Ocean, modifier = Modifier.size(30.dp))
        }
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text("Riana Danuputri", style = MaterialTheme.typography.titleMedium, color = NusaColors.Ocean)
            Text("Super Admin • Regional Jawa", style = MaterialTheme.typography.labelSmall, color = NusaColors.OnSurfaceVariant)
            Text("Terverifikasi", style = MaterialTheme.typography.labelSmall, color = NusaColors.Teal)
        }
        IconButton(onClick = {}) { Icon(Icons.Default.Sync, contentDescription = "Sinkronisasi") }
        Box {
            IconButton(onClick = {}) { Icon(Icons.Default.Notifications, contentDescription = "Notifikasi") }
            Box(Modifier.size(8.dp).align(Alignment.TopEnd).clip(RoundedCornerShape(999.dp)).background(NusaColors.Error))
        }
    }
}

@Composable
private fun StatsGrid() {
    val stats = listOf(
        Triple("48", "Total Destinasi", Icons.Default.Explore),
        Triple("6", "Kategori Wisata", Icons.Default.Category),
        Triple("192", "Foto Terverifikasi", Icons.Default.PhotoLibrary),
        Triple("10:45", "Terakhir Diperbarui", Icons.Default.Schedule)
    )
    Column(Modifier.padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        stats.chunked(2).forEach { row ->
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                row.forEach { (value, label, icon) ->
                    Column(
                        Modifier.weight(1f).clip(RoundedCornerShape(14.dp))
                            .background(NusaColors.Card).padding(14.dp)
                    ) {
                        Icon(icon, contentDescription = null, tint = NusaColors.Teal, modifier = Modifier.size(20.dp))
                        Text(value, style = MaterialTheme.typography.headlineSmall, color = NusaColors.Ocean)
                        Text(label, style = MaterialTheme.typography.labelSmall, color = NusaColors.OnSurfaceVariant)
                    }
                }
            }
        }
    }
}

@Composable
private fun QuickActionCard(onAdd: () -> Unit) {
    Row(
        Modifier.padding(horizontal = 16.dp).fillMaxWidth().clip(RoundedCornerShape(14.dp))
            .background(NusaColors.OceanDeep).padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(Modifier.weight(1f)) {
            Text("Tambah Atraksi Baru", style = MaterialTheme.typography.titleMedium, color = Color.White)
            Text("Daftarkan destinasi ke kurasi publik", style = MaterialTheme.typography.labelSmall, color = NusaColors.Mint)
        }
        NusaPrimaryButton(text = "Tambah", onClick = onAdd,
            leadingIcon = { Icon(Icons.Default.AddCircle, contentDescription = null) })
    }
}

@Composable
private fun CategoryFilterRow(selected: String, onSelected: (String) -> Unit) {
    Row(
        Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        listOf("Semua", "Alam", "Budaya", "Sejarah", "Modern").forEach { category ->
            FilterChip(
                selected = category == selected,
                onClick = { onSelected(category) },
                label = { Text(category) },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = NusaColors.Teal,
                    selectedLabelColor = Color.White
                )
            )
        }
    }
}

@Composable
private fun SearchField(query: String, onQueryChange: (String) -> Unit) {
    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        placeholder = { Text("Cari nama destinasi, kota, atau tag...") },
        leadingIcon = { Icon(androidx.compose.material.icons.Icons.Default.Explore, contentDescription = null) },
        singleLine = true,
        shape = RoundedCornerShape(12.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = NusaColors.Card,
            unfocusedContainerColor = NusaColors.Card,
            focusedBorderColor = NusaColors.Teal
        ),
        modifier = Modifier.padding(horizontal = 16.dp).fillMaxWidth()
    )
}

@Composable
private fun AdminDestinationRow(destination: Destination, onEdit: () -> Unit, onDelete: () -> Unit) {
    Row(
        Modifier.padding(horizontal = 16.dp, vertical = 6.dp).fillMaxWidth().clip(RoundedCornerShape(14.dp))
            .background(NusaColors.Card).padding(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            model = destination.imageUrl,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.size(48.dp).clip(RoundedCornerShape(8.dp))
        )
        Spacer(Modifier.width(10.dp))
        Column(Modifier.weight(1f)) {
            Text(destination.name, style = MaterialTheme.typography.labelMedium, color = NusaColors.Ocean)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.LocationOn, contentDescription = null, modifier = Modifier.size(12.dp), tint = NusaColors.Outline)
                Text(destination.location, style = MaterialTheme.typography.labelSmall, color = NusaColors.OnSurfaceVariant)
            }
            Text("Est. Tiket: ${formatRupiah(destination.ticketPrice)}", style = MaterialTheme.typography.labelSmall, color = NusaColors.Teal)
        }
        IconButton(onClick = onEdit) { Icon(Icons.Default.Edit, contentDescription = "Edit", tint = NusaColors.Ocean) }
        IconButton(onClick = onDelete) { Icon(Icons.Default.Delete, contentDescription = "Hapus", tint = NusaColors.Error) }
    }
}

@Composable
private fun PaginationRow() {
    Row(
        Modifier.fillMaxWidth().padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("Halaman 1 dari 12", style = MaterialTheme.typography.labelSmall, color = NusaColors.OnSurfaceVariant)
        Spacer(Modifier.width(12.dp))
        listOf("1", "2", "3").forEachIndexed { index, page ->
            Box(
                Modifier.size(30.dp).clip(RoundedCornerShape(8.dp))
                    .background(if (index == 0) NusaColors.Teal else NusaColors.Card)
                    .clickable {},
                contentAlignment = Alignment.Center
            ) {
                Text(page, style = MaterialTheme.typography.labelSmall,
                    color = if (index == 0) Color.White else NusaColors.Ocean)
            }
            Spacer(Modifier.width(6.dp))
        }
    }
}

@Composable
private fun DestinationFormSheet(
    uiState: AdminUiState,
    onNameChange: (String) -> Unit,
    onCategoryChange: (String) -> Unit,
    onRegionChange: (String) -> Unit,
    onTicketChange: (String) -> Unit,
    onHoursChange: (String) -> Unit,
    onClose: () -> Unit,
    onSave: () -> Unit
) {
    Column(
        Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Column {
                Text(
                    if (uiState.editingDestination == null) "Tambah Destinasi Baru" else "Edit Data Destinasi",
                    style = MaterialTheme.typography.titleLarge,
                    color = NusaColors.Ocean
                )
                Text("Lengkapi parameter informasi wisata", style = MaterialTheme.typography.labelSmall, color = NusaColors.OnSurfaceVariant)
            }
            IconButton(onClick = onClose) { Icon(Icons.Default.Close, contentDescription = "Tutup") }
        }
        FormField("Nama Destinasi Wisata", uiState.formName, onNameChange, "Contoh: Kawah Putih Ciwidey")
        FormField("Wilayah / Kota", uiState.formRegion, onRegionChange, "Contoh: Bantul, D.I. Yogyakarta")
        FormField("Kategori", uiState.formCategory, onCategoryChange, "Alam / Budaya / Sejarah")
        FormField("Est. Tiket (IDR)", uiState.formTicket, onTicketChange, "30.000")
        FormField("Jam Operasional", uiState.formHours, onHoursChange, "08:00 - 17:00")
        Box(
            Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).background(NusaColors.SurfaceLow).padding(20.dp),
            contentAlignment = Alignment.Center
        ) {
            Text("Ketuk untuk unggah gambar\nJPG, WebP atau PNG maks. 5MB", style = MaterialTheme.typography.labelSmall,
                color = NusaColors.OnSurfaceVariant)
        }
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            NusaSecondaryButton(text = "Batal", onClick = onClose, modifier = Modifier.weight(1f))
            NusaPrimaryButton(
                text = "Simpan Data",
                onClick = onSave,
                modifier = Modifier.weight(1.5f),
                leadingIcon = { Icon(Icons.Default.Save, contentDescription = null, modifier = Modifier.size(18.dp)) }
            )
        }
    }
}

@Composable
private fun FormField(label: String, value: String, onChange: (String) -> Unit, placeholder: String) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(label, style = MaterialTheme.typography.labelMedium, color = NusaColors.Ocean)
        OutlinedTextField(
            value = value,
            onValueChange = onChange,
            placeholder = { Text(placeholder) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = NusaColors.Card,
                unfocusedContainerColor = NusaColors.Card,
                focusedBorderColor = NusaColors.Teal
            )
        )
    }
}
