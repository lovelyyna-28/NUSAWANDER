package id.nusawander.app.data.repository

import id.nusawander.app.core.util.formatRupiah
import id.nusawander.app.data.local.NusaImages
import id.nusawander.app.domain.model.BudgetBreakdown
import id.nusawander.app.domain.model.Destination
import id.nusawander.app.domain.model.ItineraryItem
import id.nusawander.app.domain.model.ItineraryPlan
import id.nusawander.app.domain.model.SavedTrip
import id.nusawander.app.domain.model.TripPreferences
import id.nusawander.app.domain.model.TripStatus
import id.nusawander.app.domain.repository.TripRepository
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class InMemoryTripRepository @Inject constructor() : TripRepository {

    private val savedTrips = mutableListOf<SavedTrip>()

    init {
        savedTrips.addAll(initialTrips())
    }

    override suspend fun generatePlan(
        preferences: TripPreferences,
        destination: Destination,
        budget: BudgetBreakdown
    ): ItineraryPlan = ItineraryPlan(
        id = "plan-${UUID.randomUUID()}",
        title = "Liburan Akhir Pekan di ${destination.location.substringBefore(",").trim()}",
        preferences = preferences,
        destinationName = destination.name,
        destinationLocation = destination.location,
        items = buildItems(preferences, destination),
        budget = budget
    )

    override suspend fun getSavedTrips(): List<SavedTrip> = savedTrips.toList()

    override suspend fun savePlan(plan: ItineraryPlan) {
        savedTrips.removeAll { it.id == plan.id }
        savedTrips.add(
            0,
            SavedTrip(
                id = plan.id,
                plan = plan,
                status = TripStatus.MENDATANG,
                dateRange = "${plan.preferences.startDateLabel} – ${plan.preferences.days} Hari",
                location = plan.destinationLocation,
                isLocked = true
            )
        )
    }

    override suspend fun deleteTrip(id: String) {
        savedTrips.removeAll { it.id == id }
    }

    private fun buildItems(preferences: TripPreferences, destination: Destination): List<ItineraryItem> {
        val slots = listOf(
            ItemSlot(1, "08.00 WIB", "Wisata Utama", destination.name,
                "Est. Tiket ${formatRupiah(destination.ticketPrice)} / orang",
                destination.ticketPrice, destination.imageUrl, listOf("2.5 Jam", "Santai")),
            ItemSlot(1, "12.30 WIB", "Kuliner Siang", "Mangut Beong Asli Borobudur",
                "Est. Rp45.000 / orang", 45_000, NusaImages.MALIOBORO,
                listOf("Santap Siang", "Rekomendasi Lokal")),
            ItemSlot(1, "15.00 WIB", "Cagar Budaya", "Taman Sari Water Castle",
                "Est. Tiket Rp15.000 / orang", 15_000, NusaImages.TAMAN_SARI,
                listOf("Spot Foto", "1.5 Jam Durasi")),
            ItemSlot(1, "18.30 WIB", "Malam & Suasana", "Malioboro & Angkringan Kopi Jos",
                "Tiket Masuk Gratis (Kuliner Mandiri)", 0, NusaImages.MALIOBORO,
                listOf("Suasana Malam")),
            ItemSlot(2, "09.00 WIB", "Geowisata", "Wisata Tebing Breksi",
                "Est. Tiket Rp10.000 / orang", 10_000, NusaImages.HEHA, listOf("Pemandangan")),
            ItemSlot(2, "16.00 WIB", "Momen Sunset", "Sunset Pantai Parangtritis",
                "Est. Retribusi Rp15.000 / orang", 15_000, NusaImages.PARANGTRITIS,
                listOf("Senja Cantik")),
            ItemSlot(2, "19.30 WIB", "Makan Malam Sky View", "Makan Malam HeHa Sky View",
                "Est. Tiket Masuk Rp30.000 / orang", 30_000, NusaImages.HEHA,
                listOf("City Light View")),
            ItemSlot(3, "08.30 WIB", "Ekowisata", "Hutan Pinus Mangunan",
                "Est. Tiket Rp10.000 / orang", 10_000, NusaImages.BATURRADEN,
                listOf("Udara Sejuk", "Foto Estetik")),
            ItemSlot(3, "14.00 WIB", "Kuliner Khas", "Bakpia Pathok & Kopi Joss",
                "Est. Rp35.000 / orang", 35_000, NusaImages.MALIOBORO,
                listOf("Oleh-oleh"))
        )
        return slots.filter { it.day <= preferences.days }.mapIndexed { index, slot ->
            ItineraryItem(
                id = "item-${preferences.days}-$index",
                day = slot.day,
                time = slot.time,
                typeLabel = slot.typeLabel,
                title = slot.title,
                description = slot.description,
                cost = slot.cost,
                imageUrl = slot.imageUrl,
                tags = slot.tags
            )
        }
    }

    private data class ItemSlot(
        val day: Int,
        val time: String,
        val typeLabel: String,
        val title: String,
        val description: String,
        val cost: Int,
        val imageUrl: String,
        val tags: List<String>
    )

    private fun initialTrips(): List<SavedTrip> {
        val jogjaPreferences = TripPreferences(
            destinationId = "borobudur", days = 3, travelers = 2,
            budgetCeiling = 2_000_000, startDateLabel = "12 Des 2026"
        )
        val jogjaPlan = ItineraryPlan(
            id = "saved-jogja",
            title = "Liburan Akhir Pekan di Yogyakarta",
            preferences = jogjaPreferences,
            destinationName = "Candi Borobudur",
            destinationLocation = "D.I. Yogyakarta & Magelang",
            items = buildItems(jogjaPreferences, DestinationCatalogValue.borobudur),
            budget = BudgetBreakdown(
                ceiling = 2_000_000, tickets = 110_000, food = 440_000,
                lodging = 750_000, transport = 150_000
            )
        )

        val banyumasPreferences = TripPreferences(
            destinationId = "baturraden", days = 2, travelers = 4,
            budgetCeiling = 1_200_000, startDateLabel = "18 Okt 2025"
        )
        val banyumasPlan = ItineraryPlan(
            id = "saved-banyumas",
            title = "Eksplorasi Alam Banyumas",
            preferences = banyumasPreferences,
            destinationName = "Baturraden Adventure Forest",
            destinationLocation = "Banyumas, Jawa Tengah",
            items = emptyList(),
            budget = BudgetBreakdown(
                ceiling = 1_200_000, tickets = 80_000, food = 300_000,
                lodging = 450_000, transport = 150_000
            ),
            theme = "Petualangan Alam & Keluarga"
        )

        return listOf(
            SavedTrip(
                id = jogjaPlan.id,
                plan = jogjaPlan,
                status = TripStatus.MENDATANG,
                dateRange = "12 – 14 Desember 2026",
                location = "D.I. Yogyakarta & Magelang",
                isLocked = true
            ),
            SavedTrip(
                id = banyumasPlan.id,
                plan = banyumasPlan,
                status = TripStatus.SELESAI,
                dateRange = "18 – 20 Oktober 2025",
                location = "Banyumas, Jawa Tengah"
            )
        )
    }

    private object DestinationCatalogValue {
        val borobudur: Destination
            get() = id.nusawander.app.data.local.DestinationCatalog.items
                .first { it.id == "borobudur" }
    }
}
