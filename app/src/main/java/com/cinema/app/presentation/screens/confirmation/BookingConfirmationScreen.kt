package com.cinema.app.presentation.screens.confirmation

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.QrCode
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.cinema.app.data.model.Booking
import com.cinema.app.data.repository.BookingStore
import com.cinema.app.presentation.theme.*
import javax.inject.Inject

/**
 * Booking confirmation screen — shown after a successful ticket booking.
 * Reads the completed [Booking] from [BookingStore].
 */
@Composable
fun BookingConfirmationScreen(
    onGoHome: () -> Unit,
    bookingStore: BookingStore = androidx.hilt.navigation.compose.hiltViewModel<BookingConfirmationViewModel>().bookingStore
) {
    val booking = bookingStore.currentBooking
    val screenWidth = LocalConfiguration.current.screenWidthDp.dp

    // Entrance animation
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { visible = true }

    // Pulsing scale for the check icon
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val scale by infiniteTransition.animateFloat(
        initialValue  = 1f,
        targetValue   = 1.08f,
        animationSpec = infiniteRepeatable(
            animation  = tween(1000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "iconScale"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundDark),
        contentAlignment = Alignment.Center
    ) {
        // Background glow
        Box(
            modifier = Modifier
                .size(screenWidth * 0.8f)
                .clip(CircleShape)
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            CinemaViolet.copy(alpha = 0.12f),
                            Color.Transparent
                        )
                    )
                )
                .align(Alignment.Center)
        )

        AnimatedVisibility(
            visible = visible,
            enter   = fadeIn(tween(600)) + slideInVertically(tween(600)) { it / 3 }
        ) {
            Column(
                modifier            = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(Modifier.height(60.dp))

                // ── Success Icon ───────────────────────────────────
                Icon(
                    imageVector        = Icons.Filled.CheckCircle,
                    contentDescription = "Thành công",
                    tint               = CinemaViolet,
                    modifier           = Modifier
                        .size(90.dp)
                        .scale(scale)
                )

                Spacer(Modifier.height(16.dp))
                Text(
                    text      = "Đặt Vé Thành Công!",
                    style     = MaterialTheme.typography.headlineLarge,
                    color     = OnDark,
                    textAlign = TextAlign.Center
                )
                Text(
                    text      = "Vui lòng giữ mã đặt vé để vào rạp",
                    style     = MaterialTheme.typography.bodyMedium,
                    color     = OnDarkSecondary,
                    textAlign = TextAlign.Center
                )

                Spacer(Modifier.height(28.dp))

                if (booking != null) {
                    // ── Booking Code Card ──────────────────────────
                    BookingCodeCard(bookingCode = booking.bookingCode)

                    Spacer(Modifier.height(20.dp))

                    // ── Booking Details Card ───────────────────────
                    BookingDetailsCard(booking = booking)
                } else {
                    // Fallback if store was cleared
                    Text(
                        text  = "Thông tin đặt vé không khả dụng",
                        style = MaterialTheme.typography.bodyMedium,
                        color = OnDarkSecondary
                    )
                }

                Spacer(Modifier.height(28.dp))

                // ── QR Code Placeholder ────────────────────────────
                QrCodePlaceholder(screenWidth = screenWidth.value)

                Spacer(Modifier.height(32.dp))

                // ── Go Home Button ─────────────────────────────────
                Button(
                    onClick  = {
                        bookingStore.clear()
                        onGoHome()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp),
                    shape  = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = CinemaViolet)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Home,
                        contentDescription = null,
                        tint = Color.White
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text  = "Về Trang Chủ",
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White
                    )
                }

                Spacer(Modifier.height(40.dp))
            }
        }
    }
}

@Composable
private fun BookingCodeCard(bookingCode: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(
                Brush.horizontalGradient(
                    listOf(CinemaVioletDark, Color(0xFF3A0CA3))
                )
            )
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text  = "MÃ ĐẶT VÉ",
            style = MaterialTheme.typography.labelLarge,
            color = Color.White.copy(alpha = 0.7f)
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text      = bookingCode,
            style     = MaterialTheme.typography.displayLarge,
            color     = Color.White,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun BookingDetailsCard(booking: Booking) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(SurfaceDark)
            .border(1.dp, Outline, RoundedCornerShape(18.dp))
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        DetailRow(label = "Phim",      value = booking.movie.title)
        HorizontalDivider(color = DividerColor)
        DetailRow(label = "Rạp",       value = booking.showTime.cinemaName)
        HorizontalDivider(color = DividerColor)
        DetailRow(label = "Phòng",     value = booking.showTime.hall)
        HorizontalDivider(color = DividerColor)
        DetailRow(label = "Ngày",      value = booking.showTime.date)
        HorizontalDivider(color = DividerColor)
        DetailRow(label = "Giờ chiếu", value = booking.showTime.time)
        HorizontalDivider(color = DividerColor)
        DetailRow(label = "Ghế",       value = booking.seatLabels)
        HorizontalDivider(color = DividerColor)
        Row(
            modifier              = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment     = Alignment.CenterVertically
        ) {
            Text(
                text  = "Tổng tiền",
                style = MaterialTheme.typography.titleMedium,
                color = OnDark
            )
            Text(
                text  = booking.totalPriceFormatted,
                style = MaterialTheme.typography.titleLarge,
                color = CinemaGold
            )
        }
    }
}

@Composable
private fun DetailRow(label: String, value: String) {
    Row(
        modifier              = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text  = label,
            style = MaterialTheme.typography.bodySmall,
            color = OnDarkSecondary
        )
        Text(
            text  = value,
            style = MaterialTheme.typography.bodyMedium,
            color = OnDark,
            textAlign = TextAlign.End,
            modifier = Modifier.weight(1f).padding(start = 16.dp)
        )
    }
}

@Composable
private fun QrCodePlaceholder(screenWidth: Float) {
    val screenWidthDp = LocalConfiguration.current.screenWidthDp.dp
    val qrSize = screenWidthDp * 0.35f

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(qrSize)
                .clip(RoundedCornerShape(16.dp))
                .background(SurfaceVariant)
                .border(1.dp, Outline, RoundedCornerShape(16.dp)),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                    imageVector        = Icons.Filled.QrCode,
                    contentDescription = "QR Code",
                    tint               = CinemaVioletLight,
                    modifier           = Modifier.size(qrSize * 0.55f)
                )
            }
        }
        Spacer(Modifier.height(8.dp))
        Text(
            text  = "Xuất trình mã này tại rạp",
            style = MaterialTheme.typography.bodySmall,
            color = OnDarkHint,
            textAlign = TextAlign.Center
        )
    }
}
