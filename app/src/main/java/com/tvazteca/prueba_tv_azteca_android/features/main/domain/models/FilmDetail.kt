package com.tvazteca.prueba_tv_azteca_android.features.main.domain.models

/**
 * Información completa de una película para la pantalla de detalle.
 * [trailerUrl] opcional; si es null se usa una URL por defecto en el reproductor.
 */
data class FilmDetail(
    val id: String,
    val imageUrl: String?,
    val movieBannerUrl: String?,
    val title: String,
    val originalTitle: String?,
    val description: String,
    val director: String,
    val producer: String,
    val releaseDate: String,
    val runningTime: String,
    val rtScore: String,
    val trailerUrl: String? = null
)
