package id.nusawander.app.feature.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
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
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.NearMe
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.TravelExplore
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import id.nusawander.app.core.designsystem.CompactDestinationCard
import id.nusawander.app.core.designsystem.FilterPill
import id.nusawander.app.core.designsystem.MainScaffold
import id.nusawander.app.core.designsystem.NusaColors
import id.nusawander.app.core.designsystem.NusaPrimaryButton
import id.nusawander.app.core.designsystem.SectionHeading
import id.nusawander.app.core.navigation.AppDestinations
import id.nusawander.app.data.local.NusaImages
import id.nusawander.app.domain.model.DestinationCategory

@Composable
fun HomeScreen(
    onNavigate: (String) -> Unit,
    onOpenDestination: (String) -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    MainScaffold(currentRoute = AppDestinations.HOME, pageTitle = "Beranda", onNavigate = onNavigate) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .background(NusaColors.Surface)
                .padding(bottom = 24.dp)
        ) {
            HeroSection(
                onExplore = { onNavigate(AppDestinations.CATALOG) },
                onStart = { onNavigate(AppDestinations.PLAN) }
            )

            SearchSection(
                query = uiState.query,
                category = uiState.category,
                onQueryChange = viewModel::onQueryChange,
                onCategorySelected = viewModel::onCategorySelected
            )

            SectionHeading(
                eyebrow = "Kurasi Khusus",
                title = "Destinasi Pilihan",
                actionLabel = "Lihat Semua",
                onAction = { onNavigate(AppDestinations.CATALOG) }
            )
            Spacer(Modifier.height(12.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                uiState.visibleDestinations.forEach { destination ->
                    CompactDestinationCard(
                        destination = destination,
                        onClick = { onOpenDestination(destination.id) }
                    )
                }
            }

            Spacer(Modifier.height(28.dp))
            SmartFlowSection()
            Spacer(Modifier.height(20.dp))
            BudgetPreviewSection(onOpenCalculator = { onNavigate(AppDestinations.RESULT) })
            Spacer(Modifier.height(20.dp))
            AiCalloutSection(onClick = { onNavigate(AppDestinations.CATALOG) })
            Spacer(Modifier.height(28.dp))
            FooterSection()
        }
    }
}

@Composable
private fun HeroSection(onExplore: () -> Unit, onStart: () -> Unit) {
    Box(
        modifier = Modifier
            .padding(horizontal = 16.dp, vertical = 12.dp)
            .fillMaxWidth()
            .height(460.dp)
            .clip(RoundedCornerShape(20.dp))
    ) {
        AsyncImage(
            model = NusaImages.HERO_PADAR,
            contentDescription = "Keindahan Alam Indonesia - Padar Island Flores",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Box(
            Modifier.fillMaxSize().background(
                Brush.verticalGradient(
                    listOf(
                        Color.Black.copy(alpha = 0.15f),
                        Color(0xFF00253E).copy(alpha = 0.75f),
                        Color(0xFF001D32).copy(alpha = 0.96f)
                    )
                )
            )
        )
        Column(
            modifier = Modifier.align(Alignment.BottomStart).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(999.dp))
                    .background(Color.White.copy(alpha = 0.18f))
                    .padding(horizontal = 12.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    Icons.Default.TravelExplore,
                    contentDescription = null,
                    tint = NusaColors.Mint,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(Modifier.width(6.dp))
                Text(
                    "SMART TRAVEL & BUDGET PLANNER",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White,
                    fontWeight = FontWeight.SemiBold
                )
            }
            Text(
                "Jelajahi Keindahan Indonesia, Ciptakan Cerita Perjalananmu.",
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White
            )
            Text(
                "Temukan destinasi wisata menakjubkan, rencanakan perjalanan impian, dan nikmati pengalaman liburan yang tak terlupakan.",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(alpha = 0.9f)
            )
            NusaPrimaryButton(
                text = "Temukan Destinasi",
                onClick = onExplore,
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = { Icon(Icons.Default.Explore, contentDescription = null, modifier = Modifier.size(20.dp)) }
            )
            androidx.compose.material3.OutlinedButton(
                onClick = onStart,
                modifier = Modifier.fillMaxWidth().height(48.dp),
                shape = RoundedCornerShape(12.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color.White.copy(alpha = 0.5f)),
                colors = androidx.compose.material3.ButtonDefaults.outlinedButtonColors(contentColor = Color.White)
            ) {
                Icon(Icons.Default.NearMe, contentDescription = null, modifier = Modifier.size(20.dp))
                Spacer(Modifier.width(8.dp))
                Text("Jelajahi Sekarang", style = MaterialTheme.typography.labelLarge)
            }
        }
    }
}

@Composable
private fun SearchSection(
    query: String,
    category: DestinationCategory,
    onQueryChange: (String) -> Unit,
    onCategorySelected: (DestinationCategory) -> Unit
) {
    Column(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(NusaColors.Card)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        OutlinedTextField(
            value = query,
            onValueChange = onQueryChange,
            placeholder = { Text("Cari destinasi wisata (Borobudur, Malioboro...)") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = NusaColors.Teal) },
            trailingIcon = {
                if (query.isNotEmpty()) {
                    Icon(
                        Icons.Default.Cancel,
                        contentDescription = "Hapus pencarian",
                        modifier = Modifier.clickable { onQueryChange("") }
                    )
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = NusaColors.Teal,
                unfocusedBorderColor = NusaColors.SurfaceContainer,
                focusedContainerColor = NusaColors.SurfaceLow,
                unfocusedContainerColor = NusaColors.SurfaceLow
            ),
            modifier = Modifier.fillMaxWidth()
        )
        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            DestinationCategory.entries.forEach { item ->
                FilterPill(
                    label = item.label,
                    selected = item == category,
                    onClick = { onCategorySelected(item) }
                )
            }
        }
    }
    Spacer(Modifier.height(24.dp))
}

@Composable
private fun SmartFlowSection() {
    Column(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(NusaColors.Card)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("ALUR PINTAR", style = MaterialTheme.typography.labelSmall, color = NusaColors.Teal)
        Text("Rencanakan Liburan Jadi Lebih Mudah", style = MaterialTheme.typography.headlineMedium, color = NusaColors.Ocean)
        Text(
            "Empat langkah sederhana menyusun perjalanan tanpa ribet dan tetap terukur.",
            style = MaterialTheme.typography.bodyMedium,
            color = NusaColors.OnSurfaceVariant
        )
        val steps = listOf(
            "Temukan Destinasi" to "Telusuri ribuan destinasi unik Indonesia yang disesuaikan dengan preferensi minat Anda.",
            "Tentukan Kebutuhan" to "Pilih jumlah hari, gaya liburan (hemat, sedang, santai), serta transportasi yang diinginkan.",
            "Susun Itinerary" to "Atur urutan kunjungan secara efisien dari pagi hingga malam agar waktu liburan optimal.",
            "Periksa Estimasi Anggaran" to "Dapatkan rincian tiket masuk, akomodasi, makan, dan dana darurat secara real-time."
        )
        steps.forEachIndexed { index, (title, description) ->
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .background(NusaColors.SurfaceLow)
                    .padding(12.dp),
                verticalAlignment = Alignment.Top
            ) {
                Box(
                    Modifier.size(40.dp).clip(RoundedCornerShape(999.dp)).background(
                        if (index == 0) NusaColors.Teal else NusaColors.OceanDeep
                    ),
                    contentAlignment = Alignment.Center
                ) {
                    Text("${index + 1}", color = Color.White, style = MaterialTheme.typography.titleLarge)
                }
                Spacer(Modifier.width(12.dp))
                Column {
                    Text(title, style = MaterialTheme.typography.titleMedium, color = NusaColors.Ocean)
                    Text(description, style = MaterialTheme.typography.bodySmall, color = NusaColors.OnSurfaceVariant)
                }
            }
        }
    }
}

@Composable
private fun BudgetPreviewSection(onOpenCalculator: () -> Unit) {
    Column(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(NusaColors.SurfaceLow)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text("SIMULASI FINANSIAL", style = MaterialTheme.typography.labelSmall, color = NusaColors.Teal)
                Text("Anggaran Tetap Terkendali", style = MaterialTheme.typography.headlineMedium, color = NusaColors.Ocean)
                Text(
                    "Pantau biaya secara visual sebelum memulai petualangan.",
                    style = MaterialTheme.typography.bodySmall,
                    color = NusaColors.OnSurfaceVariant
                )
            }
            Icon(
                Icons.Default.AccountBalanceWallet,
                contentDescription = null,
                tint = NusaColors.Teal,
                modifier = Modifier.size(24.dp)
            )
        }
        Column(
            Modifier
                .clip(RoundedCornerShape(16.dp))
                .background(NusaColors.Card)
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Realisasi Anggaran", style = MaterialTheme.typography.labelSmall, color = NusaColors.OnSurfaceVariant)
                Text("72.5% Terpakai", style = MaterialTheme.typography.labelSmall, color = NusaColors.Teal)
            }
            Box(Modifier.fillMaxWidth().height(12.dp).clip(RoundedCornerShape(999.dp)).background(NusaColors.SurfaceContainer)) {
                Box(Modifier.fillMaxWidth(0.725f).fillMaxSize().clip(RoundedCornerShape(999.dp)).background(NusaColors.Teal))
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                BudgetStat("Total Plafon", "Rp2.000.000", NusaColors.Ocean)
                BudgetStat("Estimasi", "Rp1.450.000", NusaColors.Teal)
                BudgetStat("Sisa Aman", "Rp550.000", NusaColors.Forest)
            }
            val breakdown = listOf(
                "Tiket Masuk & Wisata (4 Lokasi)" to "Rp110.000",
                "Akomodasi & Penginapan (2 Malam)" to "Rp750.000",
                "Konsumsi & Kuliner Khas (3 Hari)" to "Rp440.000",
                "Transportasi Lokal & Bensin" to "Rp150.000"
            )
            breakdown.forEach { (label, value) ->
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(label, style = MaterialTheme.typography.bodySmall, color = NusaColors.OnSurface)
                    Text(value, style = MaterialTheme.typography.bodySmall, color = NusaColors.Ocean)
                }
            }
            androidx.compose.material3.TextButton(onClick = onOpenCalculator) {
                Icon(Icons.Default.Calculate, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text("Buka Kalkulator Lengkap")
            }
        }
    }
}

@Composable
private fun RowScope.BudgetStat(label: String, value: String, color: Color) {
    Column(
        Modifier
            .weight(1f)
            .clip(RoundedCornerShape(12.dp))
            .background(NusaColors.SurfaceLow)
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(label, style = MaterialTheme.typography.labelSmall, color = NusaColors.OnSurfaceVariant)
        Text(value, style = MaterialTheme.typography.labelMedium, color = color)
    }
}

@Composable
private fun AiCalloutSection(onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(NusaColors.Ocean)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.clip(RoundedCornerShape(999.dp)).background(Color.White.copy(alpha = 0.15f))
                .padding(horizontal = 10.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = NusaColors.Mint, modifier = Modifier.size(16.dp))
            Spacer(Modifier.width(6.dp))
            Text("ASISTEN AI PENDUKUNG", style = MaterialTheme.typography.labelSmall, color = NusaColors.Mint)
        }
        Text("Belum Menemukan Destinasi yang Cocok?", style = MaterialTheme.typography.headlineSmall, color = Color.White)
        Text(
            "Gunakan asisten cerdas untuk merekomendasikan spot tersembunyi (hidden gems) berdasarkan selera liburan dan bujet pribadi Anda.",
            style = MaterialTheme.typography.bodySmall,
            color = NusaColors.OnOceanContainer
        )
        NusaPrimaryButton(
            text = "Cari Alternatif dengan AI",
            onClick = onClick,
            modifier = Modifier.fillMaxWidth(),
            leadingIcon = { Icon(Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp)) }
        )
    }
}

@Composable
private fun FooterSection() {
    Column(
        Modifier
            .fillMaxWidth()
            .background(NusaColors.SurfaceLow)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("NUSA WANDER", style = MaterialTheme.typography.titleLarge, color = NusaColors.Ocean)
        Text(
            "Platform kurasi perjalanan dan perencana anggaran cerdas untuk eksplorasi kepulauan Nusantara yang otentik.",
            style = MaterialTheme.typography.bodySmall,
            color = NusaColors.OnSurfaceVariant
        )
        Text("© 2025 NUSA WANDER. Hak Cipta Dilindungi Undang-Undang.", style = MaterialTheme.typography.labelSmall)
    }
}
