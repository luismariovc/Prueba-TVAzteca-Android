package com.tvazteca.prueba_tv_azteca_android.features.main.data.cache

import com.tvazteca.prueba_tv_azteca_android.features.main.domain.models.Film
import com.tvazteca.prueba_tv_azteca_android.features.main.domain.models.FilmDetail
import java.util.concurrent.ConcurrentHashMap
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Caché simple en memoria para catálogo y detalle de películas.
 * Se usa como fallback cuando la API falla y para evitar peticiones repetidas en poco tiempo.
 * TTL opcional: tras [cacheValidityMs] se considera expirada (pero se sigue devolviendo en fallo de red).
 */
@Singleton
class InMemoryCatalogCache @Inject constructor() {

    @Volatile
    private var cachedFilms: List<Film>? = null

    @Volatile
    private var filmsCachedAt: Long = 0L

    private val detailsCache = ConcurrentHashMap<String, FilmDetail>()
    private val detailsCachedAt = ConcurrentHashMap<String, Long>()

    @Volatile
    private var cacheValidityMs: Long = CACHE_VALIDITY_MS

    fun getFilms(): List<Film>? {
        val list = cachedFilms ?: return null
        if (isFilmsCacheExpired()) return null
        return list
    }

    fun getFilmById(id: String): FilmDetail? {
        val detail = detailsCache[id] ?: return null
        if (isDetailCacheExpired(id)) return null
        return detail
    }

    /** Devuelve el listado cacheado aunque esté expirado (útil cuando no hay red). */
    fun getFilmsStale(): List<Film>? = cachedFilms

    /** Devuelve el detalle cacheado aunque esté expirado (útil cuando no hay red). */
    fun getFilmByIdStale(id: String): FilmDetail? = detailsCache[id]

    fun putFilms(films: List<Film>) {
        cachedFilms = films
        filmsCachedAt = System.currentTimeMillis()
    }

    fun putFilmDetail(id: String, detail: FilmDetail) {
        detailsCache[id] = detail
        detailsCachedAt[id] = System.currentTimeMillis()
    }

    fun clear() {
        cachedFilms = null
        filmsCachedAt = 0L
        detailsCache.clear()
        detailsCachedAt.clear()
    }

    private fun isFilmsCacheExpired(): Boolean =
        (System.currentTimeMillis() - filmsCachedAt) > cacheValidityMs

    private fun isDetailCacheExpired(id: String): Boolean {
        val at = detailsCachedAt[id] ?: return true
        return (System.currentTimeMillis() - at) > cacheValidityMs
    }

    companion object {
        private const val CACHE_VALIDITY_MS = 5 * 60 * 1000L // 5 minutos
    }
}
