package com.tvazteca.prueba_tv_azteca_android.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import coil.compose.AsyncImage
import com.tvazteca.prueba_tv_azteca_android.ui.theme.Dimens

@Composable
fun FilmCard(
    imageUrl: String?,
    title: String,
    shortDescription: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    borderColor: Color? = null
) {
    val border = borderColor?.let { BorderStroke(Dimens.borderThin, it.copy(alpha = Dimens.alphaBorderFilm)) }
    Card(
        modifier = modifier
            .width(Dimens.cardWidth)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(Dimens.radiusLarge),
        colors = CardDefaults.cardColors(),
        elevation = CardDefaults.cardElevation(defaultElevation = Dimens.elevationLow),
        border = border
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            AsyncImage(
                model = imageUrl,
                contentDescription = title,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(Dimens.aspectRatioFilmPoster)
                    .background(MaterialTheme.colorScheme.surfaceVariant),
                contentScale = ContentScale.Crop
            )
            AppText(
                text = title,
                variant = AppTextVariant.TitleSmallSemiBold,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(Dimens.paddingSmallMedium)
            )
            AppText(
                text = shortDescription,
                variant = AppTextVariant.BodySmall,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(
                    horizontal = Dimens.paddingSmallMedium,
                    vertical = Dimens.paddingXs
                )
            )
        }
    }
}
