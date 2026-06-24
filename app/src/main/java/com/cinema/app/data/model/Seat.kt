package com.cinema.app.data.model

/**
 * Seat type classification that determines price and visual appearance.
 */
enum class SeatType {
    REGULAR,  // Standard seat - rows A-D
    VIP,      // VIP seat - rows E-F, higher price
    COUPLE    // Couple/Loveseat - rows G-H, premium
}

/**
 * Current status of a seat in a screening.
 */
enum class SeatStatus {
    AVAILABLE,  // Can be selected by user
    SELECTED,   // Currently selected by the user in this session
    OCCUPIED    // Already booked by someone else
}

/**
 * Represents a single seat in a cinema hall.
 */
data class Seat(
    val id: String,
    val row: Char,
    val number: Int,
    val type: SeatType,
    val status: SeatStatus
) {
    /** Short display label, e.g. "A5", "G2" */
    val label: String get() = "$row$number"

    val isSelectable: Boolean get() = status != SeatStatus.OCCUPIED
}
