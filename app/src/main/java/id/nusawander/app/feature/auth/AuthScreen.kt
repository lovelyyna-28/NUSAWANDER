package id.nusawander.app.feature.auth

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
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Mail
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Savings
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import id.nusawander.app.core.designsystem.NusaColors
import id.nusawander.app.core.designsystem.NusaLogoMark
import id.nusawander.app.core.designsystem.NusaPrimaryButton
import id.nusawander.app.data.local.NusaImages

@Composable
fun AuthScreen(
    onBack: () -> Unit,
    onAuthSuccess: () -> Unit,
    onOpenAdmin: () -> Unit,
    viewModel: AuthViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).background(NusaColors.Surface)
            .padding(bottom = 24.dp)
    ) {
        AuthHero(onBack = onBack)
        Column(Modifier.padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            AuthTabs(mode = uiState.mode, onModeChange = viewModel::onModeChange)
            AuthFormCard(
                state = uiState,
                onNameChange = viewModel::onNameChange,
                onEmailChange = viewModel::onEmailChange,
                onPasswordChange = viewModel::onPasswordChange,
                onConfirmationChange = viewModel::onConfirmationChange,
                onToggleVisibility = viewModel::togglePasswordVisibility,
                onRememberMeChange = viewModel::onRememberMeChange,
                onAgreeTermsChange = viewModel::onAgreeTermsChange,
                onSubmit = onAuthSuccess
            )
            GuaranteeCard()
            AdminLinkCard(onOpenAdmin = onOpenAdmin)
            Text(
                "© 2024 NusaWander • Rancang Perjalanan dengan Bahagia",
                style = MaterialTheme.typography.labelSmall,
                color = NusaColors.OnSurfaceVariant,
                modifier = Modifier.align(Alignment.CenterHorizontally).padding(top = 8.dp)
            )
        }
    }
}

@Composable
private fun AuthHero(onBack: () -> Unit) {
    Box(Modifier.fillMaxWidth().height(220.dp)) {
        AsyncImage(
            model = NusaImages.HERO_PADAR,
            contentDescription = "Raja Ampat",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Box(
            Modifier.fillMaxSize().background(
                Brush.verticalGradient(listOf(Color.Black.copy(alpha = 0.3f), NusaColors.Ocean))
            )
        )
        IconButton(onClick = onBack, modifier = Modifier.padding(12.dp)) {
            Icon(Icons.Default.ArrowBack, contentDescription = "Kembali", tint = Color.White)
        }
        Row(
            Modifier.align(Alignment.TopCenter).padding(top = 16.dp).clip(RoundedCornerShape(999.dp))
                .background(Color.White.copy(alpha = 0.15f)).padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            NusaLogoMark(modifier = Modifier.size(24.dp))
            Spacer(Modifier.width(8.dp))
            Text("NUSA WANDER", style = MaterialTheme.typography.labelMedium, color = Color.White, fontWeight = FontWeight.Bold)
        }
        Column(Modifier.align(Alignment.BottomStart).padding(16.dp)) {
            Text("EXPLORE INDONESIA, YOUR WAY", style = MaterialTheme.typography.labelSmall, color = NusaColors.Mint)
            Text("Mulai Petualangan Wisata Cerdas", style = MaterialTheme.typography.headlineMedium, color = Color.White)
        }
    }
}

@Composable
private fun AuthTabs(mode: AuthMode, onModeChange: (AuthMode) -> Unit) {
    Row(
        Modifier.fillMaxWidth().clip(RoundedCornerShape(999.dp))
            .background(NusaColors.SurfaceHighest).padding(4.dp)
    ) {
        AuthMode.entries.forEach { item ->
            val active = item == mode
            Box(
                Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(999.dp))
                    .background(if (active) NusaColors.Card else Color.Transparent)
                    .clickable { onModeChange(item) }
                    .padding(vertical = 12.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    if (item == AuthMode.MASUK) "Masuk" else "Daftar Akun",
                    style = MaterialTheme.typography.labelLarge,
                    color = if (active) NusaColors.Ocean else NusaColors.OnSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun AuthFormCard(
    state: AuthUiState,
    onNameChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onConfirmationChange: (String) -> Unit,
    onToggleVisibility: () -> Unit,
    onRememberMeChange: (Boolean) -> Unit,
    onAgreeTermsChange: (Boolean) -> Unit,
    onSubmit: () -> Unit
) {
    Column(
        Modifier.fillMaxWidth().clip(RoundedCornerShape(20.dp))
            .background(NusaColors.Card).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (state.mode == AuthMode.MASUK) {
            Text("Selamat Datang Kembali!", style = MaterialTheme.typography.headlineMedium, color = NusaColors.Ocean)
            Text("Masuk dan lanjutkan perjalanan impian keliling nusantara.", style = MaterialTheme.typography.bodyMedium, color = NusaColors.OnSurfaceVariant)
        } else {
            Text("Mulai Petualanganmu!", style = MaterialTheme.typography.headlineMedium, color = NusaColors.Ocean)
            Text("Rancang rencana perjalanan cerdas dan kendalikan anggaranmu dengan mudah.", style = MaterialTheme.typography.bodyMedium, color = NusaColors.OnSurfaceVariant)
        }
        if (state.mode == AuthMode.DAFTAR) {
            AuthTextField("Nama Lengkap", state.name, onNameChange, Icons.Default.Person, "Contoh: Raden Satria")
        }
        AuthTextField("Alamat Email", state.email, onEmailChange, Icons.Default.Mail, "nama@nusantara.id")
        PasswordField("Kata Sandi", state.password, onPasswordChange, state.passwordVisible, onToggleVisibility)
        if (state.mode == AuthMode.DAFTAR) {
            PasswordField("Konfirmasi Kata Sandi", state.confirmation, onConfirmationChange, state.passwordVisible, onToggleVisibility)
        }
        if (state.mode == AuthMode.MASUK) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = state.rememberMe,
                    onCheckedChange = onRememberMeChange,
                    colors = CheckboxDefaults.colors(checkedColor = NusaColors.Teal)
                )
                Text("Ingat Saya", style = MaterialTheme.typography.labelMedium, color = NusaColors.OnSurface)
                Spacer(Modifier.weight(1f))
                Text("Lupa Kata Sandi?", style = MaterialTheme.typography.labelMedium, color = NusaColors.Teal)
            }
        } else {
            Row(verticalAlignment = Alignment.Top) {
                Checkbox(
                    checked = state.agreeTerms,
                    onCheckedChange = onAgreeTermsChange,
                    colors = CheckboxDefaults.colors(checkedColor = NusaColors.Teal)
                )
                Text(
                    "Saya setuju dengan Syarat & Ketentuan serta Kebijakan Privasi NusaWander.",
                    style = MaterialTheme.typography.bodySmall,
                    color = NusaColors.OnSurfaceVariant
                )
            }
        }
        NusaPrimaryButton(
            text = if (state.mode == AuthMode.MASUK) "Masuk ke Akun" else "Buat Akun NUSA WANDER",
            onClick = onSubmit,
            modifier = Modifier.fillMaxWidth(),
            leadingIcon = { Icon(Icons.Default.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp)) }
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.height(1.dp).weight(1f).background(NusaColors.OutlineVariant))
            Text("  atau masuk dengan  ", style = MaterialTheme.typography.labelSmall, color = NusaColors.OnSurfaceVariant)
            Box(Modifier.height(1.dp).weight(1f).background(NusaColors.OutlineVariant))
        }
        Row(
            Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp))
                .background(NusaColors.SurfaceLow).padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Box(Modifier.size(20.dp).clip(RoundedCornerShape(4.dp)).background(Color.White),
                contentAlignment = Alignment.Center) {
                Text("G", color = Color(0xFF4285F4), fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.width(10.dp))
            Text("Lanjutkan dengan Google", style = MaterialTheme.typography.labelLarge, color = NusaColors.Ocean)
        }
    }
}

@Composable
private fun AuthTextField(
    label: String,
    value: String,
    onChange: (String) -> Unit,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    placeholder: String
) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(label, style = MaterialTheme.typography.labelMedium, color = NusaColors.Ocean)
        OutlinedTextField(
            value = value,
            onValueChange = onChange,
            placeholder = { Text(placeholder) },
            leadingIcon = { Icon(icon, contentDescription = null) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = NusaColors.SurfaceLow,
                unfocusedContainerColor = NusaColors.SurfaceLow,
                focusedBorderColor = NusaColors.Teal
            )
        )
    }
}

@Composable
private fun PasswordField(
    label: String,
    value: String,
    onChange: (String) -> Unit,
    visible: Boolean,
    onToggleVisibility: () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(label, style = MaterialTheme.typography.labelMedium, color = NusaColors.Ocean)
        OutlinedTextField(
            value = value,
            onValueChange = onChange,
            placeholder = { Text("Masukkan kata sandi") },
            leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null) },
            trailingIcon = {
                IconButton(onClick = onToggleVisibility) {
                    Icon(
                        if (visible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                        contentDescription = "Tampilkan kata sandi"
                    )
                }
            },
            visualTransformation = if (visible) VisualTransformation.None else PasswordVisualTransformation(),
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = NusaColors.SurfaceLow,
                unfocusedContainerColor = NusaColors.SurfaceLow,
                focusedBorderColor = NusaColors.Teal
            )
        )
    }
}

@Composable
private fun GuaranteeCard() {
    Row(
        Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(NusaColors.SurfaceLow).padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(Icons.Default.Savings, contentDescription = null, tint = NusaColors.Teal, modifier = Modifier.size(28.dp))
        Spacer(Modifier.width(12.dp))
        Column {
            Text("Garansi Transparansi", style = MaterialTheme.typography.titleMedium, color = NusaColors.Ocean)
            Text(
                "Estimasi bujet presisi Rupiah (IDR) otomatis & terintegrasi rute antar-pulau.",
                style = MaterialTheme.typography.bodySmall,
                color = NusaColors.OnSurfaceVariant
            )
        }
    }
}

@Composable
private fun AdminLinkCard(onOpenAdmin: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(NusaColors.Mint.copy(alpha = 0.3f))
            .padding(12.dp).clickable(onClick = onOpenAdmin),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(Icons.Default.Shield, contentDescription = null, tint = NusaColors.Ocean)
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text("Ingin mengelola data wisata nusantara?", style = MaterialTheme.typography.labelMedium, color = NusaColors.Ocean)
            Text("Masuk melalui Portal Admin", style = MaterialTheme.typography.labelSmall, color = NusaColors.Teal)
        }
        Icon(Icons.Default.Explore, contentDescription = null, tint = NusaColors.Teal)
    }
}
