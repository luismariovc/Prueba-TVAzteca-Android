package com.tvazteca.prueba_tv_azteca_android.features.main.data.datasource

import com.tvazteca.prueba_tv_azteca_android.common.constants.Constants
import retrofit2.http.GET
import retrofit2.http.Path

/**
 * API REST Studio Ghibli.
 * Base URL: https://ghibliapi.vercel.app
 */
interface GhibliApiService {

    @GET(Constants.FILMS)
    suspend fun getFilms(): List<GhibliFilmDto>

    @GET(Constants.FILMS_BY_ID)
    suspend fun getFilmById(@Path(Constants.PATH_ID) id: String): GhibliFilmDto
}
