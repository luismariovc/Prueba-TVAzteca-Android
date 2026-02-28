package com.tvazteca.prueba_tv_azteca_android.di

import com.tvazteca.prueba_tv_azteca_android.features.main.data.cache.InMemoryCatalogCache
import com.tvazteca.prueba_tv_azteca_android.features.main.data.datasource.CatalogRepositoryImpl
import com.tvazteca.prueba_tv_azteca_android.features.main.data.datasource.GhibliApiService
import com.tvazteca.prueba_tv_azteca_android.features.main.domain.repository.CatalogRepository
import com.tvazteca.prueba_tv_azteca_android.features.main.domain.usecases.GetFilmByIdUseCase
import com.tvazteca.prueba_tv_azteca_android.features.main.domain.usecases.GetFilmsUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object CatalogModule {

    @Provides
    @Singleton
    fun provideCatalogRepository(
        api: GhibliApiService,
        cache: InMemoryCatalogCache
    ): CatalogRepository = CatalogRepositoryImpl(api, cache)

    @Provides
    @Singleton
    fun provideGetFilmsUseCase(repository: CatalogRepository): GetFilmsUseCase =
        GetFilmsUseCase(repository)

    @Provides
    @Singleton
    fun provideGetFilmByIdUseCase(repository: CatalogRepository): GetFilmByIdUseCase =
        GetFilmByIdUseCase(repository)
}
