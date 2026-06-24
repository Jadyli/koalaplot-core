package io.github.koalaplot.core.util

import androidx.compose.runtime.Composable
import com.tencent.kuikly.compose.material3.LocalTextStyle
import com.tencent.kuikly.compose.material3.Text
import com.tencent.kuikly.compose.ui.Modifier
import com.tencent.kuikly.compose.ui.text.TextStyle
import com.tencent.kuikly.compose.ui.text.style.TextOverflow

/**
 * A Text composable that will auto-scale the font size up and down to fit in the
 * containing element.
 *
 * Kuikly Compose does not expose the Paragraph measurement APIs used by the
 * upstream implementation, so OHOS/KBA renders the text at the provided style
 * size and lets Text handle overflow.
 */
@Composable
public fun ResponsiveText(
    text: String,
    modifier: Modifier = Modifier,
    style: TextStyle = LocalTextStyle.current,
    maxLines: Int = Int.MAX_VALUE,
    overflow: TextOverflow = TextOverflow.Clip,
) {
    Text(
        text = text,
        modifier = modifier,
        style = style,
        maxLines = maxLines,
        overflow = overflow,
    )
}
