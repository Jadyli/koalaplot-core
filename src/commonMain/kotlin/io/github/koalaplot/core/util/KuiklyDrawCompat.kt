package io.github.koalaplot.core.util

import com.tencent.kuikly.compose.ui.geometry.Offset
import com.tencent.kuikly.compose.ui.geometry.Size
import com.tencent.kuikly.compose.ui.graphics.BlendMode
import com.tencent.kuikly.compose.ui.graphics.Brush
import com.tencent.kuikly.compose.ui.graphics.Color
import com.tencent.kuikly.compose.ui.graphics.ColorFilter
import com.tencent.kuikly.compose.ui.graphics.Path
import com.tencent.kuikly.compose.ui.graphics.StrokeCap
import com.tencent.kuikly.compose.ui.graphics.drawscope.DrawScope
import com.tencent.kuikly.compose.ui.graphics.drawscope.DrawStyle
import com.tencent.kuikly.compose.ui.graphics.drawscope.Fill
import com.tencent.kuikly.compose.ui.graphics.drawscope.Stroke
import io.github.koalaplot.core.style.PathEffect

internal fun DrawScope.drawLineCompat(
    brush: Brush,
    start: Offset,
    end: Offset,
    strokeWidth: Float = Stroke.HairlineWidth,
    cap: StrokeCap = Stroke.DefaultCap,
    pathEffect: PathEffect? = null,
    alpha: Float = 1f,
    colorFilter: ColorFilter? = null,
    blendMode: BlendMode = BlendMode.SrcOver,
) {
    ignoreUnsupportedDrawOptions(pathEffect, colorFilter, blendMode)
    drawLine(
        brush = brush,
        start = start,
        end = end,
        strokeWidth = strokeWidth,
        cap = cap,
        alpha = alpha,
    )
}

internal fun DrawScope.drawLineCompat(
    color: Color,
    start: Offset,
    end: Offset,
    strokeWidth: Float = Stroke.HairlineWidth,
    cap: StrokeCap = Stroke.DefaultCap,
    pathEffect: PathEffect? = null,
    alpha: Float = 1f,
    colorFilter: ColorFilter? = null,
    blendMode: BlendMode = BlendMode.SrcOver,
) {
    ignoreUnsupportedDrawOptions(pathEffect, colorFilter, blendMode)
    drawLine(
        color = color,
        start = start,
        end = end,
        strokeWidth = strokeWidth,
        cap = cap,
        alpha = alpha,
    )
}

internal fun DrawScope.drawCircleCompat(
    brush: Brush,
    radius: Float,
    center: Offset,
    alpha: Float = 1f,
    style: DrawStyle = Fill,
    colorFilter: ColorFilter? = null,
    blendMode: BlendMode = BlendMode.SrcOver,
) {
    ignoreUnsupportedDrawOptions(null, colorFilter, blendMode)
    drawCircle(
        brush = brush,
        radius = radius,
        center = center,
        alpha = alpha,
        style = style,
    )
}

internal fun DrawScope.drawPathCompat(
    path: Path,
    brush: Brush,
    alpha: Float = 1f,
    style: DrawStyle = Fill,
    colorFilter: ColorFilter? = null,
    blendMode: BlendMode = BlendMode.SrcOver,
) {
    ignoreUnsupportedDrawOptions(null, colorFilter, blendMode)
    drawPath(
        path = path,
        brush = brush,
        alpha = alpha,
        style = style,
    )
}

internal fun DrawScope.drawPathCompat(
    path: Path,
    color: Color,
    alpha: Float = 1f,
    style: DrawStyle = Fill,
    colorFilter: ColorFilter? = null,
    blendMode: BlendMode = BlendMode.SrcOver,
) {
    ignoreUnsupportedDrawOptions(null, colorFilter, blendMode)
    drawPath(
        path = path,
        color = color,
        alpha = alpha,
        style = style,
    )
}

internal fun DrawScope.drawRectCompat(
    brush: Brush,
    topLeft: Offset = Offset.Zero,
    size: Size = this.size,
    alpha: Float = 1f,
    style: DrawStyle = Fill,
    colorFilter: ColorFilter? = null,
    blendMode: BlendMode = BlendMode.SrcOver,
) {
    ignoreUnsupportedDrawOptions(null, colorFilter, blendMode)
    drawRect(
        brush = brush,
        topLeft = topLeft,
        size = size,
        alpha = alpha,
        style = style,
    )
}

internal fun DrawScope.drawRectCompat(
    color: Color,
    topLeft: Offset = Offset.Zero,
    size: Size = this.size,
    alpha: Float = 1f,
    style: DrawStyle = Fill,
    colorFilter: ColorFilter? = null,
    blendMode: BlendMode = BlendMode.SrcOver,
) {
    ignoreUnsupportedDrawOptions(null, colorFilter, blendMode)
    drawRect(
        color = color,
        topLeft = topLeft,
        size = size,
        alpha = alpha,
        style = style,
    )
}

private fun ignoreUnsupportedDrawOptions(
    pathEffect: PathEffect?,
    colorFilter: ColorFilter?,
    blendMode: BlendMode,
) {
    pathEffect
    colorFilter
    blendMode
}
