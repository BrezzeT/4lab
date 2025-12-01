package com.example.lab4mobiki.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.lab4mobiki.data.repository.ShipRepository

class ShipListViewModelFactory(
    private val repository: ShipRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ShipListViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ShipListViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

class ShipDetailViewModelFactory(
    private val repository: ShipRepository,
    private val shipId: String
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ShipDetailViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ShipDetailViewModel(repository, shipId) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

