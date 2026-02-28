package com.tvazteca.prueba_tv_azteca_android.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import com.tvazteca.prueba_tv_azteca_android.ui.theme.Dimens

@Composable
fun InfoChip(
    label: String,
    value: String,
    accentColor: Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(Dimens.radiusMedium))
            .background(accentColor.copy(alpha = 0.2f))
            .padding(horizontal = Dimens.paddingLarge, vertical = Dimens.paddingMedium)
    ) {
        AppText(
            text = label,
            variant = AppTextVariant.LabelSmallBold,
            color = accentColor
        )
        AppText(
            text = value,
            variant = AppTextVariant.BodyMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}
