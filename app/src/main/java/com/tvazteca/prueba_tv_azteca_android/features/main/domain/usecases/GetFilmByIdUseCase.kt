package com.tvazteca.prueba_tv_azteca_android.features.main.domain.usecases

import com.tvazteca.prueba_tv_azteca_android.features.main.domain.models.FilmDetail
import com.tvazteca.prueba_tv_azteca_android.features.main.domain.repository.CatalogRepository

class GetFilmByIdUseCase(
    private val repository: CatalogRepository
) {

    suspend operator fun invoke(id: String): Result<FilmDetail> = repository.getFilmById(id)
}
