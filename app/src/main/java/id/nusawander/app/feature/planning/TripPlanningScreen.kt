package id.nusawander.app.feature.planning

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.FactCheck
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Hotel
import androidx.compose.material.icons.filled.Interests
import androidx.compose.material.icons.filled.LocalCafe
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.TempleBuddhist
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import id.nusawander.app.core.designsystem.FilterPill
import id.nusawander.app.core.designsystem.MainScaffold
import id.nusawander.app.core.designsystem.NusaColors
import id.nusawander.app.core.designsystem.NusaPrimaryButton
import id.nusawander.app.core.designsystem.NusaSecondaryButton
import id.nusawander.app.core.navigation.AppDestinations
import id.nusawander.app.core.util.formatNumber
import id.nusawander.app.core.util.formatRupiah

@Composable
fun TripPlanningScreen(
    onNavigate: (String) -> Unit,
    onPlanCreated: () -> Unit,
    viewModel: TripPlanningViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(uiState.planCreated) {
        if (uiState.planCreated) {
            onPlanCreated()
            viewModel.consumeNavigationEvent()
        }
    }

    MainScaffold(currentRoute = AppDestinations.PLAN, pageTitle = "Rencanakan", onNavigate = onNavigate) { padding ->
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
            ProgressCard()
            Spacer(Modifier.height(16.dp))

            FormSectionCard(
                icon = Icons.Default.Map,
                iconBackground = NusaColors.OceanDeep,
                title = "Informasi Utama Perjalanan",
                subtitle = "Detail dasar rute dan rombongan Anda"
            ) {
                LabeledField("Nama Perjalanan") {
                    OutlinedTextField(
                        value = uiState.tripName,
                        onValueChange = viewModel::onTripNameChange,
                        leadingIcon = { Icon(Icons.Default.EditNote, contentDescription = null) },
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
                LabeledField("Wilayah Tujuan") {
                    val regions = listOf(
                        Triple("borobudur", "Yogyakarta", "DIY & Sekitarnya"),
                        Triple("bali", "Bali", "Pulau Dewata"),
                        Triple("baturraden", "Banyumas", "Baturraden & Serayu"),
                        Triple("bandung", "Bandung", "Priangan Highland")
                    )
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        regions.chunked(2).forEach { row ->
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                row.forEach { (id, main, sub) ->
                                    RegionCard(
                                        main = main,
                                        sub = sub,
                                        selected = uiState.destinationId == id,
                                        onClick = { viewModel.onDestinationSelected(id) },
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                            }
                        }
                    }
                }
                LabeledField("Tanggal Mulai Perjalanan") {
                    OutlinedTextField(
                        value = uiState.startDate,
                        onValueChange = viewModel::onStartDateChange,
                        leadingIcon = { Icon(Icons.Default.CalendarToday, contentDescription = null) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = NusaColors.Card,
                            unfocusedContainerColor = NusaColors.Card
                        )
                    )
                }
                LabeledField("Durasi Perjalanan (Disarankan 3-4 Hari)") {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf(1, 2, 3, 4).forEach { day ->
                            FilterPill(
                                label = if (day == 4) "4+ Hari" else "$day Hari",
                                selected = uiState.days == day,
                                onClick = { viewModel.onDaysChange(day) }
                            )
                        }
                    }
                }
                LabeledField("Jumlah Peserta (Dewasa / Rombongan)") {
                    Row(
                        Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp))
                            .background(NusaColors.SurfaceLow).padding(8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        StepperButton(Icons.Default.Remove) { viewModel.onTravelersChange(uiState.travelers - 1) }
                        Text("${uiState.travelers} Peserta", style = MaterialTheme.typography.titleMedium, color = NusaColors.Ocean)
                        StepperButton(Icons.Default.Add) { viewModel.onTravelersChange(uiState.travelers + 1) }
                    }
                }
            }

            Spacer(Modifier.height(16.dp))
            FormSectionCard(
                icon = Icons.Default.Payments,
                iconBackground = NusaColors.Teal,
                title = "Informasi Anggaran",
                subtitle = "Berapa Anggaran Perjalananmu? Estimasi pagu total untuk semua peserta"
            ) {
                LabeledField("Total Alokasi Anggaran") {
                    Row(
                        Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp))
                            .background(NusaColors.Card).padding(horizontal = 12.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Rp", style = MaterialTheme.typography.titleMedium, color = NusaColors.Ocean)
                        Spacer(Modifier.width(12.dp))
                        androidx.compose.material3.TextField(
                            value = formatNumber(uiState.budget),
                            onValueChange = { value ->
                                val digits = value.filter { it.isDigit() }.toIntOrNull() ?: 0
                                viewModel.onBudgetChange(digits)
                            },
                            singleLine = true,
                            colors = androidx.compose.material3.TextFieldDefaults.colors(
                                focusedContainerColor = Color.Transparent,
                                unfocusedContainerColor = Color.Transparent,
                                focusedIndicatorColor = Color.Transparent,
                                unfocusedIndicatorColor = Color.Transparent
                            ),
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
                Slider(
                    value = uiState.budget.toFloat(),
                    onValueChange = { viewModel.onBudgetChange(it.toInt()) },
                    valueRange = 500_000f..8_000_000f,
                    steps = 30,
                    colors = SliderDefaults.colors(
                        thumbColor = NusaColors.Teal,
                        activeTrackColor = NusaColors.Teal
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Hemat (Rp750rb)", style = MaterialTheme.typography.labelSmall, color = NusaColors.OnSurfaceVariant)
                    Text("Sedang-Nyaman", style = MaterialTheme.typography.labelSmall, color = NusaColors.OnSurfaceVariant)
                    Text("Sultan (>Rp5jt)", style = MaterialTheme.typography.labelSmall, color = NusaColors.OnSurfaceVariant)
                }
                val perPersonPerDay = uiState.budget / (uiState.travelers * uiState.days).coerceAtLeast(1)
                Text(
                    "Rata-rata pengeluaran: ${formatRupiah(perPersonPerDay)} / orang / hari",
                    style = MaterialTheme.typography.bodySmall,
                    color = NusaColors.SageDark,
                    modifier = Modifier.clip(RoundedCornerShape(10.dp))
                        .background(NusaColors.Sage.copy(alpha = 0.25f)).padding(10.dp).fillMaxWidth()
                )
            }

            Spacer(Modifier.height(16.dp))
            FormSectionCard(
                icon = Icons.Default.Interests,
                iconBackground = NusaColors.ForestContainer,
                title = "Preferensi Wisata",
                subtitle = "Pilih tema aktivitas favoritmu (${uiState.interests.size} Terpilih)"
            ) {
                val interests = listOf(
                    Triple("Alam", "Pantai, Goa, & Bukit", Icons.Default.LocationOn),
                    Triple("Budaya", "Kraton & Seni Tradisi", Icons.Default.TempleBuddhist),
                    Triple("Sejarah", "Candi & Bangunan Kuno", Icons.Default.AccountBalance),
                    Triple("Kuliner", "Gudeg, Kopi Joss, Bakpia", Icons.Default.LocalCafe)
                )
                interests.chunked(2).forEach { row ->
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        row.forEach { (name, description, icon) ->
                            InterestCard(
                                title = name,
                                description = description,
                                icon = icon,
                                selected = name in uiState.interests,
                                onClick = { viewModel.onInterestToggled(name) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(16.dp))
            FormSectionCard(
                icon = Icons.Default.Tune,
                iconBackground = NusaColors.Ocean,
                title = "Prioritas Pengeluaran",
                subtitle = "Sistem mengoptimalkan alokasi per kategori"
            ) {
                PriorityRow(
                    icon = Icons.Default.Hotel,
                    label = "Penginapan — 35% Porsi",
                    options = listOf("Hemat", "Menengah", "Premium"),
                    selected = uiState.lodgingPriority,
                    onSelected = viewModel::onLodgingPriorityChange
                )
                PriorityRow(
                    icon = Icons.Default.Restaurant,
                    label = "Kuliner — 30% Porsi",
                    options = listOf("Hemat", "Menengah", "Mewah"),
                    selected = uiState.foodPriority,
                    onSelected = viewModel::onFoodPriorityChange
                )
                PriorityRow(
                    icon = Icons.Default.Map,
                    label = "Transportasi — 25% Porsi",
                    options = listOf("Umum/Hemat", "Rental Mobil", "Pribadi"),
                    selected = uiState.transportPriority,
                    onSelected = viewModel::onTransportPriorityChange
                )
            }

            Spacer(Modifier.height(16.dp))
            Box(
                Modifier.fillMaxWidth().height(112.dp).clip(RoundedCornerShape(16.dp))
                    .background(NusaColors.OceanDeep),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Rekomendasi Rute Yogyakarta Siap Diramu", style = MaterialTheme.typography.titleLarge, color = Color.White)
                    Text("Teruji 1.420+ Wisatawan • Toleransi Budget 98% Akurat", style = MaterialTheme.typography.labelSmall, color = NusaColors.Mint)
                }
            }

            Spacer(Modifier.height(16.dp))
            SummaryCard(uiState)
            Spacer(Modifier.height(16.dp))

            if (uiState.isGenerating) {
                NusaPrimaryButton(
                    text = "Menyusun Itinerary Terbaik...",
                    onClick = {},
                    enabled = false,
                    modifier = Modifier.fillMaxWidth()
                )
            } else {
                NusaPrimaryButton(
                    text = "Buat Itinerary Saya",
                    onClick = viewModel::createItinerary,
                    modifier = Modifier.fillMaxWidth(),
                    leadingIcon = { Icon(Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp)) }
                )
            }
            Spacer(Modifier.height(8.dp))
            NusaSecondaryButton(text = "Kembali", onClick = { onNavigate(AppDestinations.HOME) }, modifier = Modifier.fillMaxWidth())
        }
    }
}

@Composable
private fun IntroSection() {
    Column(Modifier.padding(horizontal = 16.dp).padding(top = 16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(
            Modifier.clip(RoundedCornerShape(999.dp)).background(NusaColors.Mint.copy(alpha = 0.5f))
                .padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = NusaColors.Teal, modifier = Modifier.size(16.dp))
            Spacer(Modifier.width(6.dp))
            Text("SMART ITINERARY ASSISTANT", style = MaterialTheme.typography.labelSmall, color = NusaColors.OnSurfaceVariant)
        }
        Text("Rencanakan Perjalananmu", style = MaterialTheme.typography.displayMedium, color = NusaColors.Ocean)
        Text(
            "Ceritakan perjalanan yang kamu inginkan, dan kami akan membantu menyusun rencana yang sesuai dengan kebutuhan serta anggaranmu.",
            style = MaterialTheme.typography.bodyMedium,
            color = NusaColors.OnSurfaceVariant
        )
    }
}

@Composable
private fun ProgressCard() {
    Column(
        Modifier.padding(horizontal = 16.dp).fillMaxWidth().clip(RoundedCornerShape(16.dp))
            .background(NusaColors.Card).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            listOf("1" to "Informasi", "2" to "Anggaran", "3" to "Preferensi").forEach { (number, label) ->
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(Modifier.size(36.dp).clip(RoundedCornerShape(999.dp)).background(NusaColors.Teal),
                        contentAlignment = Alignment.Center) {
                        Text(number, color = Color.White, style = MaterialTheme.typography.labelLarge)
                    }
                    Text(label, style = MaterialTheme.typography.labelSmall, color = NusaColors.Ocean)
                }
            }
        }
        Box(Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(999.dp)).background(NusaColors.SurfaceContainer)) {
            Box(Modifier.fillMaxSize().clip(RoundedCornerShape(999.dp)).background(NusaColors.Teal))
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Tahap Finalisasi Preferensi", style = MaterialTheme.typography.labelSmall, color = NusaColors.OnSurfaceVariant)
            Text("100% Lengkap", style = MaterialTheme.typography.labelSmall, color = NusaColors.Teal)
        }
    }
}

@Composable
private fun FormSectionCard(
    icon: ImageVector,
    iconBackground: Color,
    title: String,
    subtitle: String,
    content: @Composable () -> Unit
) {
    Column(
        Modifier.padding(horizontal = 16.dp).fillMaxWidth().clip(RoundedCornerShape(16.dp))
            .background(NusaColors.Card).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(40.dp).clip(RoundedCornerShape(12.dp)).background(iconBackground),
                contentAlignment = Alignment.Center) {
                Icon(icon, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
            }
            Spacer(Modifier.width(12.dp))
            Column {
                Text(title, style = MaterialTheme.typography.titleMedium, color = NusaColors.Ocean)
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = NusaColors.OnSurfaceVariant)
            }
        }
        content()
    }
}

@Composable
private fun LabeledField(label: String, content: @Composable () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(label, style = MaterialTheme.typography.labelMedium, color = NusaColors.Ocean, fontWeight = FontWeight.SemiBold)
        content()
    }
}

@Composable
private fun RegionCard(main: String, sub: String, selected: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier.clip(RoundedCornerShape(12.dp))
            .background(if (selected) NusaColors.Teal else NusaColors.SurfaceLow)
            .clickable(onClick = onClick).padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Icon(Icons.Default.LocationOn, contentDescription = null, tint = if (selected) Color.White else NusaColors.Ocean)
        Text(main, style = MaterialTheme.typography.labelMedium, color = if (selected) Color.White else NusaColors.Ocean)
        Text(sub, style = MaterialTheme.typography.labelSmall, color = if (selected) Color.White else NusaColors.OnSurfaceVariant)
    }
}

@Composable
private fun StepperButton(icon: ImageVector, onClick: () -> Unit) {
    Box(
        Modifier.size(36.dp).clip(RoundedCornerShape(10.dp)).background(NusaColors.Card)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Icon(icon, contentDescription = null, tint = NusaColors.Ocean)
    }
}

@Composable
private fun InterestCard(
    title: String,
    description: String,
    icon: ImageVector,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier.clip(RoundedCornerShape(12.dp))
            .background(if (selected) NusaColors.Mint.copy(alpha = 0.4f) else NusaColors.SurfaceLow)
            .clickable(onClick = onClick).padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Icon(
            if (selected) Icons.Default.CheckCircle else Icons.Default.RadioButtonUnchecked,
            contentDescription = null,
            tint = if (selected) NusaColors.Teal else NusaColors.Outline,
            modifier = Modifier.size(20.dp)
        )
        Icon(icon, contentDescription = null, tint = NusaColors.Ocean, modifier = Modifier.size(20.dp))
        Text(title, style = MaterialTheme.typography.labelMedium, color = NusaColors.Ocean)
        Text(description, style = MaterialTheme.typography.labelSmall, color = NusaColors.OnSurfaceVariant)
    }
}

@Composable
private fun PriorityRow(
    icon: ImageVector,
    label: String,
    options: List<String>,
    selected: String,
    onSelected: (String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = null, tint = NusaColors.Ocean, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(6.dp))
            Text(label, style = MaterialTheme.typography.labelMedium, color = NusaColors.Ocean)
        }
        Row(
            Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(NusaColors.SurfaceLow).padding(4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            options.forEach { option ->
                Box(
                    Modifier.weight(1f).clip(RoundedCornerShape(8.dp))
                        .background(if (option == selected) NusaColors.Teal else Color.Transparent)
                        .clickable { onSelected(option) }
                        .padding(vertical = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        option,
                        style = MaterialTheme.typography.labelSmall,
                        color = if (option == selected) Color.White else NusaColors.OnSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
private fun SummaryCard(uiState: PlanningUiState) {
    Column(
        Modifier.padding(horizontal = 16.dp).fillMaxWidth().clip(RoundedCornerShape(16.dp))
            .background(NusaColors.Ocean).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.FactCheck, contentDescription = null, tint = Color.White)
            Spacer(Modifier.width(8.dp))
            Text("RINGKASAN KONFIGURASI", style = MaterialTheme.typography.labelSmall, color = Color.White)
            Spacer(Modifier.weight(1f))
            ChipSmall("Smart Match")
        }
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            SummaryItem("Destinasi", if (uiState.destinationId == "borobudur") "Yogyakarta" else "Banyumas", Modifier.weight(1f))
            SummaryItem("Durasi", "${uiState.days} Hari", Modifier.weight(1f))
        }
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            SummaryItem("Peserta", "${uiState.travelers} Orang", Modifier.weight(1f))
            SummaryItem("Plafon Anggaran", formatRupiah(uiState.budget), Modifier.weight(1f), highlight = true)
        }
    }
}

@Composable
private fun ChipSmall(text: String) {
    Text(
        text,
        style = MaterialTheme.typography.labelSmall,
        color = NusaColors.Mint,
        modifier = Modifier.clip(RoundedCornerShape(999.dp)).background(NusaColors.Teal.copy(alpha = 0.2f))
            .padding(horizontal = 8.dp, vertical = 4.dp)
    )
}

@Composable
private fun SummaryItem(label: String, value: String, modifier: Modifier = Modifier, highlight: Boolean = false) {
    Column(modifier) {
        Text(label, style = MaterialTheme.typography.labelSmall, color = Color.White.copy(alpha = 0.7f))
        Text(
            value,
            style = MaterialTheme.typography.titleMedium,
            color = if (highlight) NusaColors.Mint else Color.White
        )
    }
}
