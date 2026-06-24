package com.cinema.app.presentation.screens.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.cinema.app.data.model.Movie
import com.cinema.app.data.model.ShowTime
import com.cinema.app.presentation.theme.*
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

// ── Screen Colors ────────────────────────────────────────────────────────
private val ScreenBg = Color(0xFFF9FAFC)
private val TextPrimary = Color(0xFF1E1E1E)
private val TextSecondary = Color(0xFF6B7280)
private val BrandBlue = Color(0xFF005AFE)
private val TagBg = Color(0xFFE8F0FE)
private val DividerLight = Color(0xFFE5E7EB)

@Composable
fun MovieDetailScreen(
    onNavigateBack: () -> Unit,
    onBookTicket: (movieId: String, showTimeId: String) -> Unit,
    viewModel: MovieDetailViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val screenHeight = LocalConfiguration.current.screenHeightDp.dp
    
    // Fake selected date state for UI demonstration
    var selectedDateIdx by remember { mutableStateOf(0) }

    Scaffold(
        containerColor = ScreenBg,
        bottomBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(ScreenBg)
                    .padding(horizontal = 20.dp, vertical = 16.dp)
                    .navigationBarsPadding()
            ) {
                Button(
                    onClick = {
                        // Assuming first showtime if not explicitly selected for this demo
                        val showTimeId = uiState.selectedShowTime?.id ?: uiState.showTimes.firstOrNull()?.id
                        if (showTimeId != null) {
                            onBookTicket(viewModel.currentMovieId, showTimeId)
                        }
                    },
                    enabled = uiState.showTimes.isNotEmpty(),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BrandBlue,
                        disabledContainerColor = Color.LightGray
                    )
                ) {
                    Text(
                        text = "Đặt vé ngay",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }
        }
    ) { paddingValues ->
        if (uiState.isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = BrandBlue)
            }
        } else {
            uiState.movie?.let { movie ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                        .verticalScroll(rememberScrollState())
                ) {
                    // ── Hero Backdrop ─────────────────────────────────────
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(screenHeight * 0.35f)
                    ) {
                        // Backdrop Image (using posterUrl with crop)
                        if (movie.posterUrl.isNotEmpty()) {
                            AsyncImage(
                                model = movie.posterUrl,
                                contentDescription = null,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .blur(radius = 8.dp) // Subtle blur to make it look like a backdrop
                            )
                        } else {
                            // Fallback gradient
                            Box(modifier = Modifier.fillMaxSize().background(
                                Brush.verticalGradient(listOf(Color(movie.posterColorTop), Color(movie.posterColorBottom)))
                            ))
                        }

                        // Gradient overlay from top to bottom (dark to transparent to white)
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        colors = listOf(
                                            Color.Black.copy(alpha = 0.4f), // Top for back button
                                            Color.Transparent,
                                            ScreenBg // Bottom to blend into the rest of the screen
                                        )
                                    )
                                )
                        )

                        // Top Back Button
                        IconButton(
                            onClick = onNavigateBack,
                            modifier = Modifier
                                .statusBarsPadding()
                                .padding(12.dp)
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back",
                                tint = Color.White
                            )
                        }

                        // Play Button
                        Box(
                            modifier = Modifier
                                .align(Alignment.Center)
                                .size(64.dp)
                                .clip(CircleShape)
                                .background(Color.White.copy(alpha = 0.3f))
                                .clickable { },
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.PlayArrow,
                                contentDescription = "Play Trailer",
                                tint = Color.White,
                                modifier = Modifier.size(32.dp)
                            )
                        }
                    }

                    // ── Movie Info Row (Overlapping the backdrop) ──────
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp)
                            .offset(y = (-60).dp)
                    ) {
                        // Poster
                        Box(
                            modifier = Modifier
                                .width(130.dp)
                                .height(190.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color.Gray)
                                .border(2.dp, Color.White.copy(alpha = 0.5f), RoundedCornerShape(12.dp))
                        ) {
                            if (movie.posterUrl.isNotEmpty()) {
                                AsyncImage(
                                    model = movie.posterUrl,
                                    contentDescription = movie.title,
                                    modifier = Modifier.fillMaxSize(),
                                    contentScale = ContentScale.Crop
                                )
                            }
                        }

                        Spacer(modifier = Modifier.width(16.dp))

                        // Title and Details (Pushed down a bit so they don't hit the very top of the poster)
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 70.dp)
                        ) {
                            Text(
                                text = movie.title,
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextPrimary,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(Modifier.height(8.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                // Tag
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(4.dp))
                                        .background(TagBg)
                                        .padding(horizontal = 6.dp, vertical = 2.dp)
                                ) {
                                    Text(
                                        text = movie.genres.firstOrNull() ?: "Phim",
                                        color = BrandBlue,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                                Spacer(Modifier.width(8.dp))
                                Text(text = "•", color = TextSecondary, fontSize = 12.sp)
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    text = movie.durationFormatted,
                                    color = TextSecondary,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                            Spacer(Modifier.height(8.dp))
                            // Rating
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Filled.Star,
                                    contentDescription = "Rating",
                                    tint = BrandBlue,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(Modifier.width(4.dp))
                                Text(
                                    text = "8.9", // Mock rating as requested in UI design
                                    color = BrandBlue,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = " / 10 IMDb",
                                    color = TextSecondary,
                                    fontSize = 12.sp
                                )
                            }
                        }
                    }

                    // ── Content Below the overlapping row ────────────────
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .offset(y = (-40).dp) // Adjust offset to compensate for the overlapping row
                    ) {
                        // Synopsis
                        Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                            Text(
                                text = "Synopsis",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextPrimary
                            )
                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = movie.description,
                                fontSize = 14.sp,
                                color = TextSecondary,
                                lineHeight = 20.sp
                            )
                        }

                        Spacer(Modifier.height(24.dp))

                        // Cast & Crew
                        Column {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 20.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Cast & Crew",
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = TextPrimary
                                )
                                Text(
                                    text = "View All",
                                    fontSize = 14.sp,
                                    color = BrandBlue,
                                    fontWeight = FontWeight.Medium,
                                    modifier = Modifier.clickable { }
                                )
                            }
                            Spacer(Modifier.height(12.dp))
                            LazyRow(
                                contentPadding = PaddingValues(horizontal = 20.dp),
                                horizontalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                val mockCast = listOf("Timothée Chalamet", "Zendaya", "Austin Butler", "Florence Pugh")
                                items(mockCast) { name ->
                                    CastItem(name = name)
                                }
                            }
                        }

                        Spacer(Modifier.height(24.dp))

                        // Select Date
                        Column {
                            Text(
                                text = "Select Date",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextPrimary,
                                modifier = Modifier.padding(horizontal = 20.dp)
                            )
                            Spacer(Modifier.height(12.dp))
                            LazyRow(
                                contentPadding = PaddingValues(horizontal = 20.dp),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                items(5) { idx ->
                                    val date = LocalDate.now().plusDays(idx.toLong())
                                    DateItem(
                                        date = date,
                                        isSelected = idx == selectedDateIdx,
                                        onClick = { selectedDateIdx = idx }
                                    )
                                }
                            }
                        }

                        Spacer(Modifier.height(24.dp))

                        // Showtimes
                        Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                            // Mock format types (IMAX, 4DX) mapped from fake cinema names
                            val formats = mapOf(
                                "IMAX" to "Experience the epic scale",
                                "4DX" to "Feel every movement"
                            )
                            val showTimes = uiState.showTimes
                            
                            if (showTimes.isNotEmpty()) {
                                // For UI purposes, split the fake showtimes into IMAX and 4DX
                                val imaxTimes = showTimes.take(showTimes.size / 2 + 1)
                                val forDxTimes = showTimes.drop(imaxTimes.size)

                                if (imaxTimes.isNotEmpty()) {
                                    ShowtimeFormatSection("IMAX", formats["IMAX"] ?: "", imaxTimes, uiState.selectedShowTime, viewModel::onShowTimeSelected)
                                    Spacer(Modifier.height(16.dp))
                                }
                                if (forDxTimes.isNotEmpty()) {
                                    ShowtimeFormatSection("4DX", formats["4DX"] ?: "", forDxTimes, uiState.selectedShowTime, viewModel::onShowTimeSelected)
                                }
                            }
                        }

                        Spacer(Modifier.height(40.dp)) // Padding for bottom button
                    }
                }
            }
        }
    }
}

@Composable
private fun CastItem(name: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.width(80.dp)) {
        AsyncImage(
            model = "https://ui-avatars.com/api/?name=${name.replace(" ", "+")}&background=E8F0FE&color=005AFE&size=128",
            contentDescription = name,
            modifier = Modifier
                .size(64.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = name,
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium,
            color = TextPrimary,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            lineHeight = 16.sp
        )
    }
}

@Composable
private fun DateItem(date: LocalDate, isSelected: Boolean, onClick: () -> Unit) {
    val dayOfWeek = date.format(DateTimeFormatter.ofPattern("EEE", Locale.ENGLISH)).uppercase()
    val dayOfMonth = date.dayOfMonth.toString()

    Column(
        modifier = Modifier
            .width(64.dp)
            .height(80.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(if (isSelected) BrandBlue else Color.White)
            .border(
                width = 1.dp,
                color = if (isSelected) Color.Transparent else DividerLight,
                shape = RoundedCornerShape(12.dp)
            )
            .clickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = dayOfWeek,
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium,
            color = if (isSelected) Color.White else TextSecondary
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = dayOfMonth,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = if (isSelected) Color.White else TextPrimary
        )
    }
}

@Composable
private fun ShowtimeFormatSection(
    formatTag: String,
    formatDesc: String,
    times: List<ShowTime>,
    selectedShowTime: ShowTime?,
    onSelect: (ShowTime) -> Unit
) {
    Column {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(4.dp))
                    .background(BrandBlue)
                    .padding(horizontal = 6.dp, vertical = 2.dp)
            ) {
                Text(text = formatTag, color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.width(8.dp))
            Text(text = formatDesc, fontSize = 12.sp, color = TextSecondary, fontWeight = FontWeight.Medium)
        }
        Spacer(Modifier.height(12.dp))
        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            times.forEach { showTime ->
                val isSelected = selectedShowTime?.id == showTime.id
                Box(
                    modifier = Modifier
                        .width(76.dp)
                        .height(40.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(if (isSelected) TagBg else Color.White)
                        .border(
                            width = 1.dp,
                            color = if (isSelected) BrandBlue else DividerLight,
                            shape = RoundedCornerShape(8.dp)
                        )
                        .clickable { onSelect(showTime) },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = showTime.time,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = BrandBlue
                    )
                }
            }
        }
    }
}
