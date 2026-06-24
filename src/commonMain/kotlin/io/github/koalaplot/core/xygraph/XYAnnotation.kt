package io.github.koalaplot.core.xygraph

import com.tencent.kuikly.compose.foundation.Canvas
import com.tencent.kuikly.compose.foundation.layout.Box
import com.tencent.kuikly.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import com.tencent.kuikly.compose.ui.Modifier
import com.tencent.kuikly.compose.ui.geometry.Offset
import com.tencent.kuikly.compose.ui.geometry.Size
import com.tencent.kuikly.compose.ui.layout.Layout
import com.tencent.kuikly.compose.ui.layout.Measurable
import com.tencent.kuikly.compose.ui.unit.Constraints
import io.github.koalaplot.core.style.LineStyle
import io.github.koalaplot.core.util.drawLineCompat

/**
 * Places a [Composable] as an annotation on an [XYGraph] with the [Composable]'s
 * [anchorPoint] placed at the provided [location].
 */
@Composable
public fun <X, Y> XYGraphScope<X, Y>.XYAnnotation(
    location: Point<X, Y>,
    anchorPoint: AnchorPoint,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    Layout(
        modifier = modifier.fillMaxSize(),
        content = {
            Box { content() }
        },
    ) { measurables: List<Measurable>, constraints: Constraints ->
        layout(constraints.maxWidth, constraints.maxHeight) {
            val size = Size(constraints.maxWidth.toFloat(), constraints.maxHeight.toFloat())
            val p = measurables[0].measure(constraints.copy(minWidth = 0, minHeight = 0))

            val position = scale(location, size) + when (anchorPoint) {
                is AnchorPoint.BottomCenter -> Offset(-p.width / 2f, -p.height.toFloat())
                is AnchorPoint.BottomLeft -> Offset(0f, -p.height.toFloat())
                is AnchorPoint.BottomRight -> Offset(-p.width.toFloat(), -p.height.toFloat())
                is AnchorPoint.Center -> Offset(-p.width / 2f, -p.height / 2f)
                is AnchorPoint.LeftMiddle -> Offset(0f, -p.height / 2f)
                is AnchorPoint.TopCenter -> Offset(-p.width / 2f, 0f)
                is AnchorPoint.TopLeft -> Offset(0f, 0f)
                is AnchorPoint.TopRight -> Offset(-p.width.toFloat(), 0f)
                is AnchorPoint.RightMiddle -> Offset(-p.width.toFloat(), -p.height / 2f)
            }

            p.place(position.x.toInt(), position.y.toInt())
        }
    }
}

/**
 * Places a vertical line marker on the plot at the specified x-axis [location] styled using the provided [lineStyle].
 */
@Composable
public fun <X, Y> XYGraphScope<X, Y>.VerticalLineAnnotation(
    location: X,
    lineStyle: LineStyle,
    modifier: Modifier = Modifier,
) {
    Canvas(modifier = modifier.fillMaxSize()) {
        val x = xAxisModel.computeOffset(location) * size.width

        drawLineCompat(
            brush = lineStyle.brush,
            start = Offset(x, 0f),
            end = Offset(x, size.height),
            strokeWidth = lineStyle.strokeWidth.toPx(),
            pathEffect = lineStyle.pathEffect,
            alpha = lineStyle.alpha,
            colorFilter = lineStyle.colorFilter,
            blendMode = lineStyle.blendMode,
        )
    }
}

/**
 * Places a vertical line marker on the plot at the specified x-axis [location] styled using the provided [lineStyle].
 */
@Composable
public fun <X, Y> XYGraphScope<X, Y>.HorizontalLineAnnotation(
    location: Y,
    lineStyle: LineStyle,
    modifier: Modifier = Modifier,
) {
    Canvas(modifier = modifier.fillMaxSize()) {
        val y = yAxisModel.computeOffset(location) * size.height

        drawLineCompat(
            brush = lineStyle.brush,
            start = Offset(0f, size.height - y),
            end = Offset(size.width, size.height - y),
            strokeWidth = lineStyle.strokeWidth.toPx(),
            pathEffect = lineStyle.pathEffect,
            alpha = lineStyle.alpha,
            colorFilter = lineStyle.colorFilter,
            blendMode = lineStyle.blendMode,
        )
    }
}
