package com.tvazteca.prueba_tv_azteca_android.features.main.domain.models

/**
 * Elemento de catálogo para listados: imagen, título y descripción corta.
 * releaseDate y rtScore permiten ordenar secciones (Nuevos, Populares).
 */
data class Film(
    val id: String,
    val imageUrl: String?,
    val title: String,
    val shortDescription: String,
    val releaseDate: String = "",
    val rtScore: String = ""
)
