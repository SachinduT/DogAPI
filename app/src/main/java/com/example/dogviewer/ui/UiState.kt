package com.example.dogviewer

sealed interface DogUiState {
    data class Success(val photoUrl: String) : DogUiState
    object Error : DogUiState
    object Loading : DogUiState
}
