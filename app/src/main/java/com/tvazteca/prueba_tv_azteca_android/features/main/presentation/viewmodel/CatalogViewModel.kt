package com.tvazteca.prueba_tv_azteca_android.features.main.presentation.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tvazteca.prueba_tv_azteca_android.R
import com.tvazteca.prueba_tv_azteca_android.features.main.domain.usecases.GetFilmsUseCase
import com.tvazteca.prueba_tv_azteca_android.features.main.presentation.ui.CatalogUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.net.UnknownHostException
import javax.inject.Inject

@HiltViewModel
class CatalogViewModel @Inject constructor(
    @ApplicationContext private val context: Context,
    private val getFilmsUseCase: GetFilmsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<CatalogUiState>(CatalogUiState.Loading)
    val uiState: StateFlow<CatalogUiState> = _uiState.asStateFlow()

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing: StateFlow<Boolean> = _isRefreshing.asStateFlow()

    init {
        loadCatalog()
    }

    fun loadCatalog() {
        viewModelScope.launch {
            _uiState.value = CatalogUiState.Loading
            getFilmsUseCase()
                .onSuccess { films ->
                    _uiState.value = CatalogUiState.Success(
                        carouselItems = films.take(CAROUSEL_SIZE),
                        sectionNew = films.sortedByDescending { it.releaseDate },
                        sectionPopular = films.sortedByDescending { it.rtScore.toIntOrNull() ?: 0 },
                        sectionAll = films
                    )
                }
                .onFailure { e ->
                    _uiState.value = CatalogUiState.Error(
                        message = e.message ?: context.getString(R.string.error_load_catalog),
                        isNoInternet = isNoInternetError(e)
                    )
                }
        }
    }

    /** Actualiza los datos sin ocultar el contenido (pull-to-refresh). */
    fun refresh() {
        viewModelScope.launch {
            _isRefreshing.value = true
            getFilmsUseCase()
                .onSuccess { films ->
                    _uiState.value = CatalogUiState.Success(
                        carouselItems = films.take(CAROUSEL_SIZE),
                        sectionNew = films.sortedByDescending { it.releaseDate },
                        sectionPopular = films.sortedByDescending { it.rtScore.toIntOrNull() ?: 0 },
                        sectionAll = films
                    )
                }
                .onFailure { e ->
                    _uiState.value = CatalogUiState.Error(
                        message = e.message ?: context.getString(R.string.error_load_catalog),
                        isNoInternet = isNoInternetError(e)
                    )
                }
            _isRefreshing.value = false
        }
    }

    private fun isNoInternetError(e: Throwable): Boolean =
        e is UnknownHostException ||
            e.cause is UnknownHostException ||
            e.message?.contains("hostname", ignoreCase = true) == true ||
            e.message?.contains("Unable to resolve host", ignoreCase = true) == true

    private companion object {
        const val CAROUSEL_SIZE = 5
    }
}
