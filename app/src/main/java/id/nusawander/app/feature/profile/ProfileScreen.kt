package id.nusawander.app.feature.profile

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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Help
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import id.nusawander.app.core.designsystem.MainScaffold
import id.nusawander.app.core.designsystem.NusaColors
import id.nusawander.app.core.designsystem.NusaSecondaryButton
import id.nusawander.app.core.navigation.AppDestinations

@Composable
fun ProfileScreen(
    onNavigate: (String) -> Unit,
    onOpenAuth: () -> Unit
) {
    MainScaffold(currentRoute = AppDestinations.ACCOUNT, pageTitle = "Akun", onNavigate = onNavigate) { padding ->
        Column(
            Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .background(NusaColors.Surface)
                .padding(bottom = 24.dp)
        ) {
            ProfileCard(onOpenAuth)
            Spacer(Modifier.height(16.dp))
            StatsRow()
            Spacer(Modifier.height(16.dp))
            MenuSection(onNavigate, onOpenAuth)
        }
    }
}

@Composable
private fun ProfileCard(onOpenAuth: () -> Unit) {
    Column(
        Modifier.padding(16.dp).fillMaxWidth().clip(RoundedCornerShape(20.dp))
            .background(NusaColors.Ocean).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier.size(64.dp).clip(CircleShape).background(NusaColors.Mint),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Person, contentDescription = null, tint = NusaColors.Ocean, modifier = Modifier.size(34.dp))
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text("Riana Danuputri", style = MaterialTheme.typography.headlineSmall, color = Color.White)
                Text("riana@nusantara.id", style = MaterialTheme.typography.bodySmall, color = NusaColors.OnOceanContainer)
                Text("Penjelajah Nusantara", style = MaterialTheme.typography.labelSmall, color = NusaColors.Mint)
            }
        }
        NusaSecondaryButton(text = "Kelola Akun / Masuk", onClick = onOpenAuth, modifier = Modifier.fillMaxWidth())
    }
}

@Composable
private fun StatsRow() {
    Row(Modifier.padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        ProfileStat("2", "Itinerary", Modifier.weight(1f))
        ProfileStat("6", "Destinasi", Modifier.weight(1f))
        ProfileStat("12", "Foto", Modifier.weight(1f))
    }
}

@Composable
private fun ProfileStat(value: String, label: String, modifier: Modifier = Modifier) {
    Column(
        modifier.clip(RoundedCornerShape(14.dp)).background(NusaColors.Card).padding(14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(value, style = MaterialTheme.typography.headlineMedium, color = NusaColors.Ocean, fontWeight = FontWeight.SemiBold)
        Text(label, style = MaterialTheme.typography.labelSmall, color = NusaColors.OnSurfaceVariant)
    }
}

@Composable
private fun MenuSection(onNavigate: (String) -> Unit, onOpenAuth: () -> Unit) {
    Column(Modifier.padding(horizontal = 16.dp).clip(RoundedCornerShape(16.dp)).background(NusaColors.Card)) {
        MenuItem(Icons.Default.LocationOn, "Itinerary Saya") { onNavigate(AppDestinations.ITINERARY) }
        MenuItem(Icons.Default.Favorite, "Destinasi Tersimpan") { onNavigate(AppDestinations.CATALOG) }
        MenuItem(Icons.Default.Settings, "Pengaturan Aplikasi") {}
        MenuItem(Icons.Default.Help, "Pusat Bantuan") {}
        MenuItem(Icons.Default.Shield, "Portal Admin Pengelola") { onNavigate(AppDestinations.ADMIN) }
        MenuItem(Icons.Default.Logout, "Masuk / Daftar Akun", onOpenAuth)
    }
}

@Composable
private fun MenuItem(icon: ImageVector, label: String, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().clickable(onClick = onClick).padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = NusaColors.Teal, modifier = Modifier.size(20.dp))
        Spacer(Modifier.width(12.dp))
        Text(label, style = MaterialTheme.typography.titleMedium, color = NusaColors.Ocean, modifier = Modifier.weight(1f))
        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = NusaColors.Outline)
    }
}
