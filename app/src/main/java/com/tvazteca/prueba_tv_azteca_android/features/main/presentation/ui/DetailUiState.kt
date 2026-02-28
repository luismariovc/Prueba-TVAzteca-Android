package com.tvazteca.prueba_tv_azteca_android.features.main.presentation.ui

import com.tvazteca.prueba_tv_azteca_android.features.main.domain.models.FilmDetail

/**
 * Estados de la pantalla de detalle: Loading, Success, Error.
 */
sealed class DetailUiState {

    data object Loading : DetailUiState()

    data class Success(val film: FilmDetail) : DetailUiState()

    data class Error(
        val message: String,
        val isNoInternet: Boolean = false
    ) : DetailUiState()
}
