package com.example.skillora.viewmodel

import com.example.skillora.model.Workshop

sealed interface WorkshopUiState {

    data object Loading : WorkshopUiState

    data class Success(
        val workshops: List<Workshop>
    ) : WorkshopUiState

    data class Error(
        val message: String
    ) : WorkshopUiState
}