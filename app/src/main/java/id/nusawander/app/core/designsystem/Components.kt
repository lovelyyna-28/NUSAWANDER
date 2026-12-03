package id.nusawander.app.core.designsystem

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.systemBars
import coil.compose.AsyncImage
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import id.nusawander.app.core.navigation.AppDestinations
import id.nusawander.app.core.util.formatRupiah
import id.nusawander.app.domain.model.Destination

/* ---------------------------------- Shell ---------------------------------- */

@Composable
fun NusaLogoMark(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.size(32.dp).clip(CircleShape).background(NusaColors.Ocean),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = Icons.Default.Explore,
            contentDescription = null,
            tint = NusaColors.Mint,
            modifier = Modifier.size(18.dp)
        )
    }
}

@Composable
fun NusaTopBar(
    pageTitle: String,
    modifier: Modifier = Modifier,
    showBack: Boolean = false,
    onBack: () -> Unit = {},
    onNotifications: () -> Unit = {},
    onProfile: () -> Unit = {}
) {
    Surface(
        color = NusaColors.Card.copy(alpha = 0.94f),
        shadowElevation = 1.dp,
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp + WindowInsets.systemBars.asPaddingValues().calculateTopPadding())
                .padding(top = WindowInsets.systemBars.asPaddingValues().calculateTopPadding())
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (showBack) {
                IconButton(onClick = onBack) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Kembali", tint = NusaColors.Ocean)
                }
            }
            NusaLogoMark()
            Spacer(Modifier.width(10.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "NUSA WANDER",
                    style = MaterialTheme.typography.titleMedium,
                    color = NusaColors.Ocean
                )
                Text(
                    text = pageTitle,
                    style = MaterialTheme.typography.labelSmall,
                    color = NusaColors.OnSurfaceVariant
                )
            }
            IconButton(onClick = onNotifications) {
                Box {
                    Icon(
                        Icons.Default.Notifications,
                        contentDescription = "Notifikasi",
                        tint = NusaColors.Ocean
                    )
                    Box(
                        Modifier
                            .size(8.dp)
                            .align(Alignment.TopEnd)
                            .offset(x = (-2).dp, y = 2.dp)
                            .clip(CircleShape)
                            .background(NusaColors.Error)
                    )
                }
            }
            IconButton(onClick = onProfile) {
                Box(
                    Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(NusaColors.SurfaceContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Person, contentDescription = "Profil", tint = NusaColors.Ocean)
                }
            }
        }
    }
}

@Composable
fun NusaBottomBar(
    currentRoute: String,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier.fillMaxWidth().height(80.dp)) {
        NavigationBar(
            containerColor = NusaColors.Card,
            tonalElevation = 0.dp,
            windowInsets = WindowInsets(0, 0, 0, 0),
            modifier = Modifier.fillMaxSize()
        ) {
            NavigationBarItem(
                selected = currentRoute == AppDestinations.HOME,
                onClick = { onNavigate(AppDestinations.HOME) },
                icon = { Icon(Icons.Default.Home, contentDescription = null) },
                label = { Text("Beranda") },
                colors = nusaNavItemColors()
            )
            NavigationBarItem(
                selected = currentRoute == AppDestinations.CATALOG,
                onClick = { onNavigate(AppDestinations.CATALOG) },
                icon = { Icon(Icons.Default.Explore, contentDescription = null) },
                label = { Text("Destinasi") },
                colors = nusaNavItemColors()
            )
            NavigationBarItem(
                selected = currentRoute == AppDestinations.PLAN,
                onClick = { onNavigate(AppDestinations.PLAN) },
                icon = { Spacer(Modifier.size(48.dp)) },
                label = null,
                colors = nusaNavItemColors()
            )
            NavigationBarItem(
                selected = currentRoute == AppDestinations.ITINERARY || currentRoute == AppDestinations.RESULT,
                onClick = { onNavigate(AppDestinations.ITINERARY) },
                icon = { Icon(Icons.Default.CalendarMonth, contentDescription = null) },
                label = { Text("Itinerary") },
                colors = nusaNavItemColors()
            )
            NavigationBarItem(
                selected = currentRoute == AppDestinations.ACCOUNT,
                onClick = { onNavigate(AppDestinations.ACCOUNT) },
                icon = { Icon(Icons.Default.Person, contentDescription = null) },
                label = { Text("Akun") },
                colors = nusaNavItemColors()
            )
        }
        FloatingActionButton(
            onClick = { onNavigate(AppDestinations.PLAN) },
            containerColor = NusaColors.Teal,
            contentColor = Color.White,
            shape = CircleShape,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .offset(y = (-20).dp)
                .size(52.dp)
        ) {
            Icon(Icons.Default.Add, contentDescription = "Rencanakan Perjalanan", modifier = Modifier.size(26.dp))
        }
    }
}

@Composable
private fun nusaNavItemColors() = NavigationBarItemDefaults.colors(
    selectedIconColor = NusaColors.Teal,
    selectedTextColor = NusaColors.Teal,
    indicatorColor = Color.Transparent,
    unselectedIconColor = NusaColors.OnSurfaceVariant,
    unselectedTextColor = NusaColors.OnSurfaceVariant
)

/** Scaffold standar untuk halaman bertab (Beranda, Destinasi, Rencanakan, Itinerary, Akun). */
@Composable
fun MainScaffold(
    currentRoute: String,
    pageTitle: String,
    onNavigate: (String) -> Unit,
    content: @Composable (PaddingValues) -> Unit
) {
    Scaffold(
        containerColor = NusaColors.Surface,
        topBar = {
            NusaTopBar(
                pageTitle = pageTitle,
                onProfile = { onNavigate(AppDestinations.ACCOUNT) }
            )
        },
        bottomBar = { NusaBottomBar(currentRoute = currentRoute, onNavigate = onNavigate) }
    ) { paddingValues ->
        content(paddingValues)
    }
}

/* --------------------------------- Buttons --------------------------------- */

@Composable
fun NusaPrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    leadingIcon: @Composable (() -> Unit)? = null
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier.height(48.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = NusaColors.Teal,
            contentColor = Color.White
        )
    ) {
        if (leadingIcon != null) {
            leadingIcon()
            Spacer(Modifier.width(8.dp))
        }
        Text(text, style = MaterialTheme.typography.labelLarge)
    }
}

@Composable
fun NusaSecondaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    leadingIcon: @Composable (() -> Unit)? = null
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.height(48.dp),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.5.dp, NusaColors.Ocean),
        colors = ButtonDefaults.outlinedButtonColors(contentColor = NusaColors.Ocean)
    ) {
        if (leadingIcon != null) {
            leadingIcon()
            Spacer(Modifier.width(8.dp))
        }
        Text(text, style = MaterialTheme.typography.labelLarge)
    }
}

@Composable
fun FilterPill(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    count: String? = null
) {
    val background = if (selected) NusaColors.Teal else NusaColors.Card
    val foreground = if (selected) Color.White else NusaColors.OnSurfaceVariant
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(999.dp))
            .background(background)
            .border(
                1.dp,
                if (selected) NusaColors.Teal else NusaColors.SurfaceContainer,
                RoundedCornerShape(999.dp)
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Text(label, style = MaterialTheme.typography.labelMedium, color = foreground)
        if (count != null) {
            Text(
                count,
                style = MaterialTheme.typography.labelSmall,
                color = if (selected) Color.White else NusaColors.OnSurfaceVariant
            )
        }
    }
}

@Composable
fun SectionHeading(
    eyebrow: String? = null,
    title: String,
    actionLabel: String? = null,
    onAction: () -> Unit = {}
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Bottom,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            if (eyebrow != null) {
                Text(
                    eyebrow.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = NusaColors.Teal
                )
            }
            Text(title, style = MaterialTheme.typography.headlineMedium, color = NusaColors.Ocean)
        }
        if (actionLabel != null) {
            Row(
                modifier = Modifier.clickable(onClick = onAction),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(actionLabel, style = MaterialTheme.typography.labelMedium, color = NusaColors.Teal)
                Icon(
                    Icons.Default.ChevronRight,
                    contentDescription = null,
                    tint = NusaColors.Teal,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}

@Composable
fun InfoNote(text: String, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(NusaColors.SurfaceLow)
            .padding(12.dp),
        verticalAlignment = Alignment.Top
    ) {
        Icon(
            Icons.Default.Info,
            contentDescription = null,
            tint = NusaColors.Outline,
            modifier = Modifier.size(16.dp)
        )
        Spacer(Modifier.width(8.dp))
        Text(text, style = MaterialTheme.typography.bodySmall, color = NusaColors.OnSurfaceVariant)
    }
}

/* ----------------------------- Destination cards ---------------------------- */

@Composable
fun CompactDestinationCard(destination: Destination, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .width(240.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(NusaColors.Card)
            .clickable(onClick = onClick)
    ) {
        Box(modifier = Modifier.height(144.dp).fillMaxWidth()) {
            AsyncImage(
                model = destination.imageUrl,
                contentDescription = destination.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Text(
                destination.tagLabel,
                style = MaterialTheme.typography.labelSmall,
                color = NusaColors.OnSurface,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(8.dp)
                    .clip(RoundedCornerShape(999.dp))
                    .background(Color.White.copy(alpha = 0.9f))
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            )
            Text(
                if (destination.isFree) "Gratis" else formatRupiah(destination.ticketPrice),
                style = MaterialTheme.typography.labelSmall,
                color = Color.White,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(8.dp)
                    .clip(RoundedCornerShape(6.dp))
                    .background(NusaColors.Ocean.copy(alpha = 0.85f))
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            )
        }
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    Icons.Default.LocationOn,
                    contentDescription = null,
                    tint = NusaColors.Outline,
                    modifier = Modifier.size(14.dp)
                )
                Spacer(Modifier.width(4.dp))
                Text(
                    destination.location,
                    style = MaterialTheme.typography.labelSmall,
                    color = NusaColors.OnSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Text(
                destination.name,
                style = MaterialTheme.typography.titleMedium,
                color = NusaColors.Ocean
            )
            Box(
                Modifier
                    .fillMaxWidth()
                    .height(36.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(NusaColors.SurfaceContainer),
                contentAlignment = Alignment.Center
            ) {
                Text("Lihat Detail  →", style = MaterialTheme.typography.labelMedium, color = NusaColors.Ocean)
            }
        }
    }
}

@Composable
fun LargeDestinationCard(destination: Destination, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .background(NusaColors.Card)
            .clickable(onClick = onClick)
    ) {
        Box(modifier = Modifier.height(176.dp).fillMaxWidth()) {
            AsyncImage(
                model = destination.imageUrl,
                contentDescription = destination.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                Modifier.fillMaxSize().background(
                    Brush.verticalGradient(
                        listOf(Color.Transparent, NusaColors.Ocean.copy(alpha = 0.8f))
                    )
                )
            )
            Text(
                destination.tagLabel,
                style = MaterialTheme.typography.labelSmall,
                color = NusaColors.Ocean,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(12.dp)
                    .clip(RoundedCornerShape(999.dp))
                    .background(Color.White.copy(alpha = 0.92f))
                    .padding(horizontal = 10.dp, vertical = 5.dp)
            )
            Icon(
                Icons.Default.Favorite,
                contentDescription = "Simpan Favorit",
                tint = NusaColors.Ocean,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(12.dp)
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.85f))
                    .padding(7.dp)
            )
            Row(
                Modifier.align(Alignment.BottomStart).padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    Icons.Default.LocationOn,
                    contentDescription = null,
                    tint = NusaColors.Mint,
                    modifier = Modifier.size(15.dp)
                )
                Text(
                    destination.location,
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White
                )
            }
            Row(
                Modifier.align(Alignment.BottomEnd).padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    Icons.Default.Star,
                    contentDescription = null,
                    tint = Color(0xFFE5A000),
                    modifier = Modifier.size(14.dp)
                )
                Text(
                    destination.rating.toString(),
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White
                )
            }
        }
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(destination.name, style = MaterialTheme.typography.headlineSmall, color = NusaColors.Ocean)
            Text(
                destination.description,
                style = MaterialTheme.typography.bodySmall,
                color = NusaColors.OnSurfaceVariant,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Column {
                    Text(
                        "Estimasi Tiket",
                        style = MaterialTheme.typography.labelSmall,
                        color = NusaColors.OnSurfaceVariant
                    )
                    Text(
                        if (destination.isFree) "Gratis" else "${formatRupiah(destination.ticketPrice)}/org",
                        style = MaterialTheme.typography.titleMedium,
                        color = NusaColors.Teal
                    )
                }
                Text(
                    destination.openingHours,
                    style = MaterialTheme.typography.labelSmall,
                    color = NusaColors.OnSurfaceVariant
                )
            }
            NusaPrimaryButton(text = "Lihat Detail  →", onClick = onClick, modifier = Modifier.fillMaxWidth())
        }
    }
}
