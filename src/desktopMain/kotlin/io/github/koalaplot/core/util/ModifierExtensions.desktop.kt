package io.github.koalaplot.core.util

import com.tencent.kuikly.compose.ui.Modifier
import com.tencent.kuikly.compose.ui.geometry.Offset
import com.tencent.kuikly.compose.ui.unit.IntSize
import io.github.koalaplot.core.gestures.GestureConfig

private const val ScrollDeltaMin = 0.75f
private const val ScrollDeltaMax = 1.25f

/**
 * See the documentation of the expected fun
 */
@ExperimentalKoalaPlotApi
@Suppress("LongParameterList") // expected
internal actual fun Modifier.onGestureInput(
    key1: Any?,
    key2: Any?,
    gestureConfig: GestureConfig,
    onZoomChange: (size: IntSize, centroid: Offset, zoom: ZoomFactor) -> Unit,
    onPanChange: (size: IntSize, pan: Offset) -> Boolean,
): Modifier = this

/**
 * Returns a normalized scroll value that can be used as a zoom value. In `Desktop`, `JS` and `wasmJS`,
 * the scroll value is considered from `0` and it must be normalized to `1` to get the zoom value.
 * The values are additionally stabilized in the range from [ScrollDeltaMin] to [ScrollDeltaMax],
 * stabilization of the value in the range is necessary only for scrolling with the mouse wheel,
 * since the resulting value can be either `-1` or `1`.
 * @param value Scroll Value
 */
internal fun normalizeScrollDeltaToZoom(value: Float): Float = (ZoomFactor.NeutralPoint - value).coerceIn(ScrollDeltaMin..ScrollDeltaMax)
