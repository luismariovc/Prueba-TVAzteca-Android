package com.tvazteca.prueba_tv_azteca_android.features.main.presentation.viewmodel

import android.content.Context
import androidx.lifecycle.SavedStateHandle
import com.tvazteca.prueba_tv_azteca_android.common.constants.Constants
import com.tvazteca.prueba_tv_azteca_android.features.main.domain.models.FilmDetail
import com.tvazteca.prueba_tv_azteca_android.features.main.domain.usecases.GetFilmByIdUseCase
import com.tvazteca.prueba_tv_azteca_android.features.main.presentation.ui.DetailUiState
import io.mockk.every
import io.mockk.mockk
import io.mockk.coEvery
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlinx.coroutines.Dispatchers
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class DetailViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private val context: Context = mockk(relaxed = true)
    private lateinit var getFilmByIdUseCase: GetFilmByIdUseCase

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        getFilmByIdUseCase = mockk()
        every { context.getString(any()) } returns "Error"
    }

    @Test
    fun `loadDetail emits Success when use case returns film`() = runTest {
        val filmId = "film-1"
        val savedStateHandle = SavedStateHandle(mapOf(Constants.ARG_FILM_ID to filmId))
        val film = FilmDetail(
            id = filmId,
            imageUrl = null,
            movieBannerUrl = null,
            title = "Test Film",
            originalTitle = null,
            description = "Desc",
            director = "Director",
            producer = "Producer",
            releaseDate = "2020",
            runningTime = "120",
            rtScore = "90"
        )
        coEvery { getFilmByIdUseCase(filmId) } returns Result.success(film)

        val viewModel = DetailViewModel(context, savedStateHandle, getFilmByIdUseCase)
        advanceUntilIdle()

        val state = viewModel.uiState.value
        assertTrue(state is DetailUiState.Success)
        assertEquals("Test Film", (state as DetailUiState.Success).film.title)
        assertEquals(filmId, state.film.id)
    }

    @Test
    fun `loadDetail emits Error when use case fails`() = runTest {
        val filmId = "film-1"
        val savedStateHandle = SavedStateHandle(mapOf(Constants.ARG_FILM_ID to filmId))
        coEvery { getFilmByIdUseCase(filmId) } returns Result.failure(Exception("Not found"))

        val viewModel = DetailViewModel(context, savedStateHandle, getFilmByIdUseCase)
        advanceUntilIdle()

        val state = viewModel.uiState.value
        assertTrue(state is DetailUiState.Error)
        assertEquals("Not found", (state as DetailUiState.Error).message)
    }
}
