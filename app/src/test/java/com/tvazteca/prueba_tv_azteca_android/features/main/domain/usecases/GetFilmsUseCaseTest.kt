package com.tvazteca.prueba_tv_azteca_android.features.main.domain.usecases

import com.tvazteca.prueba_tv_azteca_android.features.main.domain.models.Film
import com.tvazteca.prueba_tv_azteca_android.features.main.domain.repository.CatalogRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class GetFilmsUseCaseTest {

    private lateinit var repository: CatalogRepository
    private lateinit var useCase: GetFilmsUseCase

    @Before
    fun setUp() {
        repository = mockk()
        useCase = GetFilmsUseCase(repository)
    }

    @Test
    fun `invoke returns success when repository returns films`() = runTest {
        val films = listOf(
            Film(
                id = "1",
                imageUrl = null,
                title = "Film 1",
                shortDescription = "Desc 1",
                releaseDate = "2020",
                rtScore = "90"
            )
        )
        coEvery { repository.getFilms() } returns Result.success(films)

        val result = useCase()

        assertEquals(Result.success(films), result)
        coVerify(exactly = 1) { repository.getFilms() }
    }

    @Test
    fun `invoke returns failure when repository fails`() = runTest {
        val error = Exception("Network error")
        coEvery { repository.getFilms() } returns Result.failure(error)

        val result = useCase()

        assert(result.isFailure)
        assertEquals(error, result.exceptionOrNull())
        coVerify(exactly = 1) { repository.getFilms() }
    }
}
