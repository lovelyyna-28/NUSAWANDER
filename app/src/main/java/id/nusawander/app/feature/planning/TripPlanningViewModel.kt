package id.nusawander.app.feature.planning

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import id.nusawander.app.domain.model.TripPreferences
import id.nusawander.app.domain.model.TripStyle
import id.nusawander.app.domain.usecase.GenerateItineraryUseCase
import id.nusawander.app.domain.usecase.SaveTripUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class PlanningUiState(
    val tripName: String = "Eksplorasi Budaya & Alam Jogja",
    val destinationId: String = "borobudur",
    val startDate: String = "12 Des 2026",
    val days: Int = 3,
    val travelers: Int = 2,
    val budget: Int = 2_000_000,
    val transport: String = "Umum/Hemat",
    val interests: Set<String> = setOf("Alam", "Budaya", "Sejarah", "Kuliner"),
    val lodgingPriority: String = "Menengah",
    val foodPriority: String = "Menengah",
    val transportPriority: String = "Umum/Hemat",
    val isGenerating: Boolean = false,
    val planCreated: Boolean = false
) {
    val style: TripStyle
        get() = when {
            budget < 1_000_000 -> TripStyle.HEMAT
            budget > 5_000_000 -> TripStyle.SANTAI
            else -> TripStyle.SEDANG
        }
}

@HiltViewModel
class TripPlanningViewModel @Inject constructor(
    private val generateItinerary: GenerateItineraryUseCase,
    private val saveTrip: SaveTripUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(PlanningUiState())
    val uiState: StateFlow<PlanningUiState> = _uiState.asStateFlow()

    fun onTripNameChange(value: String) = _uiState.update { it.copy(tripName = value) }
    fun onDestinationSelected(id: String) = _uiState.update { it.copy(destinationId = id) }
    fun onStartDateChange(value: String) = _uiState.update { it.copy(startDate = value) }
    fun onDaysChange(days: Int) = _uiState.update { it.copy(days = days) }
    fun onTravelersChange(travelers: Int) =
        _uiState.update { it.copy(travelers = travelers.coerceIn(1, 20)) }

    fun onBudgetChange(budget: Int) =
        _uiState.update { it.copy(budget = budget.coerceIn(500_000, 8_000_000)) }

    fun onInterestToggled(interest: String) = _uiState.update { state ->
        val next = if (interest in state.interests) state.interests - interest
        else state.interests + interest
        state.copy(interests = next)
    }

    fun onLodgingPriorityChange(value: String) = _uiState.update { it.copy(lodgingPriority = value) }
    fun onFoodPriorityChange(value: String) = _uiState.update { it.copy(foodPriority = value) }
    fun onTransportPriorityChange(value: String) = _uiState.update {
        it.copy(transportPriority = value, transport = value)
    }

    fun createItinerary() {
        if (_uiState.value.isGenerating) return
        viewModelScope.launch {
            _uiState.update { it.copy(isGenerating = true) }
            val state = _uiState.value
            val plan = generateItinerary(
                TripPreferences(
                    destinationId = state.destinationId,
                    days = state.days,
                    travelers = state.travelers,
                    style = state.style,
                    budgetCeiling = state.budget,
                    transport = state.transport,
                    startDateLabel = state.startDate
                )
            )
            saveTrip(plan.copy(title = state.tripName.ifBlank { plan.title }))
            _uiState.update { it.copy(isGenerating = false, planCreated = true) }
        }
    }

    fun consumeNavigationEvent() = _uiState.update { it.copy(planCreated = false) }
}
