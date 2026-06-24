package com.cinema.app.presentation.screens.ticket

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.QrCode
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.cinema.app.data.model.Booking

private val HBg = Color(0xFFF5F5F5)
private val HCardBg = Color(0xFFFFFFFF)
private val HTextPrimary = Color(0xFF1A1A1A)
private val HTextSec = Color(0xFF757575)
private val HBlue = Color(0xFF0055FF)
private val HDivider = Color(0xFFE0E0E0)

@Composable
fun TicketHistoryScreen(
    viewModel: TicketHistoryViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    var selectedTabIndex by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(HBg)
    ) {
        // Top Bar equivalent
        Text(
            text = "Lịch sử đặt vé",
            style = MaterialTheme.typography.titleLarge.copy(
                fontWeight = FontWeight.Bold,
                color = HTextPrimary
            ),
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 24.dp)
        )

        // Custom Tab Bar
        Row(
            modifier = Modifier
                .padding(horizontal = 24.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            TabButton(
                text = "Sắp tới",
                isSelected = selectedTabIndex == 0,
                onClick = { selectedTabIndex = 0 }
            )
            TabButton(
                text = "Đã xem",
                isSelected = selectedTabIndex == 1,
                onClick = { selectedTabIndex = 1 }
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Content
        val ticketsToShow = if (selectedTabIndex == 0) uiState.upcomingTickets else uiState.pastTickets

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 24.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            items(ticketsToShow) { booking ->
                TicketCard(booking = booking)
            }
        }
    }
}

@Composable
private fun TabButton(text: String, isSelected: Boolean, onClick: () -> Unit) {
    val bgColor = if (isSelected) HBlue else Color(0xFFE5E5E5)
    val textColor = if (isSelected) Color.White else HTextSec

    Surface(
        color = bgColor,
        shape = CircleShape,
        onClick = onClick,
        modifier = Modifier.height(36.dp)
    ) {
        Box(
            modifier = Modifier.padding(horizontal = 20.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = text,
                color = textColor,
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium)
            )
        }
    }
}

@Composable
private fun TicketCard(booking: Booking) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = HCardBg),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column {
            // Upper part
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                // Poster
                Box(
                    modifier = Modifier
                        .width(80.dp)
                        .height(120.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(booking.movie.posterColorTop))
                ) {
                    if (booking.movie.posterUrl.isNotEmpty()) {
                        AsyncImage(
                            model = booking.movie.posterUrl,
                            contentDescription = null,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                }

                Spacer(modifier = Modifier.width(16.dp))

                // Info
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = booking.movie.title,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = HTextPrimary
                        ),
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Filled.LocationOn,
                            contentDescription = null,
                            tint = HBlue,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = booking.showTime.cinemaName,
                            style = MaterialTheme.typography.bodySmall.copy(color = HTextSec)
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(
                                text = "NGÀY CHIẾU",
                                style = MaterialTheme.typography.labelSmall.copy(color = HTextSec, fontSize = 10.sp)
                            )
                            Text(
                                text = booking.showTime.date,
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = HTextPrimary
                                )
                            )
                        }
                        Column {
                            Text(
                                text = "GIỜ CHIẾU",
                                style = MaterialTheme.typography.labelSmall.copy(color = HTextSec, fontSize = 10.sp)
                            )
                            Text(
                                text = booking.showTime.time,
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = HTextPrimary
                                )
                            )
                        }
                    }
                }
            }

            // Divider with cutouts
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(20.dp)
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val circleRadius = 10.dp.toPx()
                    val dashWidth = 8.dp.toPx()
                    val dashGap = 4.dp.toPx()
                    val pathEffect = PathEffect.dashPathEffect(floatArrayOf(dashWidth, dashGap), 0f)

                    // Draw dashed line
                    drawLine(
                        color = HDivider,
                        start = Offset(circleRadius, size.height / 2),
                        end = Offset(size.width - circleRadius, size.height / 2),
                        strokeWidth = 2.dp.toPx(),
                        pathEffect = pathEffect
                    )

                    // Draw left cutout (matches background color)
                    drawArc(
                        color = HBg,
                        startAngle = -90f,
                        sweepAngle = 180f,
                        useCenter = true,
                        topLeft = Offset(-circleRadius, size.height / 2 - circleRadius),
                        size = Size(circleRadius * 2, circleRadius * 2)
                    )

                    // Draw right cutout
                    drawArc(
                        color = HBg,
                        startAngle = 90f,
                        sweepAngle = 180f,
                        useCenter = true,
                        topLeft = Offset(size.width - circleRadius, size.height / 2 - circleRadius),
                        size = Size(circleRadius * 2, circleRadius * 2)
                    )
                }
            }

            // Lower part
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "GHẾ",
                        style = MaterialTheme.typography.labelSmall.copy(color = HTextSec, fontSize = 10.sp)
                    )
                    Text(
                        text = booking.seatLabels,
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold,
                            color = HBlue
                        )
                    )
                }
                
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color.Black),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.QrCode,
                        contentDescription = "QR Code",
                        tint = Color.White,
                        modifier = Modifier.size(32.dp)
                    )
                }
            }
        }
    }
}
