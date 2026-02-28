package com.tvazteca.prueba_tv_azteca_android.features.main.data.datasource

import com.google.gson.annotations.SerializedName

/**
 * DTO de la API Studio Ghibli: https://ghibliapi.vercel.app
 */
data class GhibliFilmDto(
    val id: String,
    val title: String,
    @SerializedName("original_title") val originalTitle: String? = null,
    @SerializedName("original_title_romanised") val originalTitleRomanised: String? = null,
    val image: String? = null,
    @SerializedName("movie_banner") val movieBanner: String? = null,
    val description: String? = null,
    val director: String? = null,
    val producer: String? = null,
    @SerializedName("release_date") val releaseDate: String? = null,
    @SerializedName("running_time") val runningTime: String? = null,
    @SerializedName("rt_score") val rtScore: String? = null
)
