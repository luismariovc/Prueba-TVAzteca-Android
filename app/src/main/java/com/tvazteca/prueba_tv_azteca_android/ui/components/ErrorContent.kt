package com.tvazteca.prueba_tv_azteca_android.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.tvazteca.prueba_tv_azteca_android.R
import com.tvazteca.prueba_tv_azteca_android.ui.theme.Dimens

/**
 * Contenido de error centrado con mensaje y opcionalmente botón Reintentar.
 */
@Composable
fun ErrorContent(
    message: String,
    modifier: Modifier = Modifier,
    onRetry: (() -> Unit)? = null
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(Dimens.paddingLarge)
        ) {
            AppText(text = message, variant = AppTextVariant.ErrorBody)
            if (onRetry != null) {
                Button(onClick = onRetry) {
                    Text(stringResource(R.string.dialog_retry))
                }
            }
        }
    }
}
