package id.nusawander.app.domain.usecase

import id.nusawander.app.domain.model.BudgetBreakdown
import id.nusawander.app.domain.model.Destination
import id.nusawander.app.domain.model.DestinationCategory
import id.nusawander.app.domain.model.ItineraryPlan
import id.nusawander.app.domain.model.SavedTrip
import id.nusawander.app.domain.model.TripPreferences
import id.nusawander.app.domain.repository.DestinationRepository
import id.nusawander.app.domain.repository.TripRepository
import kotlin.math.ceil
import kotlin.math.roundToInt
import javax.inject.Inject

class GetFeaturedDestinationsUseCase @Inject constructor(private val repository: DestinationRepository) {
    suspend operator fun invoke(): List<Destination> = repository.getFeatured()
}

class GetAllDestinationsUseCase @Inject constructor(private val repository: DestinationRepository) {
    suspend operator fun invoke(): List<Destination> = repository.getAll()
}

class GetDestinationDetailUseCase @Inject constructor(private val repository: DestinationRepository) {
    suspend operator fun invoke(id: String): Destination? = repository.getById(id)
}

class SearchDestinationsUseCase @Inject constructor(private val repository: DestinationRepository) {
    suspend operator fun invoke(query: String, category: DestinationCategory): List<Destination> =
        repository.search(query, category)
}

class SaveDestinationUseCase @Inject constructor(private val repository: DestinationRepository) {
    suspend operator fun invoke(destination: Destination) = repository.upsert(destination)
}

class DeleteDestinationUseCase @Inject constructor(private val repository: DestinationRepository) {
    suspend operator fun invoke(id: String) = repository.delete(id)
}

class GenerateItineraryUseCase @Inject constructor(
    private val tripRepository: TripRepository,
    private val destinationRepository: DestinationRepository,
    private val calculateBudget: CalculateBudgetUseCase
) {
    suspend operator fun invoke(preferences: TripPreferences): ItineraryPlan {
        val destination = destinationRepository.getById(preferences.destinationId)
            ?: destinationRepository.getAll().first()
        val budget = calculateBudget(preferences, destination)
        return tripRepository.generatePlan(preferences, destination, budget)
    }
}

class GetSavedTripsUseCase @Inject constructor(private val repository: TripRepository) {
    suspend operator fun invoke(): List<SavedTrip> = repository.getSavedTrips()
}

class SaveTripUseCase @Inject constructor(private val repository: TripRepository) {
    suspend operator fun invoke(plan: ItineraryPlan) = repository.savePlan(plan)
}

class DeleteTripUseCase @Inject constructor(private val repository: TripRepository) {
    suspend operator fun invoke(id: String) = repository.deleteTrip(id)
}

/**
 * Kalkulasi anggaran murni (tanpa Android/UI) agar mudah di-unit-test.
 * Angka dasar mengikuti contoh desain Stitch: 3 hari, 2 orang, pagu Rp2 juta.
 */
class CalculateBudgetUseCase @Inject constructor() {
    operator fun invoke(preferences: TripPreferences, destination: Destination?): BudgetBreakdown {
        val multiplier = preferences.style.multiplier
        val travelers = preferences.travelers.coerceAtLeast(1)
        val days = preferences.days.coerceAtLeast(1)

        val ticketPrice = destination?.ticketPrice ?: 40_000
        val tickets = (ticketPrice * travelers * ceil(days / 2f)).roundToInt()
        val food = (73_000 * travelers * days * multiplier).roundToInt()
        val lodging = (125_000 * ceil(travelers / 2f) * (days - 1) * multiplier).roundToInt()
        val transport = 40_000 * days + 30_000

        return BudgetBreakdown(
            ceiling = preferences.budgetCeiling,
            tickets = tickets,
            food = food,
            lodging = lodging,
            transport = transport
        )
    }
}
