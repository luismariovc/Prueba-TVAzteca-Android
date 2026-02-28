package com.tvazteca.prueba_tv_azteca_android.features.main.presentation.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.stringResource
import com.tvazteca.prueba_tv_azteca_android.R
import com.tvazteca.prueba_tv_azteca_android.features.main.domain.models.Film
import com.tvazteca.prueba_tv_azteca_android.ui.theme.Dimens
import com.tvazteca.prueba_tv_azteca_android.features.main.presentation.viewmodel.CatalogViewModel
import com.tvazteca.prueba_tv_azteca_android.ui.components.CarouselCard
import com.tvazteca.prueba_tv_azteca_android.ui.components.EmptyStateContent
import com.tvazteca.prueba_tv_azteca_android.ui.components.ErrorContent
import com.tvazteca.prueba_tv_azteca_android.ui.components.FilmCard
import com.tvazteca.prueba_tv_azteca_android.ui.components.LoadingContent
import com.tvazteca.prueba_tv_azteca_android.ui.components.SectionHeader
import com.tvazteca.prueba_tv_azteca_android.ui.theme.Amber
import com.tvazteca.prueba_tv_azteca_android.ui.theme.Coral
import com.tvazteca.prueba_tv_azteca_android.ui.theme.SkyBlue
import com.tvazteca.prueba_tv_azteca_android.ui.theme.Teal

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CatalogScreen(
    viewModel: CatalogViewModel,
    onFilmClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()
    val isRefreshing by viewModel.isRefreshing.collectAsState()

    when (val state = uiState) {
        is CatalogUiState.Loading -> LoadingContent(modifier = modifier)
        is CatalogUiState.Error -> {
            if (state.isNoInternet) {
                AlertDialog(
                    onDismissRequest = { },
                    title = { Text(stringResource(R.string.dialog_no_internet_title)) },
                    text = { Text(stringResource(R.string.dialog_no_internet_message)) },
                    confirmButton = {
                        TextButton(onClick = { viewModel.loadCatalog() }) {
                            Text(stringResource(R.string.dialog_retry))
                        }
                    }
                )
            }
            PullToRefreshBox(
                isRefreshing = isRefreshing,
                onRefresh = { viewModel.refresh() },
                modifier = modifier.fillMaxSize()
            ) {
                if (state.isNoInternet) {
                    Box(modifier = Modifier.fillMaxSize())
                } else {
                    ErrorContent(
                        message = state.message,
                        modifier = Modifier.fillMaxSize(),
                        onRetry = { viewModel.loadCatalog() }
                    )
                }
            }
        }
        is CatalogUiState.Success -> {
            val isEmpty = state.carouselItems.isEmpty() &&
                state.sectionNew.isEmpty() &&
                state.sectionPopular.isEmpty() &&
                state.sectionAll.isEmpty()
            if (isEmpty) {
                PullToRefreshBox(
                    isRefreshing = isRefreshing,
                    onRefresh = { viewModel.refresh() },
                    modifier = modifier.fillMaxSize()
                ) {
                    EmptyStateContent(
                        title = stringResource(R.string.empty_catalog_title),
                        message = stringResource(R.string.empty_catalog_message),
                        modifier = Modifier.fillMaxSize()
                    )
                }
            } else {
                PullToRefreshBox(
                    isRefreshing = isRefreshing,
                    onRefresh = { viewModel.refresh() },
                    modifier = modifier.fillMaxSize()
                ) {
                    CatalogContent(
                        carouselItems = state.carouselItems,
                        sectionNew = state.sectionNew,
                        sectionPopular = state.sectionPopular,
                        sectionAll = state.sectionAll,
                        onFilmClick = onFilmClick,
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
    }
}

@Composable
private fun CatalogContent(
    carouselItems: List<Film>,
    sectionNew: List<Film>,
    sectionPopular: List<Film>,
    sectionAll: List<Film>,
    onFilmClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.primaryContainer.copy(alpha = Dimens.alphaContainerTint),
                        MaterialTheme.colorScheme.surface
                    )
                )
            )
    ) {
        if (carouselItems.isNotEmpty()) {
            SectionHeader(title = stringResource(R.string.section_destacados), accentColor = Coral)
            LazyRow(
                contentPadding = PaddingValues(horizontal = Dimens.paddingXl, vertical = Dimens.paddingMedium),
                horizontalArrangement = Arrangement.spacedBy(Dimens.spacingMedium)
            ) {
                items(carouselItems, key = { it.id }) { film ->
                    CarouselCard(
                        imageUrl = film.imageUrl,
                        title = film.title,
                        onClick = { onFilmClick(film.id) },
                        borderColor = Coral
                    )
                }
            }
        }

        if (sectionNew.isNotEmpty()) {
            SectionHeader(title = stringResource(R.string.section_nuevos), accentColor = Teal)
            SectionRow(films = sectionNew, onFilmClick = onFilmClick)
        }

        if (sectionPopular.isNotEmpty()) {
            SectionHeader(title = stringResource(R.string.section_populares), accentColor = Amber)
            SectionRow(films = sectionPopular, onFilmClick = onFilmClick)
        }

        if (sectionAll.isNotEmpty()) {
            SectionHeader(title = stringResource(R.string.section_todos), accentColor = SkyBlue)
            SectionRow(films = sectionAll, onFilmClick = onFilmClick)
        }
    }
}

@Composable
private fun SectionRow(
    films: List<Film>,
    onFilmClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyRow(
        contentPadding = PaddingValues(horizontal = Dimens.paddingXl, vertical = Dimens.paddingMedium),
        horizontalArrangement = Arrangement.spacedBy(Dimens.spacingMedium)
    ) {
        items(films, key = { it.id }) { film ->
            FilmCard(
                imageUrl = film.imageUrl,
                title = film.title,
                shortDescription = film.shortDescription,
                onClick = { onFilmClick(film.id) },
                borderColor = Teal
            )
        }
    }
}
