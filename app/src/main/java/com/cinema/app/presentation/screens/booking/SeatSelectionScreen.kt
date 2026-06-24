package com.cinema.app.presentation.screens.booking

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.EventSeat
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.cinema.app.data.model.Seat
import com.cinema.app.data.model.SeatStatus
import com.cinema.app.presentation.theme.*

// Light Theme Colors
private val LightBg = Color(0xFFF8F9FA)
private val BrandBlue = Color(0xFF0055FF)
private val TextPrimary = Color(0xFF1A1A1A)
private val TextSecondary = Color(0xFF757575)

private val SeatAvailBg = Color(0xFFE5E7EB)
private val SeatAvailBorder = Color(0xFFD1D5DB)
private val SeatSelectedBg = Color(0xFF0055FF)
private val SeatOccupiedBg = Color(0xFF4B5563)
private val SeatOccupiedInner = Color(0xFF9CA3AF)

@Composable
fun SeatSelectionScreen(
    onNavigateBack: () -> Unit,
    onConfirmBooking: () -> Unit,
    viewModel: SeatSelectionViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val screenWidth = LocalConfiguration.current.screenWidthDp.dp

    // Navigate on booking success
    LaunchedEffect(uiState.bookingSuccess) {
        if (uiState.bookingSuccess) onConfirmBooking()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(LightBg)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // ── Top Bar ───────────────────────────────────────────
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconButton(onClick = onNavigateBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Quay lại",
                        tint = TextPrimary
                    )
                }

                Text(
                    text = "CINEPREMIERE",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Black,
                        letterSpacing = 1.sp
                    ),
                    color = BrandBlue
                )

                // Avatar Placeholder
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(Color.LightGray),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.Person,
                        contentDescription = "Profile",
                        tint = Color.White
                    )
                }
            }

            if (uiState.isLoading) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = BrandBlue)
                }
            } else {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState()),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Spacer(Modifier.height(24.dp))
                    
                    // ── Screen Indicator ───────────────────────────
                    ScreenIndicatorCurve(screenWidth = screenWidth.value)
                    
                    Spacer(Modifier.height(32.dp))

                    // ── Legend ─────────────────────────────────────
                    SeatLegend()
                    
                    Spacer(Modifier.height(32.dp))

                    // ── Seat Grid ──────────────────────────────────
                    SeatGrid(
                        seats = uiState.seats,
                        selectedSeatIds = uiState.selectedSeatIds,
                        onSeatClick = viewModel::toggleSeat,
                        screenWidth = screenWidth.value
                    )

                    Spacer(Modifier.height(24.dp))

                    // ── VIP Pill ───────────────────────────────────
                    Surface(
                        color = Color(0xFFEEF2FF),
                        shape = RoundedCornerShape(percent = 50)
                    ) {
                        Text(
                            text = "Khu vực VIP (+50.000đ)",
                            style = MaterialTheme.typography.bodySmall.copy(color = BrandBlue),
                            modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp)
                        )
                    }

                    Spacer(Modifier.height(32.dp))
                }

                // ── Bottom Sheet (Booking Bar) ─────────────────────
                BookingBottomSheet(
                    movieTitle = uiState.movie?.title ?: "",
                    showTime = uiState.showTime,
                    selectedCount = uiState.selectedSeats.size,
                    totalPriceFormatted = uiState.totalPriceFormatted,
                    isBooking = uiState.isBooking,
                    onConfirm = viewModel::confirmBooking
                )
            }
        }
    }
}

@Composable
private fun ScreenIndicatorCurve(screenWidth: Float) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        val widthDp = (screenWidth * 0.7f).dp
        Canvas(
            modifier = Modifier
                .width(widthDp)
                .height(24.dp)
        ) {
            val path = Path().apply {
                moveTo(0f, size.height)
                quadraticBezierTo(
                    size.width / 2, 0f,
                    size.width, size.height
                )
            }
            drawPath(
                path = path,
                color = Color(0xFFCBD5E1),
                style = Stroke(width = 4.dp.toPx())
            )
        }
        Spacer(Modifier.height(16.dp))
        Text(
            text = "MÀN HÌNH",
            style = MaterialTheme.typography.labelMedium.copy(
                letterSpacing = 2.sp,
                fontWeight = FontWeight.Medium
            ),
            color = TextSecondary
        )
    }
}

@Composable
private fun SeatLegend() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        LegendItem(status = SeatStatus.AVAILABLE, label = "Trống")
        Spacer(Modifier.width(24.dp))
        LegendItem(status = SeatStatus.SELECTED, label = "Đang chọn")
        Spacer(Modifier.width(24.dp))
        LegendItem(status = SeatStatus.OCCUPIED, label = "Đã đặt")
    }
}

@Composable
private fun LegendItem(status: SeatStatus, label: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        SeatBox(status = status, isSelected = status == SeatStatus.SELECTED, size = 18.dp)
        Spacer(Modifier.width(8.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
            color = TextPrimary
        )
    }
}

@Composable
private fun SeatGrid(
    seats: List<Seat>,
    selectedSeatIds: Set<String>,
    onSeatClick: (Seat) -> Unit,
    screenWidth: Float
) {
    val screenWidthDp = LocalConfiguration.current.screenWidthDp.dp
    val rows = seats.groupBy { it.row }.toSortedMap()

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        rows.forEach { (_, rowSeats) ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.padding(vertical = 4.dp)
            ) {
                // Determine seat size based on screen width and max seats in a row
                // For layout matching the picture, we don't display row labels to save space
                val seatSize = ((screenWidthDp - 48.dp) / (rowSeats.size))
                    .coerceIn(30.dp, 40.dp)

                rowSeats.sortedBy { it.number }.forEach { seat ->
                    val isSelected = seat.id in selectedSeatIds
                    Box(
                        modifier = Modifier
                            .padding(horizontal = 4.dp)
                            .clickable(enabled = seat.isSelectable) { onSeatClick(seat) }
                    ) {
                        SeatBox(
                            status = seat.status,
                            isSelected = isSelected,
                            size = seatSize.value.dp
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SeatBox(status: SeatStatus, isSelected: Boolean, size: androidx.compose.ui.unit.Dp) {
    val bgColor by animateColorAsState(
        targetValue = when {
            status == SeatStatus.OCCUPIED -> SeatOccupiedBg
            isSelected -> SeatSelectedBg
            else -> SeatAvailBg
        },
        animationSpec = tween(150),
        label = "seatBg"
    )

    val borderColor = if (status == SeatStatus.AVAILABLE && !isSelected) SeatAvailBorder else Color.Transparent

    val shape = RoundedCornerShape(25) // Standard rounded square

    Box(
        modifier = Modifier
            .size(size)
            .clip(shape)
            .background(bgColor)
            .then(if (borderColor != Color.Transparent) Modifier.border(1.dp, borderColor, shape) else Modifier),
        contentAlignment = Alignment.Center
    ) {
        if (isSelected) {
            Box(
                modifier = Modifier
                    .size(size * 0.25f)
                    .clip(CircleShape)
                    .background(Color.White)
            )
        } else if (status == SeatStatus.OCCUPIED) {
            // Little cross/square
            Box(
                modifier = Modifier
                    .size(size * 0.3f)
                    .background(SeatOccupiedInner, RoundedCornerShape(2.dp))
            )
        }
    }
}

@Composable
private fun BookingBottomSheet(
    movieTitle: String,
    showTime: com.cinema.app.data.model.ShowTime?,
    selectedCount: Int,
    totalPriceFormatted: String,
    isBooking: Boolean,
    onConfirm: () -> Unit
) {
    Surface(
        color = Color.White,
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
        shadowElevation = 16.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(24.dp)
        ) {
            // Top section: Title and Price
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = movieTitle.uppercase(),
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = TextPrimary
                    )
                    Spacer(Modifier.height(8.dp))
                    if (showTime != null) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Filled.CalendarToday,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp),
                                tint = TextSecondary
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(
                                text = "Hôm nay, ${showTime.time} • ${showTime.hall}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextSecondary
                            )
                        }
                    }
                }
                
                Spacer(Modifier.width(16.dp))
                
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = "TẠM TÍNH",
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp
                        ),
                        color = TextSecondary
                    )
                    Text(
                        text = if (selectedCount > 0) totalPriceFormatted else "0đ",
                        style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Black),
                        color = BrandBlue
                    )
                }
            }

            Spacer(Modifier.height(24.dp))

            // Bottom section: Seats info and Button
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Seat icon with blue background
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFFEEF2FF)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.EventSeat,
                        contentDescription = null,
                        tint = BrandBlue,
                        modifier = Modifier.size(24.dp)
                    )
                }
                
                Spacer(Modifier.width(16.dp))
                
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "$selectedCount Ghế đã chọn",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = TextPrimary
                    )
                    Text(
                        text = if (selectedCount > 0) "Vui lòng xác nhận" else "Chưa có ghế nào",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary
                    )
                }
                
                Button(
                    onClick = onConfirm,
                    enabled = selectedCount > 0 && !isBooking,
                    modifier = Modifier.height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BrandBlue,
                        disabledContainerColor = Color(0xFFE5E7EB)
                    )
                ) {
                    if (isBooking) {
                        CircularProgressIndicator(
                            color = Color.White,
                            modifier = Modifier.size(20.dp),
                            strokeWidth = 2.dp
                        )
                    } else {
                        Text(
                            text = "Xác nhận đặt vé",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = if (selectedCount > 0) Color.White else TextSecondary
                        )
                    }
                }
            }
        }
    }
}
