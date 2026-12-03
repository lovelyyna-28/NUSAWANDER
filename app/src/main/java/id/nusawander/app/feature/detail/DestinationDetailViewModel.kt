package id.nusawander.app.feature.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import id.nusawander.app.domain.model.Destination
import id.nusawander.app.domain.usecase.GetDestinationDetailUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class DestinationDetailUiState(
    val destination: Destination? = null,
    val selectedPhotoIndex: Int = 0,
    val isSaved: Boolean = false,
    val showToast: Boolean = false,
    val toastMessage: String = ""
)

@HiltViewModel
class DestinationDetailViewModel @Inject constructor(
    private val getDestinationDetail: GetDestinationDetailUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val destinationId: String = savedStateHandle.get<String>("destinationId").orEmpty()

    private val _uiState = MutableStateFlow(DestinationDetailUiState())
    val uiState: StateFlow<DestinationDetailUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            _uiState.update { it.copy(destination = getDestinationDetail(destinationId)) }
        }
    }

    fun selectPhoto(index: Int) = _uiState.update { it.copy(selectedPhotoIndex = index) }

    fun toggleSaved() {
        _uiState.update { state ->
            val nextSaved = !state.isSaved
            state.copy(
                isSaved = nextSaved,
                showToast = true,
                toastMessage = if (nextSaved) {
                    "${state.destination?.name ?: "Destinasi"} ditambahkan ke Itinerari!"
                } else {
                    "Dihapus dari Rencana Perjalanan"
                }
            )
        }
    }

    fun dismissToast() = _uiState.update { it.copy(showToast = false) }
}
