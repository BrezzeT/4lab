package com.example.lab4mobiki.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lab4mobiki.data.model.Ship
import com.example.lab4mobiki.data.repository.ShipRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

enum class FilterType {
    ALL, ACTIVE, INACTIVE
}

data class ShipListUiState(
    val ships: List<Ship> = emptyList(),
    val filteredShips: List<Ship> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val isRefreshing: Boolean = false,
    val filterType: FilterType = FilterType.ALL
)

class ShipListViewModel(private val repository: ShipRepository) : ViewModel() {
    
    private val _uiState = MutableStateFlow(ShipListUiState(isLoading = true))
    val uiState: StateFlow<ShipListUiState> = _uiState.asStateFlow()
    
    init {
        loadShips()
    }
    
    private fun loadShips() {
        viewModelScope.launch {
            repository.getAllShips().collect { ships ->
                _uiState.value = _uiState.value.copy(
                    ships = ships,
                    filteredShips = applyFilter(ships, _uiState.value.filterType),
                    isLoading = false,
                    error = null
                )
            }
        }
    }
    
    fun setFilter(filterType: FilterType) {
        _uiState.value = _uiState.value.copy(
            filterType = filterType,
            filteredShips = applyFilter(_uiState.value.ships, filterType)
        )
    }
    
    private fun applyFilter(ships: List<Ship>, filterType: FilterType): List<Ship> {
        return when (filterType) {
            FilterType.ALL -> ships
            FilterType.ACTIVE -> ships.filter { it.active == true }
            FilterType.INACTIVE -> ships.filter { it.active == false }
        }
    }
    
    fun refreshShips() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isRefreshing = true, error = null)
            repository.refreshShips()
                .onSuccess {
                    _uiState.value = _uiState.value.copy(isRefreshing = false)
                }
                .onFailure { exception ->
                    _uiState.value = _uiState.value.copy(
                        isRefreshing = false,
                        error = exception.message ?: "Помилка завантаження даних"
                    )
                }
        }
    }
}

