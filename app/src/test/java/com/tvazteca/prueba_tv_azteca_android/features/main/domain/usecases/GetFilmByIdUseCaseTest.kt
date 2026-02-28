package com.tvazteca.prueba_tv_azteca_android.features.main.domain.usecases

import com.tvazteca.prueba_tv_azteca_android.features.main.domain.models.FilmDetail
import com.tvazteca.prueba_tv_azteca_android.features.main.domain.repository.CatalogRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class GetFilmByIdUseCaseTest {

    private lateinit var repository: CatalogRepository
    private lateinit var useCase: GetFilmByIdUseCase

    @Before
    fun setUp() {
        repository = mockk()
        useCase = GetFilmByIdUseCase(repository)
    }

    @Test
    fun `invoke returns success when repository returns film`() = runTest {
        val filmId = "abc123"
        val film = FilmDetail(
            id = filmId,
            imageUrl = null,
            movieBannerUrl = null,
            title = "Test Film",
            originalTitle = null,
            description = "Description",
            director = "Director",
            producer = "Producer",
            releaseDate = "2020",
            runningTime = "120",
            rtScore = "95"
        )
        coEvery { repository.getFilmById(filmId) } returns Result.success(film)

        val result = useCase(filmId)

        assertEquals(Result.success(film), result)
        coVerify(exactly = 1) { repository.getFilmById(filmId) }
    }

    @Test
    fun `invoke returns failure when repository fails`() = runTest {
        val filmId = "abc123"
        val error = Exception("Not found")
        coEvery { repository.getFilmById(filmId) } returns Result.failure(error)

        val result = useCase(filmId)

        assert(result.isFailure)
        assertEquals(error, result.exceptionOrNull())
        coVerify(exactly = 1) { repository.getFilmById(filmId) }
    }
}
