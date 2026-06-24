package io.github.koalaplot.core.polar

import com.tencent.kuikly.compose.animation.core.Animatable
import com.tencent.kuikly.compose.animation.core.AnimationSpec
import com.tencent.kuikly.compose.foundation.Canvas
import com.tencent.kuikly.compose.foundation.layout.Box
import com.tencent.kuikly.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import com.tencent.kuikly.compose.ui.Modifier
import com.tencent.kuikly.compose.ui.geometry.Offset
import com.tencent.kuikly.compose.ui.geometry.Size
import com.tencent.kuikly.compose.ui.graphics.Path
import com.tencent.kuikly.compose.ui.graphics.drawscope.Stroke
import com.tencent.kuikly.compose.ui.layout.Layout
import com.tencent.kuikly.compose.ui.layout.Measurable
import com.tencent.kuikly.compose.ui.unit.Constraints
import io.github.koalaplot.core.style.AreaStyle
import io.github.koalaplot.core.style.KoalaPlotTheme
import io.github.koalaplot.core.style.LineStyle
import io.github.koalaplot.core.util.ExperimentalKoalaPlotApi
import io.github.koalaplot.core.util.drawPathCompat

/**
 * Plots a series on a [PolarGraph].
 *
 * @param data Data points to display.
 * @param lineStyle Styling for line segments that interconnect the data points. Defaults to null for no lines.
 * @param areaStyle Styling for filling the area created by lines that interconnect the data points. Defaults
 * to null for no fill. If lineStyle is null and areaStyle is not null, the area will be filled without interconnecting
 * lines.
 * @param symbols [Composable] providing for the symbol to draw at each data point. Use null, the default, for no
 * symbols.
 */
@Deprecated("Use PolarPlotSeries instead", replaceWith = ReplaceWith("PolarPlotSeries2"))
@ExperimentalKoalaPlotApi
@Composable
public fun <T> PolarGraphScope<T>.PolarPlotSeries2(
    data: List<PolarPoint<Float, T>>,
    modifier: Modifier = Modifier,
    lineStyle: LineStyle? = null,
    areaStyle: AreaStyle? = null,
    symbols: (@Composable (PolarPoint<Float, T>) -> Unit)? = null,
    animationSpec: AnimationSpec<Float> = KoalaPlotTheme.animationSpec,
) {
    PolarPlotSeries(data, modifier, lineStyle, areaStyle, { symbols?.invoke(it) }, animationSpec)
}

/**
 * Plots a series on a [PolarGraph].
 *
 * @param data Data points to display.
 * @param lineStyle Styling for line segments that interconnect the data points. Defaults to null for no lines.
 * @param areaStyle Styling for filling the area created by lines that interconnect the data points. Defaults
 * to null for no fill. If lineStyle is null and areaStyle is not null, the area will be filled without interconnecting
 * lines.
 * @param symbols [Composable] providing for the symbol to draw at each data point. Use null, the default, for no
 * symbols.
 */
@ExperimentalKoalaPlotApi
@Composable
public fun <T> PolarGraphScope<T>.PolarPlotSeries(
    data: List<PolarPoint<Float, T>>,
    modifier: Modifier = Modifier,
    lineStyle: LineStyle? = null,
    areaStyle: AreaStyle? = null,
    symbols: (@Composable (PolarPoint<Float, T>) -> Unit)? = null,
    animationSpec: AnimationSpec<Float> = KoalaPlotTheme.animationSpec,
) {
    if (data.isEmpty()) return

    // Animation scale factor
    val beta = remember(data) { Animatable(0f) }
    LaunchedEffect(data) { beta.animateTo(1f, animationSpec = animationSpec) }

    Layout(modifier = modifier, content = {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val area = Path().apply {
                val pt0 = polarToCartesian(data[0], size * beta.value)
                moveTo(pt0.x, pt0.y)
                data.forEach {
                    val pt = polarToCartesian(it, size * beta.value)
                    lineTo(pt.x, pt.y)
                }
                close()
            }
            if (areaStyle != null) {
                drawPathCompat(
                    area,
                    areaStyle.brush,
                    areaStyle.alpha,
                    colorFilter = areaStyle.colorFilter,
                    blendMode = areaStyle.blendMode,
                )
            }
            if (lineStyle != null) {
                drawPathCompat(
                    area,
                    lineStyle.brush,
                    lineStyle.alpha,
                    style = Stroke(lineStyle.strokeWidth.toPx()),
                    colorFilter = lineStyle.colorFilter,
                    blendMode = lineStyle.blendMode,
                )
            }
        }
        Symbols(data, beta.value, symbols)
    }) { measurables, constraints ->
        layout(constraints.maxWidth, constraints.maxHeight) {
            // PolarPlot positions this content with the pole at the center of the visible area
            measurables.forEach {
                it.measure(constraints).place(0, 0)
            }
        }
    }
}

@Composable
private fun <T> PolarGraphScope<T>.Symbols(
    data: List<PolarPoint<Float, T>>,
    beta: Float,
    symbol: (@Composable (PolarPoint<Float, T>) -> Unit)? = null,
) {
    if (symbol != null) {
        Layout(
            modifier = Modifier.fillMaxSize(),
            content = {
                data.indices.forEach {
                    Box { symbol.invoke(data[it]) }
                }
            },
        ) { measurables: List<Measurable>, constraints: Constraints ->
            val size = Size(constraints.maxWidth.toFloat(), constraints.maxHeight.toFloat())

            layout(constraints.maxWidth, constraints.maxHeight) {
                data.indices.forEach {
                    val p = measurables[it].measure(constraints.copy(minWidth = 0, minHeight = 0))
                    var position = polarToCartesian(data[it], size * beta)
                    position -= Offset(p.width / 2f, p.height / 2f) // position symbol on-center
                    p.place(position.x.toInt(), position.y.toInt())
                }
            }
        }
    }
}
