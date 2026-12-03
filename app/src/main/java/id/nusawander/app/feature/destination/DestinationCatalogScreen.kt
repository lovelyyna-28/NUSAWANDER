package id.nusawander.app.feature.destination

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ExperimentalLayoutApi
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
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import id.nusawander.app.core.designsystem.FilterPill
import id.nusawander.app.core.designsystem.LargeDestinationCard
import id.nusawander.app.core.designsystem.MainScaffold
import id.nusawander.app.core.designsystem.NusaColors
import id.nusawander.app.core.designsystem.NusaPrimaryButton
import id.nusawander.app.core.designsystem.NusaSecondaryButton
import id.nusawander.app.core.navigation.AppDestinations
import id.nusawander.app.domain.model.DestinationCategory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DestinationCatalogScreen(
    onNavigate: (String) -> Unit,
    onOpenDestination: (String) -> Unit,
    viewModel: DestinationCatalogViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    MainScaffold(currentRoute = AppDestinations.CATALOG, pageTitle = "Destinasi", onNavigate = onNavigate) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .background(NusaColors.Surface)
                .padding(bottom = 24.dp)
        ) {
            EditorialHeader()
            SearchAndFilterBar(
                query = uiState.query,
                onQueryChange = viewModel::onQueryChange,
                onOpenFilter = { viewModel.onFilterSheetVisibilityChange(true) }
            )
            Spacer(Modifier.height(16.dp))
            CategoryPills(
                selected = uiState.category,
                onSelected = viewModel::onCategorySelected
            )
            Spacer(Modifier.height(20.dp))

            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Destinasi Pilihan", style = MaterialTheme.typography.titleMedium, color = NusaColors.Ocean)
                    Spacer(Modifier.width(8.dp))
                    Text(
                        "6 Tempat Teratas",
                        style = MaterialTheme.typography.labelSmall,
                        color = NusaColors.Teal,
                        modifier = Modifier
                            .clip(RoundedCornerShape(999.dp))
                            .background(NusaColors.Mint.copy(alpha = 0.4f))
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
                Text("Urutkan ⇅", style = MaterialTheme.typography.labelSmall, color = NusaColors.Teal)
            }
            Spacer(Modifier.height(12.dp))
            uiState.destinations.forEach { destination ->
                LargeDestinationCard(
                    destination = destination,
                    onClick = { onOpenDestination(destination.id) },
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
            }

            Spacer(Modifier.height(16.dp))
            AiDiscoveryPanel(
                prompt = uiState.aiPrompt,
                onPromptChange = viewModel::onAiPromptChange,
                onSearch = viewModel::searchWithAi,
                resultVisible = uiState.aiResultVisible
            )
        }
    }

    if (uiState.showFilterSheet) {
        ModalBottomSheet(
            onDismissRequest = { viewModel.onFilterSheetVisibilityChange(false) },
            sheetState = sheetState,
            containerColor = NusaColors.Surface
        ) {
            FilterSheetContent(
                selectedRegion = uiState.selectedRegion,
                selectedPriceRange = uiState.selectedPriceRange,
                preferences = uiState.preferences,
                onRegionSelected = viewModel::onRegionSelected,
                onPriceRangeSelected = viewModel::onPriceRangeSelected,
                onPreferenceToggled = viewModel::onPreferenceToggled,
                onReset = viewModel::resetFilters,
                onApply = { viewModel.onFilterSheetVisibilityChange(false) },
                onClose = { viewModel.onFilterSheetVisibilityChange(false) }
            )
        }
    }
}

@Composable
private fun EditorialHeader() {
    Column(Modifier.padding(horizontal = 16.dp).padding(top = 16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(
            modifier = Modifier.clip(RoundedCornerShape(999.dp)).background(NusaColors.Mint.copy(alpha = 0.6f))
                .padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = NusaColors.Teal, modifier = Modifier.size(15.dp))
            Spacer(Modifier.width(6.dp))
            Text("KATALOG WISATA NUSANTARA", style = MaterialTheme.typography.labelSmall, color = NusaColors.Ocean)
        }
        Text("Temukan Destinasi Impianmu", style = MaterialTheme.typography.displayMedium, color = NusaColors.Ocean)
        Text(
            "Jelajahi berbagai tempat menarik dan temukan pengalaman baru di setiap sudut perjalanan nusantara yang memikat.",
            style = MaterialTheme.typography.bodyMedium,
            color = NusaColors.OnSurfaceVariant
        )
    }
}

@Composable
private fun SearchAndFilterBar(
    query: String,
    onQueryChange: (String) -> Unit,
    onOpenFilter: () -> Unit
) {
    Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        OutlinedTextField(
            value = query,
            onValueChange = onQueryChange,
            placeholder = { Text("Cari nama destinasi atau wilayah...") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = NusaColors.Card,
                unfocusedContainerColor = NusaColors.Card,
                focusedBorderColor = NusaColors.Teal
            ),
            modifier = Modifier.weight(1f).height(56.dp)
        )
        IconButton(
            onClick = onOpenFilter,
            modifier = Modifier
                .size(56.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(NusaColors.Ocean)
        ) {
            Icon(Icons.Default.Tune, contentDescription = "Filter Pencarian", tint = Color.White)
        }
    }
}

@Composable
private fun CategoryPills(selected: DestinationCategory, onSelected: (DestinationCategory) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        DestinationCategory.entries.forEach { category ->
            FilterPill(
                label = category.label,
                selected = category == selected,
                onClick = { onSelected(category) },
                count = when (category) {
                    DestinationCategory.ALAM -> "12"
                    DestinationCategory.BUDAYA -> "8"
                    DestinationCategory.SEJARAH -> "9"
                    DestinationCategory.KULINER -> "14"
                    else -> null
                }
            )
        }
    }
}

@Composable
private fun AiDiscoveryPanel(
    prompt: String,
    onPromptChange: (String) -> Unit,
    onSearch: () -> Unit,
    resultVisible: Boolean
) {
    Column(
        Modifier
            .padding(horizontal = 16.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(NusaColors.SurfaceContainer)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier.size(40.dp).clip(RoundedCornerShape(12.dp)).background(NusaColors.Ocean),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = Color.White)
            }
            Spacer(Modifier.width(12.dp))
            Column {
                Text("PENCARIAN CERDAS AI", style = MaterialTheme.typography.labelSmall, color = NusaColors.Teal)
                Text("Belum Menemukan yang Kamu Cari?", style = MaterialTheme.typography.headlineSmall, color = NusaColors.Ocean)
            }
        }
        Text(
            "Gunakan bantuan AI cerdas kami untuk menemukan alternatif destinasi unik dari sumber kurasi eksternal terpercaya di internet.",
            style = MaterialTheme.typography.bodyMedium,
            color = NusaColors.OnSurfaceVariant
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(
                value = prompt,
                onValueChange = onPromptChange,
                placeholder = { Text("Cth: Air terjun tenang dekat lereng gunung...") },
                singleLine = true,
                modifier = Modifier.weight(1f).height(48.dp),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = NusaColors.Card,
                    unfocusedContainerColor = NusaColors.Card
                )
            )
            NusaPrimaryButton(text = "Cari AI", onClick = onSearch, leadingIcon = {
                Icon(Icons.Default.Bolt, contentDescription = null, modifier = Modifier.size(16.dp))
            })
        }
        if (resultVisible) {
            Column(
                Modifier.clip(RoundedCornerShape(12.dp)).background(NusaColors.Card).padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    "REKOMENDASI EKSTERNAL — PERLU DIVERIFIKASI",
                    style = MaterialTheme.typography.labelSmall,
                    color = NusaColors.Error
                )
                Text("Curug Gomblang & Bukit Agaran", style = MaterialTheme.typography.titleMedium, color = NusaColors.Ocean)
                Text(
                    "Alternatif wisata alam air terjun asri di kaki Gunung Slamet, sering direkomendasikan wisatawan untuk ketenangan dan foto estetik.",
                    style = MaterialTheme.typography.bodySmall,
                    color = NusaColors.OnSurfaceVariant
                )
                Text("Banyumas", style = MaterialTheme.typography.labelSmall, color = NusaColors.OnSurfaceVariant)
            }
        }
    }
}

@Composable
private fun FilterSheetContent(
    selectedRegion: String,
    selectedPriceRange: String,
    preferences: Set<String>,
    onRegionSelected: (String) -> Unit,
    onPriceRangeSelected: (String) -> Unit,
    onPreferenceToggled: (String) -> Unit,
    onReset: () -> Unit,
    onApply: () -> Unit,
    onClose: () -> Unit
) {
    Column(
        Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Box(Modifier.align(Alignment.CenterHorizontally).size(width = 48.dp, height = 5.dp)
            .clip(RoundedCornerShape(999.dp)).background(NusaColors.OutlineVariant))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Column {
                Text("Filter Destinasi", style = MaterialTheme.typography.titleLarge, color = NusaColors.Ocean)
                Text("Sesuaikan kriteria jelajah Anda", style = MaterialTheme.typography.labelSmall, color = NusaColors.OnSurfaceVariant)
            }
            IconButton(onClick = onClose) { Icon(Icons.Default.Close, contentDescription = "Tutup") }
        }
        FilterGroup(title = "Wilayah") {
            listOf("Yogyakarta", "Bali", "Banyumas", "Bandung").forEach {
                FilterPill(label = it, selected = it == selectedRegion, onClick = { onRegionSelected(it) })
            }
        }
        FilterGroup(title = "Kisaran Harga Tiket") {
            listOf("Gratis", "< Rp25.000", "Rp25.000 – Rp50.000", "Rp50.000 – Rp100.000", "> Rp100.000").forEach {
                FilterPill(label = it, selected = it == selectedPriceRange, onClick = { onPriceRangeSelected(it) })
            }
        }
        FilterGroup(title = "Preferensi Kunjungan") {
            listOf("Wisata Alam", "Wisata Keluarga", "Wisata Sejarah", "Wisata Kuliner").forEach { preference ->
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(NusaColors.Card)
                        .clickable { onPreferenceToggled(preference) }
                        .padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = preference in preferences,
                        onCheckedChange = { onPreferenceToggled(preference) },
                        colors = CheckboxDefaults.colors(checkedColor = NusaColors.Teal)
                    )
                    Text(preference, style = MaterialTheme.typography.labelSmall, color = NusaColors.Ocean)
                }
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            NusaSecondaryButton(text = "Reset", onClick = onReset, modifier = Modifier.weight(1f))
            NusaPrimaryButton(text = "Terapkan Filter", onClick = onApply, modifier = Modifier.weight(1.5f))
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun FilterGroup(title: String, content: @Composable () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(title, style = MaterialTheme.typography.labelMedium, color = NusaColors.Ocean, fontWeight = FontWeight.SemiBold)
        androidx.compose.foundation.layout.FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) { content() }
    }
}
