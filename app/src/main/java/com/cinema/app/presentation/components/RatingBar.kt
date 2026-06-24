package com.cinema.app.presentation.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarHalf
import androidx.compose.material.icons.outlined.StarOutline
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.cinema.app.presentation.theme.CinemaGold
import com.cinema.app.presentation.theme.OnDarkHint
import kotlin.math.floor

/**
 * Renders a 5-star rating bar based on a 0–10 scale score.
 * @param rating Score from 0.0 to 10.0
 * @param starSize Size of each star icon
 */
@Composable
fun RatingBar(
    rating: Float,
    modifier: Modifier = Modifier,
    starSize: Dp = 16.dp,
    maxStars: Int = 5
) {
    // Convert 0-10 scale to 0-5
    val normalised = (rating / 2f).coerceIn(0f, 5f)
    val fullStars  = floor(normalised).toInt()
    val halfStar   = (normalised - fullStars) >= 0.5f
    val emptyStars = maxStars - fullStars - (if (halfStar) 1 else 0)

    Row(modifier = modifier) {
        repeat(fullStars) {
            Icon(
                imageVector        = Icons.Filled.Star,
                contentDescription = null,
                tint               = CinemaGold,
                modifier           = Modifier.size(starSize)
            )
        }
        if (halfStar) {
            Icon(
                imageVector        = Icons.Filled.StarHalf,
                contentDescription = null,
                tint               = CinemaGold,
                modifier           = Modifier.size(starSize)
            )
        }
        repeat(emptyStars) {
            Icon(
                imageVector        = Icons.Outlined.StarOutline,
                contentDescription = null,
                tint               = OnDarkHint,
                modifier           = Modifier.size(starSize)
            )
        }
    }
}
