package com.cinema.app.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.cinema.app.data.model.Movie
import com.cinema.app.presentation.theme.*

/**
 * Large featured movie card used in the hero carousel on HomeScreen.
 * Width is screen-proportional using LocalConfiguration (no hardcoded sizes).
 */
@Composable
fun FeaturedMovieCard(
    movie: Movie,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val screenWidth = LocalConfiguration.current.screenWidthDp.dp
    val cardWidth   = screenWidth * 0.78f
    val cardHeight  = cardWidth * 1.4f

    Box(
        modifier = modifier
            .width(cardWidth)
            .height(cardHeight)
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onClick)
    ) {
        // Poster gradient background
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(movie.posterColorTop),
                            Color(movie.posterColorBottom)
                        )
                    )
                )
        )

        // Shimmer diagonal overlay for depth
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            Color.White.copy(alpha = 0.04f),
                            Color.Transparent,
                            Color.Black.copy(alpha = 0.1f),
                        )
                    )
                )
        )

        // Bottom info gradient
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.55f)
                .align(Alignment.BottomCenter)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.92f))
                    )
                )
        )

        // Content
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(horizontal = 16.dp, vertical = 18.dp)
        ) {
            // Age rating badge
            AgeRatingBadge(ageRating = movie.ageRating)
            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text     = movie.title,
                style    = MaterialTheme.typography.titleLarge,
                color    = Color.White,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text  = movie.genreString,
                style = MaterialTheme.typography.labelSmall,
                color = Color.White.copy(alpha = 0.7f)
            )
            Spacer(modifier = Modifier.height(8.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Filled.Star,
                    contentDescription = "Rating",
                    tint   = CinemaGold,
                    modifier = Modifier.size(14.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text  = movie.rating.toString(),
                    style = MaterialTheme.typography.labelLarge,
                    color = CinemaGold
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text  = movie.durationFormatted,
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White.copy(alpha = 0.6f)
                )
            }
        }
    }
}

/**
 * Compact movie card for horizontal scroll lists (Now Playing / Upcoming).
 */
@Composable
fun MovieCard(
    movie: Movie,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val screenWidth = LocalConfiguration.current.screenWidthDp.dp
    val cardWidth   = screenWidth * 0.36f
    val cardHeight  = cardWidth * 1.5f

    Column(
        modifier = modifier
            .width(cardWidth)
            .clickable(onClick = onClick)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(cardHeight)
                .clip(RoundedCornerShape(14.dp))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color(movie.posterColorTop),
                                Color(movie.posterColorBottom)
                            )
                        )
                    )
            )
            // Bottom scrim
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(0.4f)
                    .align(Alignment.BottomCenter)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.7f))
                        )
                    )
            )
            // Rating chip
            Row(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(8.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color.Black.copy(alpha = 0.55f))
                    .padding(horizontal = 6.dp, vertical = 3.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Filled.Star,
                    contentDescription = null,
                    tint = CinemaGold,
                    modifier = Modifier.size(10.dp)
                )
                Spacer(Modifier.width(3.dp))
                Text(
                    text  = movie.rating.toString(),
                    style = MaterialTheme.typography.labelSmall,
                    color = CinemaGold
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text     = movie.title,
            style    = MaterialTheme.typography.titleSmall,
            color    = OnDark,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text  = movie.durationFormatted,
            style = MaterialTheme.typography.bodySmall,
            color = OnDarkSecondary
        )
    }
}

/**
 * Badge showing age rating (P, T13, T16, C18) with appropriate color.
 */
@Composable
fun AgeRatingBadge(ageRating: String, modifier: Modifier = Modifier) {
    val bgColor = when (ageRating) {
        "P"   -> Color(0xFF1B5E20)
        "T13" -> Color(0xFF1565C0)
        "T16" -> Color(0xFFE65100)
        "C18" -> Color(0xFFB71C1C)
        else  -> Color(0xFF424242)
    }
    Text(
        text  = ageRating,
        style = MaterialTheme.typography.labelSmall,
        color = Color.White,
        modifier = modifier
            .clip(RoundedCornerShape(4.dp))
            .background(bgColor)
            .padding(horizontal = 6.dp, vertical = 2.dp)
    )
}
