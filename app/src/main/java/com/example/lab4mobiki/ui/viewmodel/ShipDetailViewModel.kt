package com.example.lab4mobiki.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lab4mobiki.data.model.Ship
import com.example.lab4mobiki.data.repository.ShipRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class ShipDetailUiState(
    val ship: Ship? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)

class ShipDetailViewModel(
    private val repository: ShipRepository,
    private val shipId: String
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(ShipDetailUiState(isLoading = true))
    val uiState: StateFlow<ShipDetailUiState> = _uiState.asStateFlow()
    
    init {
        loadShip()
    }
    
    private fun loadShip() {
        viewModelScope.launch {
            val ship = repository.getShipById(shipId)
            _uiState.value = _uiState.value.copy(
                ship = ship,
                isLoading = false,
                error = if (ship == null) "Корабель не знайдено" else null
            )
        }
    }
}

