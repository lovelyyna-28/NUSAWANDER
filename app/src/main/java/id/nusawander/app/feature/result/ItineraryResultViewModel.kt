package id.nusawander.app.feature.result

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import id.nusawander.app.domain.model.ItineraryPlan
import id.nusawander.app.domain.usecase.GetSavedTripsUseCase
import id.nusawander.app.domain.usecase.SaveTripUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ResultUiState(
    val plan: ItineraryPlan? = null,
    val isLoading: Boolean = true,
    val isSaved: Boolean = false,
    val aiButtonLabel: String = "Cari Alternatif dengan AI",
    val aiResultVisible: Boolean = true
)

@HiltViewModel
class ItineraryResultViewModel @Inject constructor(
    private val getSavedTrips: GetSavedTripsUseCase,
    private val saveTrip: SaveTripUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(ResultUiState())
    val uiState: StateFlow<ResultUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            val latestPlan = getSavedTrips().firstOrNull()?.plan
            _uiState.update { it.copy(plan = latestPlan, isLoading = false) }
        }
    }

    fun savePlan() {
        val plan = _uiState.value.plan ?: return
        viewModelScope.launch {
            saveTrip(plan)
            _uiState.update { it.copy(isSaved = true) }
        }
    }

    fun regenerateAlternatives() {
        viewModelScope.launch {
            _uiState.update { it.copy(aiButtonLabel = "Menganalisis Preferensi...") }
            kotlinx.coroutines.delay(900)
            _uiState.update {
                it.copy(aiButtonLabel = "Alternatif Diperbarui!", aiResultVisible = true)
            }
            kotlinx.coroutines.delay(1400)
            _uiState.update { it.copy(aiButtonLabel = "Cari Alternatif dengan AI") }
        }
    }
}
