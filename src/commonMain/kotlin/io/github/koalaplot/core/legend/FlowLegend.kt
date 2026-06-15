package io.github.koalaplot.core.legend

import com.tencent.kuikly.compose.foundation.layout.Box
import com.tencent.kuikly.compose.foundation.layout.Row
import com.tencent.kuikly.compose.foundation.layout.Spacer
import com.tencent.kuikly.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import com.tencent.kuikly.compose.ui.Alignment
import com.tencent.kuikly.compose.ui.Modifier
import com.tencent.kuikly.compose.ui.draw.clipToBounds
import com.tencent.kuikly.compose.ui.layout.Layout
import com.tencent.kuikly.compose.ui.layout.Placeable
import com.tencent.kuikly.compose.ui.unit.Constraints
import com.tencent.kuikly.compose.ui.unit.Density
import com.tencent.kuikly.compose.ui.unit.Dp
import com.tencent.kuikly.compose.ui.unit.IntSize
import io.github.koalaplot.core.style.KoalaPlotTheme
import kotlin.math.max

/**
 * A flow layout type of legend where each entry will take as much horizontal space as it requires,
 * up to the maximum width of the component. Multiple legend entries will be placed in the same
 * row until all horizontal space is consumed.
 */
@Deprecated(
    "Use FlowLegend",
    replaceWith = ReplaceWith("FlowLegend(itemCount, modifier, symbol, label, symbolGap, columnGap, rowGap)"),
)
@Composable
public fun FlowLegend2(
    itemCount: Int,
    modifier: Modifier = Modifier,
    symbol: @Composable LegendScope.(item: Int) -> Unit = {},
    label: @Composable LegendScope.(item: Int) -> Unit = {},
    symbolGap: Dp = KoalaPlotTheme.sizes.gap,
    columnGap: Dp = KoalaPlotTheme.sizes.gap,
    rowGap: Dp = KoalaPlotTheme.sizes.gap,
) {
    FlowLegend(itemCount, modifier, symbol, label, symbolGap, columnGap, rowGap)
}

/**
 * A flow layout type of legend where each entry will take as much horizontal space as it requires,
 * up to the maximum width of the component. Multiple legend entries will be placed in the same
 * row until all horizontal space is consumed.
 */
@Composable
public fun FlowLegend(
    itemCount: Int,
    modifier: Modifier = Modifier,
    symbol: @Composable LegendScope.(item: Int) -> Unit = {},
    label: @Composable LegendScope.(item: Int) -> Unit = {},
    symbolGap: Dp = KoalaPlotTheme.sizes.gap,
    columnGap: Dp = KoalaPlotTheme.sizes.gap,
    rowGap: Dp = KoalaPlotTheme.sizes.gap,
) {
    fun Density.sizeOrPlace(
        placeables: List<Placeable>,
        constraints: Constraints,
        place: Placeable.(Int, Int) -> Unit,
    ): IntSize {
        var x = 0
        var y = 0
        var rowHeight = 0
        var width = 0 // total width

        for (i in 0 until itemCount) {
            placeables[i].place(x, y)
            rowHeight = max(rowHeight, placeables[i].height)
            x += placeables[i].width + columnGap.roundToPx()

            if (i == itemCount - 1 ||
                x + placeables[i + 1].width > constraints.maxWidth
            ) { // last item or next item will exceed horizontal size -> end of row
                width = max(width, x - columnGap.roundToPx())
                x = 0
                y += rowGap.roundToPx() + rowHeight
                rowHeight = 0
            }
        }

        return IntSize(width, y - rowGap.roundToPx())
    }

    Layout(modifier = modifier.clipToBounds(), content = {
        for (i in 0 until itemCount) {
            Row {
                Box(modifier = Modifier.align(Alignment.CenterVertically)) {
                    legendScopeInstance.symbol(i)
                }
                Spacer(modifier = Modifier.size(symbolGap))
                Box(modifier = Modifier.align(Alignment.CenterVertically)) {
                    legendScopeInstance.label(i)
                }
            }
        }
    }) { measureables, constraints ->
        val placeables = measureables.map {
            it.measure(constraints)
        }
        val size = sizeOrPlace(placeables, constraints) { _, _ -> }

        layout(size.width, size.height) {
            sizeOrPlace(placeables, constraints) { x, y ->
                this.place(x, y)
            }
        }
    }
}
