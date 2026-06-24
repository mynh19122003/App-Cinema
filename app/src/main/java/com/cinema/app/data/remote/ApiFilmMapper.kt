package com.cinema.app.data.remote

import com.cinema.app.data.model.Movie
import java.time.LocalDate
import java.time.format.DateTimeFormatter

/**
 * Maps an [ApiFilm] DTO (from the remote API) to the domain [Movie] model.
 *
 * Poster gradient colors are kept as fallback in case the image URL fails to load.
 * isNowPlaying is determined by comparing the release date to today.
 */
fun ApiFilm.toMovie(): Movie {
    val isPlaying = determineIsNowPlaying(releaseDate)
    val genreList  = genre.split(",").map { it.trim() }.filter { it.isNotEmpty() }

    // Generate deterministic gradient colors from the film id so each card looks distinct
    val colorPairs = listOf(
        0xFF1A1A2EL to 0xFF16213EL,  // Deep navy
        0xFF2D1B69L to 0xFF11998EL,  // Purple → teal
        0xFF1A0533L to 0xFF7B2D8BL,  // Dark → violet
        0xFF0F2027L to 0xFF2C5364L,  // Dark ocean
        0xFF4A1942L to 0xFFC84B31L,  // Purple → red
        0xFF0D1117L to 0xFF1F6B3AL,  // Dark → green
        0xFF1C1C3CL to 0xFF4A90D9L,  // Navy → sky
        0xFF2C0A0AL to 0xFF8B1A1AL,  // Dark red
        0xFF0A2A1FL to 0xFF1A7A5EL,  // Forest
        0xFF1A0A2EL to 0xFF6B2FA0L,  // Midnight → purple
        0xFF0D1F2DL to 0xFF546E7AL,  // Slate
    )
    val idx  = (id.hashCode().and(0x7FFFFFFF)) % colorPairs.size
    val (top, bot) = colorPairs[idx]

    return Movie(
        id               = id,
        title            = movieName,
        originalTitle    = movieName,
        genres           = genreList.ifEmpty { listOf("Phim") },
        durationMinutes  = duration,
        rating           = 0f,          // API does not supply a rating
        description      = description,
        posterColorTop   = top,
        posterColorBottom = bot,
        isNowPlaying     = isPlaying,
        releaseDate      = releaseDate,
        director         = "",
        cast             = emptyList(),
        ageRating        = "T13",
        posterUrl        = posterUrl
    )
}

/**
 * Parses "dd/mm/yyyy" or "d/m/yyyy" and compares with today.
 * Returns true if the film has already been released (is now playing).
 */
private fun determineIsNowPlaying(dateStr: String): Boolean {
    return try {
        val parts = dateStr.trim().split("/")
        if (parts.size < 3) return true
        val day   = parts[0].trim().toInt()
        val month = parts[1].trim().toInt()
        val year  = parts[2].trim().toInt()
        val releaseDate = LocalDate.of(year, month, day)
        !releaseDate.isAfter(LocalDate.now())
    } catch (_: Exception) {
        true // Default to now-playing if parsing fails
    }
}
