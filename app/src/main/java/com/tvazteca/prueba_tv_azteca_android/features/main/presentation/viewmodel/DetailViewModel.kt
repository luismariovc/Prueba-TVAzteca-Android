package com.tvazteca.prueba_tv_azteca_android.features.main.presentation.viewmodel

import android.content.Context
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tvazteca.prueba_tv_azteca_android.R
import com.tvazteca.prueba_tv_azteca_android.common.constants.Constants
import com.tvazteca.prueba_tv_azteca_android.features.main.domain.usecases.GetFilmByIdUseCase
import com.tvazteca.prueba_tv_azteca_android.features.main.presentation.ui.DetailUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.net.UnknownHostException
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    @ApplicationContext private val context: Context,
    savedStateHandle: SavedStateHandle,
    private val getFilmByIdUseCase: GetFilmByIdUseCase
) : ViewModel() {

    private val filmId: String = checkNotNull(savedStateHandle[Constants.ARG_FILM_ID]) {
        context.getString(R.string.error_film_id_required)
    }

    private val _uiState = MutableStateFlow<DetailUiState>(DetailUiState.Loading)
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    init {
        loadDetail()
    }

    /** Reintenta cargar el detalle (p. ej. desde el diálogo de sin internet). */
    fun retry() {
        loadDetail()
    }

    private fun loadDetail() {
        viewModelScope.launch {
            _uiState.value = DetailUiState.Loading
            getFilmByIdUseCase(filmId)
                .onSuccess { film ->
                    _uiState.value = DetailUiState.Success(film)
                }
                .onFailure { e ->
                    _uiState.value = DetailUiState.Error(
                        message = e.message ?: context.getString(R.string.error_load_detail),
                        isNoInternet = isNoInternetError(e)
                    )
                }
        }
    }

    private fun isNoInternetError(e: Throwable): Boolean =
        e is UnknownHostException ||
            e.cause is UnknownHostException ||
            e.message?.contains("hostname", ignoreCase = true) == true ||
            e.message?.contains("Unable to resolve host", ignoreCase = true) == true
}
