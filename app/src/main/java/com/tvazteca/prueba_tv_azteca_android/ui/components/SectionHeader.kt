package com.tvazteca.prueba_tv_azteca_android.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import com.tvazteca.prueba_tv_azteca_android.ui.theme.Dimens

@Composable
fun SectionHeader(
    title: String,
    accentColor: Color,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .padding(horizontal = Dimens.paddingXl, vertical = Dimens.paddingMediumLarge)
            .clip(RoundedCornerShape(Dimens.radiusSmall))
            .background(accentColor.copy(alpha = 0.2f))
            .padding(horizontal = Dimens.paddingLarge, vertical = Dimens.paddingMedium)
    ) {
        AppText(
            text = title,
            variant = AppTextVariant.TitleLargeBold,
            color = accentColor
        )
    }
}
