package eu.kanade.presentation.theme

import androidx.compose.foundation.IndicationNodeFactory
import androidx.compose.foundation.interaction.FocusInteraction
import androidx.compose.foundation.interaction.InteractionSource
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.ContentDrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.node.DelegatableNode
import androidx.compose.ui.node.DelegatingNode
import androidx.compose.ui.node.DrawModifierNode
import androidx.compose.ui.node.invalidateDraw
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

/**
 * Shows [base] and, while focused, an outline in [color]. The state layer alone is hard to make out from a distance,
 * as with a TV remote, and over images such as covers.
 */
internal class FocusOutlineIndication(
    private val base: IndicationNodeFactory,
    private val color: Color,
) : IndicationNodeFactory {
    override fun create(interactionSource: InteractionSource): DelegatableNode =
        FocusOutlineNode(interactionSource, base.create(interactionSource), color)

    override fun equals(other: Any?): Boolean =
        other is FocusOutlineIndication && other.base == base && other.color == color

    override fun hashCode(): Int = 31 * base.hashCode() + color.hashCode()
}

private class FocusOutlineNode(
    private val interactionSource: InteractionSource,
    baseNode: DelegatableNode,
    private val color: Color,
) : DelegatingNode(), DrawModifierNode {
    private var focusCount = 0

    init {
        delegate(baseNode)
    }

    override fun onAttach() {
        coroutineScope.launch {
            interactionSource.interactions.collect { interaction ->
                focusCount = when (interaction) {
                    is FocusInteraction.Focus -> focusCount + 1
                    is FocusInteraction.Unfocus -> (focusCount - 1).coerceAtLeast(0)
                    else -> return@collect
                }
                invalidateDraw()
            }
        }
    }

    override fun onDetach() {
        focusCount = 0
    }

    override fun ContentDrawScope.draw() {
        drawContent()
        if (focusCount == 0) return
        val width = OutlineWidth.toPx()
        drawRect(
            color = color,
            topLeft = Offset(width / 2, width / 2),
            size = Size(size.width - width, size.height - width),
            style = Stroke(width),
        )
    }
}

private val OutlineWidth = 3.dp
