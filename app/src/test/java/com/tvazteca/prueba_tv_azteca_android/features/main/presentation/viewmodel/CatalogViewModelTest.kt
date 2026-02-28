package com.tvazteca.prueba_tv_azteca_android.features.main.presentation.viewmodel

import android.content.Context
import com.tvazteca.prueba_tv_azteca_android.features.main.domain.models.Film
import com.tvazteca.prueba_tv_azteca_android.features.main.domain.usecases.GetFilmsUseCase
import com.tvazteca.prueba_tv_azteca_android.features.main.presentation.ui.CatalogUiState
import io.mockk.every
import io.mockk.mockk
import io.mockk.coEvery
import io.mockk.coVerify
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
class CatalogViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private val context: Context = mockk(relaxed = true)
    private lateinit var getFilmsUseCase: GetFilmsUseCase

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        getFilmsUseCase = mockk()
        every { context.getString(any()) } returns "Error"
    }

    @Test
    fun `loadCatalog emits Success when use case returns films`() = runTest {
        val films = listOf(
            Film("1", null, "Film 1", "Desc", "2020", "90")
        )
        coEvery { getFilmsUseCase() } returns Result.success(films)

        val viewModel = CatalogViewModel(context, getFilmsUseCase)
        advanceUntilIdle()

        val state = viewModel.uiState.value
        assertTrue(state is CatalogUiState.Success)
        val success = state as CatalogUiState.Success
        assertEquals(1, success.sectionAll.size)
        assertEquals("Film 1", success.sectionAll.first().title)
    }

    @Test
    fun `loadCatalog emits Error when use case fails`() = runTest {
        coEvery { getFilmsUseCase() } returns Result.failure(Exception("Network error"))

        val viewModel = CatalogViewModel(context, getFilmsUseCase)
        advanceUntilIdle()

        val state = viewModel.uiState.value
        assertTrue(state is CatalogUiState.Error)
        assertEquals("Network error", (state as CatalogUiState.Error).message)
    }

    @Test
    fun `refresh updates state when use case returns success`() = runTest {
        val films = listOf(Film("1", null, "Title", "Desc", "2020", "95"))
        coEvery { getFilmsUseCase() } returns Result.success(films)

        val viewModel = CatalogViewModel(context, getFilmsUseCase)
        advanceUntilIdle()

        coEvery { getFilmsUseCase() } returns Result.success(films)
        viewModel.refresh()
        advanceUntilIdle()

        assertTrue(viewModel.uiState.value is CatalogUiState.Success)
        coVerify(atLeast = 2) { getFilmsUseCase() }
    }
}
