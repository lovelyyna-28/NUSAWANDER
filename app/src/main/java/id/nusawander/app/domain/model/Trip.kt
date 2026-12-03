package id.nusawander.app.domain.model

enum class TripStyle(val label: String, val multiplier: Float) {
    HEMAT("Hemat", 0.82f),
    SEDANG("Sedang", 1f),
    SANTAI("Santai", 1.18f)
}

enum class TripStatus(val label: String) {
    MENDATANG("Akan Datang"),
    SELESAI("Selesai")
}

data class TripPreferences(
    val destinationId: String = "borobudur",
    val days: Int = 3,
    val travelers: Int = 2,
    val style: TripStyle = TripStyle.SANTAI,
    val budgetCeiling: Int = 2_000_000,
    val transport: String = "Sewa Motor",
    val startDateLabel: String = "12 Des 2026"
)

data class ItineraryItem(
    val id: String,
    val day: Int,
    val time: String,
    val typeLabel: String,
    val title: String,
    val description: String,
    val cost: Int,
    val imageUrl: String,
    val tags: List<String> = emptyList()
)

data class BudgetBreakdown(
    val ceiling: Int,
    val tickets: Int,
    val food: Int,
    val lodging: Int,
    val transport: Int
) {
    val total: Int get() = tickets + food + lodging + transport
    val remaining: Int get() = ceiling - total
    val usedPercent: Float get() = if (ceiling == 0) 0f else total * 100f / ceiling
    val isOverBudget: Boolean get() = total > ceiling
}

data class ItineraryPlan(
    val id: String,
    val title: String,
    val preferences: TripPreferences,
    val destinationName: String,
    val destinationLocation: String,
    val items: List<ItineraryItem>,
    val budget: BudgetBreakdown,
    val theme: String = "Petualangan Budaya & Santai"
) {
    val days: List<Int> get() = items.map { it.day }.distinct().sorted()
}

data class SavedTrip(
    val id: String,
    val plan: ItineraryPlan,
    val status: TripStatus,
    val dateRange: String,
    val location: String,
    val isLocked: Boolean = false
)
