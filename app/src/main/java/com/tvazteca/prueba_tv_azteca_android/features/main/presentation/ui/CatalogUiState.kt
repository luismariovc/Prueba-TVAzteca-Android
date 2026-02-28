package com.tvazteca.prueba_tv_azteca_android.features.main.presentation.ui

import com.tvazteca.prueba_tv_azteca_android.features.main.domain.models.Film

/**
 * Estados de la pantalla principal (catálogo): Loading, Success, Error.
 */
sealed class CatalogUiState {

    data object Loading : CatalogUiState()

    data class Success(
        val carouselItems: List<Film>,
        val sectionNew: List<Film>,
        val sectionPopular: List<Film>,
        val sectionAll: List<Film>
    ) : CatalogUiState()

    data class Error(
        val message: String,
        val isNoInternet: Boolean = false
    ) : CatalogUiState()
}
