package id.nusawander.app.feature.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import id.nusawander.app.domain.model.Destination
import id.nusawander.app.domain.model.DestinationCategory
import id.nusawander.app.domain.usecase.GetFeaturedDestinationsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeUiState(
    val destinations: List<Destination> = emptyList(),
    val query: String = "",
    val category: DestinationCategory = DestinationCategory.SEMUA,
    val isLoading: Boolean = false
) {
    val visibleDestinations: List<Destination>
        get() = destinations.filter {
            val matchCategory = category == DestinationCategory.SEMUA || it.category == category
            val keyword = query.trim()
            val matchQuery = keyword.isBlank() ||
                it.name.contains(keyword, true) ||
                it.location.contains(keyword, true)
            matchCategory && matchQuery
        }
}

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getFeaturedDestinations: GetFeaturedDestinationsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadDestinations()
    }

    fun loadDestinations() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            _uiState.update { it.copy(destinations = getFeaturedDestinations(), isLoading = false) }
        }
    }

    fun onQueryChange(value: String) = _uiState.update { it.copy(query = value) }

    fun onCategorySelected(category: DestinationCategory) =
        _uiState.update { it.copy(category = category) }
}
