package com.tvazteca.prueba_tv_azteca_android.ui.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.material3.LocalContentColor

enum class AppTextVariant {
    HeadlineMediumBold,

    TitleLargeBold,

    TitleMedium,

    TitleSmall,

    TitleSmallSemiBold,

    BodyLarge,

    BodyMedium,

    BodySmall,

    LabelSmallBold,
    
    ErrorBody
}

@Composable
fun AppText(
    text: String,
    variant: AppTextVariant,
    modifier: Modifier = Modifier,
    color: Color? = null,
    maxLines: Int = Int.MAX_VALUE,
    overflow: TextOverflow = TextOverflow.Clip
) {
    val (style, fontWeight) = when (variant) {
        AppTextVariant.HeadlineMediumBold ->
            MaterialTheme.typography.headlineMedium to FontWeight.Bold

        AppTextVariant.TitleLargeBold ->
            MaterialTheme.typography.titleLarge to FontWeight.Bold

        AppTextVariant.TitleMedium ->
            MaterialTheme.typography.titleMedium to null

        AppTextVariant.TitleSmall ->
            MaterialTheme.typography.titleSmall to null

        AppTextVariant.TitleSmallSemiBold ->
            MaterialTheme.typography.titleSmall to FontWeight.SemiBold

        AppTextVariant.BodyLarge ->
            MaterialTheme.typography.bodyLarge to null

        AppTextVariant.BodyMedium ->
            MaterialTheme.typography.bodyMedium to null

        AppTextVariant.BodySmall ->
            MaterialTheme.typography.bodySmall to null

        AppTextVariant.LabelSmallBold ->
            MaterialTheme.typography.labelSmall to FontWeight.Bold

        AppTextVariant.ErrorBody ->
            MaterialTheme.typography.bodyLarge to null
    }
    val textColor = color ?: when (variant) {
        AppTextVariant.ErrorBody -> MaterialTheme.colorScheme.error
        else -> LocalContentColor.current
    }
    Text(
        text = text,
        style = style,
        fontWeight = fontWeight,
        color = textColor,
        maxLines = maxLines,
        overflow = overflow,
        modifier = modifier
    )
}
