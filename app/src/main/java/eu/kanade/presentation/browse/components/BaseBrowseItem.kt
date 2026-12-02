package eu.kanade.presentation.browse.components

import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.focusGroup
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.focus.FocusState
import androidx.compose.ui.focus.focusProperties
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.platform.LocalFocusManager
import tachiyomi.presentation.core.components.material.padding

@Composable
fun BaseBrowseItem(
    modifier: Modifier = Modifier,
    onClickItem: () -> Unit = {},
    onLongClickItem: () -> Unit = {},
    icon: @Composable RowScope.() -> Unit = {},
    action: @Composable RowScope.() -> Unit = {},
    content: @Composable RowScope.() -> Unit = {},
) {
    val focusManager = LocalFocusManager.current
    var focusState by remember { mutableStateOf<FocusState?>(null) }
    Row(
        modifier = modifier
            .onFocusChanged { focusState = it }
            // The action buttons sit inside the clickable row, and moving focus with a keyboard or TV
            // remote never looks inside the focused item, so step in and out of them explicitly.
            .onKeyEvent { event ->
                val state = focusState
                if (event.type != KeyEventType.KeyDown || state == null) return@onKeyEvent false
                when {
                    event.key == Key.DirectionRight && state.isFocused ->
                        focusManager.moveFocus(FocusDirection.Enter)
                    event.key == Key.DirectionLeft && state.hasFocus && !state.isFocused ->
                        focusManager.moveFocus(FocusDirection.Left) || focusManager.moveFocus(FocusDirection.Exit)
                    else -> false
                }
            }
            .combinedClickable(
                onClick = onClickItem,
                onLongClick = onLongClickItem,
            )
            .padding(horizontal = MaterialTheme.padding.medium, vertical = MaterialTheme.padding.small),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        icon()
        content()
        Row(
            modifier = Modifier
                .focusProperties {
                    onExit = {
                        val direction = requestedFocusDirection
                        if (direction == FocusDirection.Left || direction == FocusDirection.Right) {
                            cancelFocusChange()
                        }
                    }
                }
                .focusGroup(),
            verticalAlignment = Alignment.CenterVertically,
            content = action,
        )
    }
}
