package id.nusawander.app.domain.model

enum class DestinationCategory(val label: String) {
    SEMUA("Semua"),
    ALAM("Alam"),
    BUDAYA("Budaya"),
    SEJARAH("Sejarah"),
    KULINER("Kuliner"),
    MODERN("Wisata Modern")
}

data class Destination(
    val id: String,
    val name: String,
    val location: String,
    val category: DestinationCategory,
    val tagLabel: String,
    val ticketPrice: Int,
    val rating: Double,
    val openingHours: String,
    val description: String,
    val imageUrl: String,
    val latitude: Double = 0.0,
    val longitude: Double = 0.0
) {
    val isFree: Boolean get() = ticketPrice == 0
}
