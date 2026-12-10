package com.example.spacesreservation.ui.screen.space

import androidx.lifecycle.ViewModel
import com.example.spacesreservation.model.Space
import com.example.spacesreservation.model.SpaceRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class SpacesUiState(
    val spaces: List<Space> = emptyList(),
    val searchQuery: String = "",
    val selectedSpace: Space? = null
)

class SpacesViewModel(
    private val spaceRepository: SpaceRepository = SpaceRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(SpacesUiState())
    val uiState: StateFlow<SpacesUiState> = _uiState.asStateFlow()

    init {
        _uiState.update {
            it.copy(spaces = spaceRepository.getSpaces())
        }
    }

    fun onSearchQueryChange(query: String) {
        val filteredSpaces = spaceRepository.getSpaces(query)
        _uiState.update {
            it.copy(
                searchQuery = query,
                spaces = filteredSpaces
            )
        }
    }

    fun onSelectSpace(space: Space) {
        _uiState.update {
            it.copy(selectedSpace = space)
        }
    }
}