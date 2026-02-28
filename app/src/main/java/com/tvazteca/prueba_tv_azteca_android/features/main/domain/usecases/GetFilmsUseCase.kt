package com.tvazteca.prueba_tv_azteca_android.features.main.domain.usecases

import com.tvazteca.prueba_tv_azteca_android.features.main.domain.models.Film
import com.tvazteca.prueba_tv_azteca_android.features.main.domain.repository.CatalogRepository

class GetFilmsUseCase(
    private val repository: CatalogRepository
) {

    suspend operator fun invoke(): Result<List<Film>> = repository.getFilms()
}
