package com.cinema.app.presentation.screens.home

import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.StarOutline
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.runtime.collectAsState
import coil.compose.AsyncImage
import androidx.compose.ui.layout.ContentScale
import com.cinema.app.data.model.Movie

// ── Home-screen local color tokens (light theme) ───────────────────────────
private val HBg          = Color(0xFFFFFFFF)
private val HBlue        = Color(0xFF1A6BFF)
private val HBlueDark    = Color(0xFF1050CC)
private val HText        = Color(0xFF12122A)
private val HTextSec     = Color(0xFF888899)
private val HSurface     = Color(0xFFF3F4F8)
private val HCardBg      = Color(0xFFFFFFFF)
private val HGenreColor  = Color(0xFFCC88FF)
private val HGold        = Color(0xFFFFCA28)
// ──────────────────────────────────────────────────────────────────────────

@Composable
fun HomeScreen(
    onMovieClick: (String) -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    var selectedTab by remember { mutableIntStateOf(0) }

    Scaffold(
        containerColor = HBg,
        topBar = {
            if (selectedTab == 0) {
                HomeTopBar()
            }
        },
        bottomBar = {
            HomeBottomBar(selectedTab = selectedTab, onTabSelected = { selectedTab = it })
        }
    ) { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues)) {
            when (selectedTab) {
                0 -> {
                    if (uiState.isLoading) {
                        Box(
                            modifier         = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator(color = HBlue, strokeWidth = 3.dp)
                        }
                    } else {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .verticalScroll(rememberScrollState())
                                .background(HBg)
                        ) {
                            // ── Search bar ────────────────────────────────────────
                            HomeSearchBar()
                            Spacer(Modifier.height(24.dp))

                            // ── Đang chiếu ────────────────────────────────────────
                            if (uiState.nowPlayingMovies.isNotEmpty()) {
                                NowPlayingSection(
                                    movies      = uiState.nowPlayingMovies,
                                    onMovieClick = onMovieClick
                                )
                            }

                            Spacer(Modifier.height(32.dp))

                            // ── Sắp chiếu ─────────────────────────────────────────
                            if (uiState.upcomingMovies.isNotEmpty()) {
                                UpcomingSection(
                                    movies      = uiState.upcomingMovies,
                                    onMovieClick = onMovieClick
                                )
                            }

                            Spacer(Modifier.height(24.dp))
                        }
                    }
                }
                1 -> {
                    com.cinema.app.presentation.screens.ticket.TicketHistoryScreen()
                }
                else -> {
                    // Blank screen for Watchlist and Profile
                    Box(modifier = Modifier.fillMaxSize().background(HBg))
                }
            }
        }
    }
}

// ── Top Bar ────────────────────────────────────────────────────────────────
@Composable
private fun HomeTopBar() {
    Surface(color = HBg, shadowElevation = 0.dp) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 20.dp, vertical = 14.dp),
            verticalAlignment     = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Hamburger + App name
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector        = Icons.Filled.Menu,
                    contentDescription = "Menu",
                    tint               = HBlue,
                    modifier           = Modifier.size(24.dp)
                )
                Spacer(Modifier.width(12.dp))
                Text(
                    text  = "CINEPREMIERE",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight    = FontWeight.ExtraBold,
                        letterSpacing = 1.2.sp,
                        color         = HBlue
                    )
                )
            }

            // Avatar circle
            Box(
                modifier         = Modifier
                    .size(38.dp)
                    .clip(CircleShape)
                    .background(HBlue),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector        = Icons.Filled.Person,
                    contentDescription = "Hồ sơ",
                    tint               = Color.White,
                    modifier           = Modifier.size(22.dp)
                )
            }
        }
    }
}

// ── Search Bar ─────────────────────────────────────────────────────────────
@Composable
private fun HomeSearchBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(HSurface)
            .padding(horizontal = 16.dp, vertical = 13.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector        = Icons.Filled.Search,
            contentDescription = null,
            tint               = HTextSec,
            modifier           = Modifier.size(20.dp)
        )
        Spacer(Modifier.width(10.dp))
        Text(
            text     = "Tìm kiếm phim, rạp...",
            style    = MaterialTheme.typography.bodyMedium.copy(color = HTextSec),
            modifier = Modifier.weight(1f)
        )
        Icon(
            imageVector        = Icons.Filled.Mic,
            contentDescription = "Tìm bằng giọng nói",
            tint               = HTextSec,
            modifier           = Modifier.size(20.dp)
        )
    }
}

// ── Đang Chiếu ─────────────────────────────────────────────────────────────
@Composable
private fun NowPlayingSection(movies: List<Movie>, onMovieClick: (String) -> Unit) {
    // Header row
    Row(
        modifier              = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment     = Alignment.CenterVertically
    ) {
        Text(
            text  = "Đang chiếu",
            style = MaterialTheme.typography.headlineMedium.copy(
                fontWeight = FontWeight.Bold,
                color      = HText
            )
        )
        Text(
            text  = "Tất cả",
            style = MaterialTheme.typography.labelLarge.copy(color = HBlue)
        )
    }

    Spacer(Modifier.height(14.dp))

    LazyRow(
        contentPadding        = PaddingValues(horizontal = 20.dp),
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        items(movies, key = { it.id }) { movie ->
            NowPlayingCard(movie = movie, onClick = { onMovieClick(movie.id) })
        }
    }
}

@Composable
private fun NowPlayingCard(movie: Movie, onClick: () -> Unit) {
    val screenWidth  = LocalConfiguration.current.screenWidthDp.dp
    val cardWidth    = screenWidth * 0.68f
    val posterHeight = cardWidth * 1.22f

    Card(
        modifier = Modifier
            .width(cardWidth)
            .shadow(elevation = 6.dp, shape = RoundedCornerShape(18.dp), clip = false)
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick),
        shape  = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = HCardBg),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column {
            // ── Poster area ────────────────────────────────────────
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(posterHeight)
            ) {
                // Gradient poster background (fallback)
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                listOf(
                                    Color(movie.posterColorTop),
                                    Color(movie.posterColorBottom)
                                )
                            )
                        )
                )

                if (movie.posterUrl.isNotEmpty()) {
                    AsyncImage(
                        model = movie.posterUrl,
                        contentDescription = movie.title,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }

                // Diagonal shimmer
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.linearGradient(
                                listOf(Color.White.copy(0.05f), Color.Transparent)
                            )
                        )
                )

                // Bottom scrim for text readability
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .fillMaxHeight(0.55f)
                        .align(Alignment.BottomCenter)
                        .background(
                            Brush.verticalGradient(
                                listOf(Color.Transparent, Color.Black.copy(0.88f))
                            )
                        )
                )

                // Rating badge — top right
                Row(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(10.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color.Black.copy(0.55f))
                        .padding(horizontal = 8.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector        = Icons.Outlined.StarOutline,
                        contentDescription = null,
                        tint               = HGold,
                        modifier           = Modifier.size(12.dp)
                    )
                    Spacer(Modifier.width(3.dp))
                    Text(
                        text  = movie.rating.toString(),
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color      = Color.White
                        )
                    )
                }

                // Genre tags + title — bottom of poster
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(start = 14.dp, end = 14.dp, bottom = 14.dp)
                ) {
                    Text(
                        text  = movie.genres.take(2).joinToString(" • ") { it.uppercase() },
                        style = MaterialTheme.typography.labelSmall.copy(
                            letterSpacing = 0.7.sp,
                            color         = HGenreColor
                        )
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text     = movie.title,
                        style    = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color      = Color.White
                        ),
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            // ── "ĐẶT VÉ NGAY" button ──────────────────────────────
            Button(
                onClick  = onClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp)
                    .height(44.dp),
                shape  = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = HBlue),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 0.dp)
            ) {
                Text(
                    text  = "ĐẶT VÉ NGAY",
                    style = MaterialTheme.typography.labelLarge.copy(
                        letterSpacing = 0.5.sp,
                        color         = Color.White
                    )
                )
            }
        }
    }
}

// ── Sắp Chiếu ──────────────────────────────────────────────────────────────
@Composable
private fun UpcomingSection(movies: List<Movie>, onMovieClick: (String) -> Unit) {
    // Header row
    Row(
        modifier              = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment     = Alignment.CenterVertically
    ) {
        Text(
            text  = "Sắp chiếu",
            style = MaterialTheme.typography.headlineMedium.copy(
                fontWeight = FontWeight.Bold,
                color      = HText
            )
        )
        Text(
            text  = "Tháng 12",
            style = MaterialTheme.typography.labelLarge.copy(color = HBlue)
        )
    }

    Spacer(Modifier.height(14.dp))

    // 2-column grid using chunked rows
    val screenWidth  = LocalConfiguration.current.screenWidthDp.dp
    val horizPad     = 20.dp
    val gap          = 12.dp
    val itemWidth    = (screenWidth - horizPad * 2 - gap) / 2
    val posterHeight = itemWidth * 1.42f

    Column(
        modifier            = Modifier.padding(horizontal = horizPad),
        verticalArrangement = Arrangement.spacedBy(gap)
    ) {
        movies.chunked(2).forEach { rowMovies ->
            Row(horizontalArrangement = Arrangement.spacedBy(gap)) {
                rowMovies.forEach { movie ->
                    UpcomingCard(
                        movie        = movie,
                        onClick      = { onMovieClick(movie.id) },
                        posterHeight = posterHeight,
                        modifier     = Modifier.weight(1f)
                    )
                }
                // Pad if odd
                if (rowMovies.size == 1) Spacer(Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun UpcomingCard(
    movie: Movie,
    onClick: () -> Unit,
    posterHeight: androidx.compose.ui.unit.Dp,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.clickable(onClick = onClick)) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(posterHeight)
                .clip(RoundedCornerShape(14.dp))
        ) {
            // Gradient poster (fallback)
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            listOf(
                                Color(movie.posterColorTop),
                                Color(movie.posterColorBottom)
                            )
                        )
                    )
            )

            if (movie.posterUrl.isNotEmpty()) {
                AsyncImage(
                    model = movie.posterUrl,
                    contentDescription = movie.title,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }

            // Bottom scrim
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(0.45f)
                    .align(Alignment.BottomCenter)
                    .background(
                        Brush.verticalGradient(
                            listOf(Color.Transparent, Color.Black.copy(0.6f))
                        )
                    )
            )

            // Date badge — bottom left
            val dateParts = movie.releaseDate.split("/")
            val dateLabel = if (dateParts.size >= 2)
                "${dateParts[0]} THG ${dateParts[1]}"
            else movie.releaseDate

            Box(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(8.dp)
                    .clip(RoundedCornerShape(6.dp))
                    .background(Color.Black.copy(0.65f))
                    .padding(horizontal = 7.dp, vertical = 4.dp)
            ) {
                Text(
                    text  = dateLabel,
                    style = MaterialTheme.typography.labelSmall.copy(color = Color.White)
                )
            }
        }

        Spacer(Modifier.height(8.dp))
        Text(
            text     = movie.title,
            style    = MaterialTheme.typography.titleSmall.copy(
                fontWeight = FontWeight.SemiBold,
                color      = HText
            ),
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
        Spacer(Modifier.height(3.dp))
        Text(
            text     = movie.genres.take(2).joinToString(" • "),
            style    = MaterialTheme.typography.bodySmall.copy(color = HTextSec),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

// ── Bottom Navigation Bar ──────────────────────────────────────────────────
@Composable
private fun HomeBottomBar(selectedTab: Int, onTabSelected: (Int) -> Unit) {
    val items = listOf(
        Triple("Explore",   Icons.Filled.Explore,            Icons.Filled.Explore),
        Triple("Tickets",   Icons.Filled.ConfirmationNumber, Icons.Filled.ConfirmationNumber),
        Triple("Watchlist", Icons.Filled.BookmarkBorder,     Icons.Filled.Bookmark),
        Triple("Profile",   Icons.Filled.PersonOutline,      Icons.Filled.Person),
    )

    NavigationBar(
        containerColor = HBg,
        tonalElevation = 0.dp,
        modifier       = Modifier.shadow(elevation = 10.dp, spotColor = Color.Black.copy(0.1f))
    ) {
        items.forEachIndexed { index, (label, iconOutline, iconFilled) ->
            val selected = selectedTab == index
            NavigationBarItem(
                selected = selected,
                onClick  = { onTabSelected(index) },
                icon = {
                    Icon(
                        imageVector        = if (selected) iconFilled else iconOutline,
                        contentDescription = label,
                        modifier           = Modifier.size(24.dp)
                    )
                },
                label = {
                    Text(
                        text  = label,
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal
                        )
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor   = HBlue,
                    selectedTextColor   = HBlue,
                    unselectedIconColor = HTextSec,
                    unselectedTextColor = HTextSec,
                    indicatorColor      = HBlue.copy(alpha = 0.12f)
                )
            )
        }
    }
}
