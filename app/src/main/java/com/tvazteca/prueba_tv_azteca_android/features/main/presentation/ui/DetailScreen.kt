package com.tvazteca.prueba_tv_azteca_android.features.main.presentation.ui

import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import com.tvazteca.prueba_tv_azteca_android.R
import coil.compose.AsyncImage
import com.tvazteca.prueba_tv_azteca_android.ui.theme.Dimens
import com.tvazteca.prueba_tv_azteca_android.features.main.domain.models.FilmDetail
import com.tvazteca.prueba_tv_azteca_android.features.main.presentation.viewmodel.DetailViewModel
import com.tvazteca.prueba_tv_azteca_android.ui.components.AppText
import com.tvazteca.prueba_tv_azteca_android.ui.components.AppTextVariant
import com.tvazteca.prueba_tv_azteca_android.ui.components.ErrorContent
import com.tvazteca.prueba_tv_azteca_android.ui.components.HighlightedText
import com.tvazteca.prueba_tv_azteca_android.ui.components.InfoChip
import com.tvazteca.prueba_tv_azteca_android.ui.components.LoadingContent
import com.tvazteca.prueba_tv_azteca_android.ui.components.TrailerPlayer
import com.tvazteca.prueba_tv_azteca_android.common.constants.Constants
import com.tvazteca.prueba_tv_azteca_android.ui.theme.Amber
import com.tvazteca.prueba_tv_azteca_android.ui.theme.Coral
import com.tvazteca.prueba_tv_azteca_android.ui.theme.Teal

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    viewModel: DetailViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()
    val toolbarTitle = when (val state = uiState) {
        is DetailUiState.Success -> state.film.title
        else -> stringResource(R.string.detail_title)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(toolbarTitle, maxLines = 1) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.back_content_description)
                        )
                    }
                }
            )
        },
        modifier = modifier
    ) { paddingValues ->
        val contentModifier = Modifier.padding(paddingValues)
        when (val state = uiState) {
            is DetailUiState.Loading -> LoadingContent(modifier = contentModifier)
            is DetailUiState.Error -> {
                if (state.isNoInternet) {
                    AlertDialog(
                        onDismissRequest = { },
                        title = { Text(stringResource(R.string.dialog_no_internet_title)) },
                        text = { Text(stringResource(R.string.dialog_no_internet_message)) },
                        confirmButton = {
                            TextButton(onClick = { viewModel.retry() }) {
                                Text(stringResource(R.string.dialog_retry))
                            }
                        }
                    )
                }
                if (state.isNoInternet) {
                    Box(modifier = Modifier.fillMaxSize())
                } else {
                    ErrorContent(
                        message = state.message,
                        modifier = contentModifier,
                        onRetry = { viewModel.retry() }
                    )
                }
            }
            is DetailUiState.Success -> DetailContent(film = state.film, modifier = contentModifier)
        }
    }
}

@Composable
private fun DetailContent(
    film: FilmDetail,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(
                androidx.compose.ui.graphics.Brush.verticalGradient(
                    colors = listOf(
                        Teal.copy(alpha = Dimens.alphaDetailBackground),
                        MaterialTheme.colorScheme.surface
                    )
                )
            )
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(Dimens.paddingXl),
            shape = RoundedCornerShape(Dimens.radiusXl),
            colors = CardDefaults.cardColors(),
            elevation = CardDefaults.cardElevation(defaultElevation = Dimens.elevationMedium)
        ) {
            AsyncImage(
                model = film.movieBannerUrl ?: film.imageUrl,
                contentDescription = film.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(Dimens.aspectRatioDetailBanner)
                    .background(MaterialTheme.colorScheme.surfaceVariant),
                contentScale = ContentScale.Crop
            )
        }

        AppText(
            text = stringResource(R.string.label_trailer),
            variant = AppTextVariant.TitleSmallSemiBold,
            modifier = Modifier.padding(horizontal = Dimens.paddingXl, vertical = Dimens.paddingSmall)
        )
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = Dimens.paddingXl, vertical = Dimens.paddingSmall),
            shape = RoundedCornerShape(Dimens.radiusLarge),
            colors = CardDefaults.cardColors(),
            elevation = CardDefaults.cardElevation(defaultElevation = Dimens.elevationLow)
        ) {
            TrailerPlayer(
                videoUrl = film.trailerUrl ?: Constants.DEFAULT_TRAILER_URL,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f / 9f)
            )
        }

        Column(modifier = Modifier.padding(horizontal = Dimens.paddingXl, vertical = Dimens.paddingMedium)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
            ) {
                AppText(
                    text = film.title,
                    variant = AppTextVariant.HeadlineMediumBold,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.weight(1f)
                )
                val context = LocalContext.current
                val shareSubject = stringResource(R.string.share_film_subject, film.title)
                val shareText = stringResource(
                    R.string.share_film_text,
                    film.title,
                    film.releaseDate,
                    film.description.take(200).let { if (film.description.length > 200) "$it…" else it }
                )
                FilledTonalButton(
                    onClick = {
                        val intent = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(Intent.EXTRA_SUBJECT, shareSubject)
                            putExtra(Intent.EXTRA_TEXT, shareText)
                        }
                        context.startActivity(Intent.createChooser(intent, null))
                    }
                ) {
                    AppText(
                        text = stringResource(R.string.action_share),
                        variant = AppTextVariant.LabelSmallBold
                    )
                }
            }
            film.originalTitle?.takeIf { it.isNotBlank() }?.let { original ->
                AppText(
                    text = original,
                    variant = AppTextVariant.TitleMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = Dimens.paddingSmall)
                )
            }

            Row(
                modifier = Modifier.padding(top = Dimens.paddingLarge),
                horizontalArrangement = Arrangement.spacedBy(Dimens.spacingMedium)
            ) {
                InfoChip(label = stringResource(R.string.label_year), value = film.releaseDate, accentColor = Teal)
                InfoChip(label = stringResource(R.string.label_duration), value = stringResource(R.string.duration_min, film.runningTime), accentColor = Coral)
                InfoChip(label = stringResource(R.string.label_score), value = film.rtScore, accentColor = Amber)
            }

            HighlightedText(
                text = stringResource(R.string.director_label, film.director),
                backgroundColor = Coral,
                modifier = Modifier.padding(top = Dimens.paddingLarge)
            )
            HighlightedText(
                text = stringResource(R.string.producer_label, film.producer),
                backgroundColor = Teal,
                modifier = Modifier.padding(top = Dimens.paddingSmallMedium)
            )

            AppText(
                text = film.description,
                variant = AppTextVariant.BodyLarge,
                modifier = Modifier.padding(top = Dimens.paddingXl)
            )
        }
    }
}
