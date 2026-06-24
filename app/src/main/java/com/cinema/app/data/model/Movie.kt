package com.cinema.app.data.model

/**
 * Represents a movie in the Cinema app.
 * Uses gradient colors instead of network image URLs for demo purposes.
 */
data class Movie(
    val id: String,
    val title: String,
    val originalTitle: String = "",
    val genres: List<String>,
    val durationMinutes: Int,
    val rating: Float,
    val description: String,
    /** ARGB color used as the top of the poster gradient card (fallback when no posterUrl) */
    val posterColorTop: Long,
    /** ARGB color used as the bottom of the poster gradient card (fallback when no posterUrl) */
    val posterColorBottom: Long,
    val isNowPlaying: Boolean,
    val releaseDate: String,
    val director: String,
    val cast: List<String>,
    val ageRating: String = "T13",
    /** Remote poster image URL from API. Empty string means use gradient fallback. */
    val posterUrl: String = ""
) {
    /** Format duration as "2h 46p" */
    val durationFormatted: String
        get() {
            val hours = durationMinutes / 60
            val minutes = durationMinutes % 60
            return if (hours > 0) "${hours}h ${minutes}p" else "${minutes}p"
        }

    /** Joined genre string: "Hành động, Phiêu lưu" */
    val genreString: String get() = genres.joinToString(" • ")
}
