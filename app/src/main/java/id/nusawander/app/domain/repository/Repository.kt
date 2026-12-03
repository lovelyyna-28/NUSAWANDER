package id.nusawander.app.domain.repository

import id.nusawander.app.domain.model.BudgetBreakdown
import id.nusawander.app.domain.model.Destination
import id.nusawander.app.domain.model.DestinationCategory
import id.nusawander.app.domain.model.ItineraryPlan
import id.nusawander.app.domain.model.SavedTrip
import id.nusawander.app.domain.model.TripPreferences

interface DestinationRepository {
    suspend fun getFeatured(): List<Destination>
    suspend fun getAll(): List<Destination>
    suspend fun getById(id: String): Destination?
    suspend fun search(query: String, category: DestinationCategory): List<Destination>
    suspend fun upsert(destination: Destination)
    suspend fun delete(id: String)
}

interface TripRepository {
    suspend fun generatePlan(
        preferences: TripPreferences,
        destination: Destination,
        budget: BudgetBreakdown
    ): ItineraryPlan

    suspend fun getSavedTrips(): List<SavedTrip>
    suspend fun savePlan(plan: ItineraryPlan)
    suspend fun deleteTrip(id: String)
}
