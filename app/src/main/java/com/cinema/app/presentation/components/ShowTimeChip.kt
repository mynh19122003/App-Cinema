package com.cinema.app.presentation.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.cinema.app.data.model.ShowTime
import com.cinema.app.presentation.theme.*

/**
 * Selectable chip for a single show time slot.
 * Animates background and border color on selection.
 *
 * @param showTime The show time data
 * @param isSelected Whether this chip is currently selected
 * @param onClick Callback for selection
 */
@Composable
fun ShowTimeChip(
    showTime: ShowTime,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val bgColor by animateColorAsState(
        targetValue = if (isSelected) CinemaViolet else SurfaceVariant,
        animationSpec = tween(200),
        label = "chipBg"
    )
    val borderColor by animateColorAsState(
        targetValue = if (isSelected) CinemaVioletLight else Outline,
        animationSpec = tween(200),
        label = "chipBorder"
    )
    val textColor = if (isSelected) Color.White else OnDark
    val subColor  = if (isSelected) Color.White.copy(0.8f) else OnDarkSecondary

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(bgColor)
            .border(1.dp, borderColor, RoundedCornerShape(12.dp))
            .clickable(enabled = !showTime.isSoldOut, onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 10.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text  = showTime.time,
                style = MaterialTheme.typography.titleMedium,
                color = if (showTime.isSoldOut) OnDarkHint else textColor,
                textDecoration = if (showTime.isSoldOut) TextDecoration.LineThrough else null
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text  = showTime.priceFormatted,
                style = MaterialTheme.typography.labelSmall,
                color = if (showTime.isSoldOut) OnDarkHint else subColor
            )
            if (showTime.isSoldOut) {
                Text(
                    text  = "HẾT VÉ",
                    style = MaterialTheme.typography.labelSmall,
                    color = CinemaRed
                )
            }
        }
    }
}
