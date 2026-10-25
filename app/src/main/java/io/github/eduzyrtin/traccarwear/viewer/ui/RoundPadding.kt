package io.github.eduzyrtin.traccarwear.viewer.ui

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.dp

/**
 * Margen de la lista para pantallas redondas: el primer elemento queda por debajo de la hora y el último
 * se puede subir hasta quedar entero dentro del círculo, sin que el borde lo recorte.
 */
@Composable
fun PaddingValues.roundSafe(): PaddingValues {
    val direction = LocalLayoutDirection.current
    val height = LocalConfiguration.current.screenHeightDp.dp
    return PaddingValues(
        start = calculateLeftPadding(direction).coerceAtLeast(height * 0.06f),
        top = calculateTopPadding().coerceAtLeast(height * 0.2f),
        end = calculateRightPadding(direction).coerceAtLeast(height * 0.06f),
        bottom = calculateBottomPadding().coerceAtLeast(height * 0.28f),
    )
}
