package id.nusawander.app.feature.destination

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import id.nusawander.app.domain.model.Destination
import id.nusawander.app.domain.model.DestinationCategory
import id.nusawander.app.domain.usecase.GetAllDestinationsUseCase
import id.nusawander.app.domain.usecase.SearchDestinationsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class CatalogUiState(
    val destinations: List<Destination> = emptyList(),
    val query: String = "",
    val category: DestinationCategory = DestinationCategory.SEMUA,
    val showFilterSheet: Boolean = false,
    val selectedRegion: String = "Yogyakarta",
    val selectedPriceRange: String = "Rp25.000 – Rp50.000",
    val preferences: Set<String> = setOf("Wisata Alam", "Wisata Sejarah"),
    val aiPrompt: String = "",
    val aiResultVisible: Boolean = true
)

@HiltViewModel
class DestinationCatalogViewModel @Inject constructor(
    private val getAllDestinations: GetAllDestinationsUseCase,
    private val searchDestinations: SearchDestinationsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(CatalogUiState())
    val uiState: StateFlow<CatalogUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            _uiState.update { it.copy(destinations = getAllDestinations()) }
        }
    }

    fun onQueryChange(value: String) {
        _uiState.update { it.copy(query = value) }
        refresh()
    }

    fun onCategorySelected(category: DestinationCategory) {
        _uiState.update { it.copy(category = category) }
        refresh()
    }

    fun onFilterSheetVisibilityChange(visible: Boolean) =
        _uiState.update { it.copy(showFilterSheet = visible) }

    fun onRegionSelected(region: String) = _uiState.update { it.copy(selectedRegion = region) }

    fun onPriceRangeSelected(range: String) = _uiState.update { it.copy(selectedPriceRange = range) }

    fun onPreferenceToggled(preference: String) = _uiState.update { state ->
        val next = if (preference in state.preferences) state.preferences - preference
        else state.preferences + preference
        state.copy(preferences = next)
    }

    fun resetFilters() = _uiState.update {
        it.copy(
            selectedRegion = "Yogyakarta",
            selectedPriceRange = "Rp25.000 – Rp50.000",
            preferences = setOf("Wisata Alam", "Wisata Sejarah")
        )
    }

    fun onAiPromptChange(value: String) = _uiState.update { it.copy(aiPrompt = value) }

    fun searchWithAi() = _uiState.update { it.copy(aiResultVisible = true) }

    private fun refresh() {
        viewModelScope.launch {
            val state = _uiState.value
            _uiState.update { it.copy(destinations = searchDestinations(state.query, state.category)) }
        }
    }
}
