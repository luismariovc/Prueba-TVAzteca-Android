package com.tvazteca.prueba_tv_azteca_android.features.main.domain.repository

import com.tvazteca.prueba_tv_azteca_android.features.main.domain.models.Film
import com.tvazteca.prueba_tv_azteca_android.features.main.domain.models.FilmDetail

interface CatalogRepository {

    suspend fun getFilms(): Result<List<Film>>
    suspend fun getFilmById(id: String): Result<FilmDetail>
}
