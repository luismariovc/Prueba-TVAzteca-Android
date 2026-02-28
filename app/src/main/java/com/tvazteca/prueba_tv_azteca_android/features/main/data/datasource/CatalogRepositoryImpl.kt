package com.tvazteca.prueba_tv_azteca_android.features.main.data.datasource

import com.tvazteca.prueba_tv_azteca_android.common.constants.Constants.EMPTY
import com.tvazteca.prueba_tv_azteca_android.features.main.data.cache.InMemoryCatalogCache
import com.tvazteca.prueba_tv_azteca_android.features.main.domain.models.Film
import com.tvazteca.prueba_tv_azteca_android.features.main.domain.models.FilmDetail
import com.tvazteca.prueba_tv_azteca_android.features.main.domain.repository.CatalogRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.net.UnknownHostException

class CatalogRepositoryImpl(
    private val api: GhibliApiService,
    private val cache: InMemoryCatalogCache
) : CatalogRepository {

    override suspend fun getFilms(): Result<List<Film>> = withContext(Dispatchers.IO) {
        try {
            val list = api.getFilms()
            val films = list.map { it.toFilm() }
            cache.putFilms(films)
            Result.success(films)
        } catch (e: UnknownHostException) {
            cache.getFilmsStale()?.let { Result.success(it) } ?: Result.failure(e)
        } catch (e: Exception) {
            cache.getFilmsStale()?.let { Result.success(it) } ?: Result.failure(e)
        }
    }

    override suspend fun getFilmById(id: String): Result<FilmDetail> = withContext(Dispatchers.IO) {
        try {
            val dto = api.getFilmById(id)
            val detail = dto.toFilmDetail()
            cache.putFilmDetail(id, detail)
            Result.success(detail)
        } catch (e: Exception) {
            cache.getFilmByIdStale(id)?.let { Result.success(it) } ?: Result.failure(e)
        }
    }
}

private fun GhibliFilmDto.toFilm(): Film = Film(
    id = id,
    imageUrl = image,
    title = title,
    shortDescription = (description ?: EMPTY).take(MAX_SHORT_DESCRIPTION).let { desc ->
        if ((description?.length ?: 0) > MAX_SHORT_DESCRIPTION) "$desc..." else desc
    },
    releaseDate = releaseDate ?: EMPTY,
    rtScore = rtScore ?: EMPTY
)

private fun GhibliFilmDto.toFilmDetail(): FilmDetail = FilmDetail(
    id = id,
    imageUrl = image,
    movieBannerUrl = movieBanner,
    title = title,
    originalTitle = originalTitle,
    description = description ?: EMPTY,
    director = director ?: EMPTY,
    producer = producer ?: EMPTY,
    releaseDate = releaseDate ?: EMPTY,
    runningTime = runningTime ?: EMPTY,
    rtScore = rtScore ?: EMPTY,
    trailerUrl = null
)

private const val MAX_SHORT_DESCRIPTION = 120
