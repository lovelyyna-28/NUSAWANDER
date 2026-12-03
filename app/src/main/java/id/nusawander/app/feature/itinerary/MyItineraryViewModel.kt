package id.nusawander.app.feature.itinerary

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import id.nusawander.app.domain.model.SavedTrip
import id.nusawander.app.domain.model.TripStatus
import id.nusawander.app.domain.usecase.DeleteTripUseCase
import id.nusawander.app.domain.usecase.GetSavedTripsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

enum class TripFilter(val label: String) {
    SEMUA("Semua"),
    MENDATANG("Akan Datang"),
    SELESAI("Selesai")
}

data class MyItineraryUiState(
    val trips: List<SavedTrip> = emptyList(),
    val filter: TripFilter = TripFilter.SEMUA,
    val tripToDelete: SavedTrip? = null
) {
    val visibleTrips: List<SavedTrip>
        get() = when (filter) {
            TripFilter.SEMUA -> trips
            TripFilter.MENDATANG -> trips.filter { it.status == TripStatus.MENDATANG }
            TripFilter.SELESAI -> trips.filter { it.status == TripStatus.SELESAI }
        }
}

@HiltViewModel
class MyItineraryViewModel @Inject constructor(
    private val getSavedTrips: GetSavedTripsUseCase,
    private val deleteTrip: DeleteTripUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(MyItineraryUiState())
    val uiState: StateFlow<MyItineraryUiState> = _uiState.asStateFlow()

    init { refresh() }

    fun refresh() {
        viewModelScope.launch {
            _uiState.update { it.copy(trips = getSavedTrips()) }
        }
    }

    fun onFilterSelected(filter: TripFilter) = _uiState.update { it.copy(filter = filter) }

    fun onDeleteRequested(trip: SavedTrip) = _uiState.update { it.copy(tripToDelete = trip) }

    fun onDeleteDismissed() = _uiState.update { it.copy(tripToDelete = null) }

    fun confirmDelete() {
        val trip = _uiState.value.tripToDelete ?: return
        viewModelScope.launch {
            deleteTrip(trip.id)
            _uiState.update { it.copy(tripToDelete = null) }
            refresh()
        }
    }
}
