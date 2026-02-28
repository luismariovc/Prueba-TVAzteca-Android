package com.tvazteca.prueba_tv_azteca_android.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.tvazteca.prueba_tv_azteca_android.ui.theme.Dimens

/**
 * Estado vacío: título y mensaje centrados.
 * Útil cuando no hay datos que mostrar (p. ej. catálogo vacío).
 */
@Composable
fun EmptyStateContent(
    title: String,
    message: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(Dimens.paddingXl),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        AppText(
            text = title,
            variant = AppTextVariant.TitleMedium,
            color = MaterialTheme.colorScheme.primary
        )
        AppText(
            text = message,
            variant = AppTextVariant.BodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = Dimens.paddingMedium)
        )
    }
}
