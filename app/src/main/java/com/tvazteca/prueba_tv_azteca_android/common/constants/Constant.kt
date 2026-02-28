package com.tvazteca.prueba_tv_azteca_android.common.constants

object Constants {

    //GENERAL
    const val EMPTY = ""

    // Int
    const val VALUE_0 = 0

    // Navegación / Catálogo
    const val ARG_FILM_ID = "filmId"
    const val CATALOG = "catalog"
    const val DETAIL = "detail/{$ARG_FILM_ID}"

    // API Studio Ghibli
    const val FILMS = "films"
    const val FILMS_BY_ID = "films/{id}"
    const val PATH_ID = "id"

    /** URL de video/trailer */
    const val DEFAULT_TRAILER_URL = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4"
}
