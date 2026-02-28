package com.tvazteca.prueba_tv_azteca_android.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import com.tvazteca.prueba_tv_azteca_android.ui.theme.Dimens

@Composable
fun HighlightedText(
    text: String,
    backgroundColor: Color,
    modifier: Modifier = Modifier
) {
    AppText(
        text = text,
        variant = AppTextVariant.BodyMedium,
        modifier = modifier
            .clip(RoundedCornerShape(Dimens.radiusSmall))
            .background(backgroundColor.copy(alpha = 0.15f))
            .padding(Dimens.paddingMediumLarge)
    )
}
