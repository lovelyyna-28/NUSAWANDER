package id.nusawander.app.feature.admin

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import id.nusawander.app.data.local.NusaImages
import id.nusawander.app.domain.model.Destination
import id.nusawander.app.domain.model.DestinationCategory
import id.nusawander.app.domain.usecase.DeleteDestinationUseCase
import id.nusawander.app.domain.usecase.GetAllDestinationsUseCase
import id.nusawander.app.domain.usecase.SaveDestinationUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

data class AdminUiState(
    val destinations: List<Destination> = emptyList(),
    val query: String = "",
    val category: String = "Semua",
    val showForm: Boolean = false,
    val editingDestination: Destination? = null,
    val formName: String = "",
    val formCategory: String = "Alam",
    val formRegion: String = "",
    val formTicket: String = "",
    val formHours: String = "08:00 - 17:00"
)

@HiltViewModel
class AdminViewModel @Inject constructor(
    private val getAllDestinations: GetAllDestinationsUseCase,
    private val saveDestination: SaveDestinationUseCase,
    private val deleteDestination: DeleteDestinationUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(AdminUiState())
    val uiState: StateFlow<AdminUiState> = _uiState.asStateFlow()

    init { refresh() }

    val visibleDestinations: List<Destination>
        get() = _uiState.value.destinations.filter { destination ->
            val matchCategory = _uiState.value.category == "Semua" ||
                destination.tagLabel.contains(_uiState.value.category, ignoreCase = true) ||
                destination.category.label.contains(_uiState.value.category, ignoreCase = true)
            val keyword = _uiState.value.query.trim()
            val matchQuery = keyword.isBlank() ||
                destination.name.contains(keyword, true) ||
                destination.location.contains(keyword, true)
            matchCategory && matchQuery
        }

    fun onQueryChange(value: String) = _uiState.update { it.copy(query = value) }
    fun onCategorySelected(value: String) = _uiState.update { it.copy(category = value) }

    fun openCreateForm() = _uiState.update {
        it.copy(
            showForm = true,
            editingDestination = null,
            formName = "", formCategory = "Alam", formRegion = "", formTicket = "30.000",
            formHours = "08:00 - 17:00"
        )
    }

    fun openEditForm(destination: Destination) = _uiState.update {
        it.copy(
            showForm = true,
            editingDestination = destination,
            formName = destination.name,
            formCategory = destination.category.label,
            formRegion = destination.location,
            formTicket = destination.ticketPrice.toString(),
            formHours = destination.openingHours
        )
    }

    fun closeForm() = _uiState.update { it.copy(showForm = false) }
    fun onFormNameChange(value: String) = _uiState.update { it.copy(formName = value) }
    fun onFormCategoryChange(value: String) = _uiState.update { it.copy(formCategory = value) }
    fun onFormRegionChange(value: String) = _uiState.update { it.copy(formRegion = value) }
    fun onFormTicketChange(value: String) = _uiState.update { it.copy(formTicket = value) }
    fun onFormHoursChange(value: String) = _uiState.update { it.copy(formHours = value) }

    fun saveForm() {
        val state = _uiState.value
        val category = resolveCategory(state.formCategory)
        val destination = Destination(
            id = state.editingDestination?.id ?: "admin-${UUID.randomUUID()}",
            name = state.formName.trim().ifBlank { "Destinasi Tanpa Nama" },
            location = state.formRegion.trim().ifBlank { "Indonesia" },
            category = category,
            tagLabel = state.formCategory.trim().ifBlank { category.label },
            ticketPrice = state.formTicket.filter { it.isDigit() }.toIntOrNull() ?: 0,
            rating = state.editingDestination?.rating ?: 4.8,
            openingHours = state.formHours.trim().ifBlank { "08:00 - 17:00" },
            description = state.editingDestination?.description ?: "Destinasi ditambahkan melalui Portal Admin Nusa Wander.",
            imageUrl = state.editingDestination?.imageUrl?.takeIf { it.isNotBlank() } ?: NusaImages.HEHA,
            latitude = state.editingDestination?.latitude ?: 0.0,
            longitude = state.editingDestination?.longitude ?: 0.0
        )
        viewModelScope.launch {
            saveDestination(destination)
            closeForm()
            refresh()
        }
    }

    fun deleteDestination(destination: Destination) {
        viewModelScope.launch {
            deleteDestination(destination.id)
            refresh()
        }
    }

    private fun refresh() {
        viewModelScope.launch {
            _uiState.update { it.copy(destinations = getAllDestinations()) }
        }
    }

    private fun resolveCategory(value: String): DestinationCategory {
        val normalized = value.trim()
        return DestinationCategory.entries.firstOrNull {
            it.label.equals(normalized, true) || it.name.equals(normalized, true)
        } ?: when {
            normalized.contains("Alam", true) -> DestinationCategory.ALAM
            normalized.contains("Budaya", true) -> DestinationCategory.BUDAYA
            normalized.contains("Sejarah", true) -> DestinationCategory.SEJARAH
            normalized.contains("Kuliner", true) -> DestinationCategory.KULINER
            normalized.contains("Modern", true) -> DestinationCategory.MODERN
            else -> DestinationCategory.ALAM
        }
    }
}
