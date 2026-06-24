package io.github.koalaplot.core.util

import com.tencent.kuikly.compose.ui.Modifier
import com.tencent.kuikly.compose.ui.geometry.Offset
import com.tencent.kuikly.compose.ui.unit.IntSize
import io.github.koalaplot.core.gestures.GestureConfig

/**
 * See the documentation of the expected fun.
 *
 * OHOS gesture input is intentionally disabled for now. This matches the
 * current Android/iOS migration fallback and keeps chart rendering available
 * while native gesture behavior is adapted separately.
 */
@Suppress("LongParameterList") // expected
internal actual fun Modifier.onGestureInput(
    key1: Any?,
    key2: Any?,
    gestureConfig: GestureConfig,
    onZoomChange: (size: IntSize, centroid: Offset, zoom: ZoomFactor) -> Unit,
    onPanChange: (size: IntSize, pan: Offset) -> Boolean,
): Modifier = this
