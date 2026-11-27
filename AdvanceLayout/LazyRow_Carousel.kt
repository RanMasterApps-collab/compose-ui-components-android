import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.RocketLaunch
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
@Composable
fun MovieCarouselScreen() {

    val movies = listOf(
        MovieItem(
            1, "Interstellar", "Sci-Fi",
            "8.7", "2h 49m",
            Color(0xFF263B78), Color(0xFF10182E),
            Icons.Default.RocketLaunch
        ),
        MovieItem(
            2, "The Batman", "Action",
            "8.3", "2h 56m",
            Color(0xFF9B2020), Color(0xFF251212),
            Icons.Default.DarkMode
        ),
        MovieItem(
            3, "Avatar", "Adventure",
            "7.9", "3h 12m",
            Color(0xFF167BA5), Color(0xFF092F48),
            Icons.Default.Water
        ),
        MovieItem(
            4, "Inception", "Sci-Fi",
            "8.8", "2h 28m",
            Color(0xFF8050C9), Color(0xFF201039),
            Icons.Default.Psychology
        ),
        MovieItem(
            5, "Joker", "Drama",
            "8.4", "2h 02m",
            Color(0xFFB66C21), Color(0xFF38200E),
            Icons.Default.TheaterComedy
        ),
        MovieItem(
            6, "Avengers", "Action",
            "8.5", "2h 23m",
            Color(0xFF207A70), Color(0xFF0C2827),
            Icons.Default.Bolt
        )
    )

    val categories = listOf(
        "All", "Action", "Sci-Fi", "Adventure", "Drama"
    )

    var selectedCategory by remember {
        mutableStateOf("All")
    }

    var watchlist by remember {
        mutableStateOf(setOf<Int>())
    }

    val filteredMovies = movies.filter {
        selectedCategory == "All" ||
                it.category == selectedCategory
    }

    val background = Color(0xFF0B1020)
    val surface = Color(0xFF171F32)
    val textWhite = Color(0xFFF8FAFC)
    val muted = Color(0xFF94A3B8)
    val accent = Color(0xFF14B8A6)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(background)
    ) {

        // Top Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 22.dp, vertical = 20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Column {
                Text(
                    text = "CINEMA",
                    color = accent,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 3.sp
                )

                Text(
                    text = "Discover Movies",
                    color = textWhite,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Box(
                modifier = Modifier
                    .size(46.dp)
                    .background(surface, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Search",
                    tint = textWhite
                )
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 30.dp),
            verticalArrangement = Arrangement.spacedBy(26.dp)
        ) {

            // Featured Movie
            item {

                Column(
                    modifier = Modifier.padding(horizontal = 20.dp)
                ) {

                    Text(
                        text = "FEATURED",
                        color = muted,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 2.sp
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    FeaturedMovieCard(
                        accent = accent,
                        textWhite = textWhite
                    )
                }
            }

            // Category Chips
            item {

                Column {

                    Text(
                        text = "Browse Categories",
                        color = textWhite,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 20.dp)
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState())
                            .padding(horizontal = 20.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {

                        categories.forEach { category ->

                            val selected =
                                selectedCategory == category

                            FilterChip(
                                selected = selected,
                                onClick = {
                                    selectedCategory = category
                                },
                                label = {
                                    Text(category)
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = accent,
                                    selectedLabelColor = Color.White,
                                    containerColor = surface,
                                    labelColor = muted
                                ),
                                shape = RoundedCornerShape(50.dp),
                                border = FilterChipDefaults.filterChipBorder(
                                    enabled = true,
                                    selected = selected,
                                    borderColor = Color.Transparent,
                                    selectedBorderColor = Color.Transparent
                                )
                            )
                        }
                    }
                }
            }

            // Movie Carousel
            item {

                Column {

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {

                        Text(
                            text = "Popular Movies",
                            color = textWhite,
                            fontSize = 19.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "See All  →",
                            color = accent,
                            fontSize = 13.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(15.dp))

                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 20.dp),
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {

                        items(
                            filteredMovies,
                            key = { it.id }
                        ) { movie ->

                            MoviePosterCard(
                                movie = movie,
                                isSaved = movie.id in watchlist,
                                onWatchlistClick = {
                                    watchlist = if (movie.id in watchlist) {
                                        watchlist - movie.id
                                    } else {
                                        watchlist + movie.id
                                    }
                                },
                                textWhite = textWhite,
                                muted = muted
                            )
                        }
                    }
                }
            }

            // Trending Section
            item {

                Column {

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Icon(
                            imageVector = Icons.Default.LocalFireDepartment,
                            contentDescription = null,
                            tint = Color(0xFFFF8A00)
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        Text(
                            text = "Trending Now",
                            color = textWhite,
                            fontSize = 19.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(15.dp))

                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 20.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {

                        items(movies.take(4)) { movie ->

                            TrendingMovieCard(
                                movie = movie,
                                textWhite = textWhite,
                                muted = muted
                            )
                        }
                    }
                }
            }

            // Watchlist
            item {

                val savedMovies = movies.filter {
                    it.id in watchlist
                }

                Column(
                    modifier = Modifier.padding(horizontal = 20.dp)
                ) {

                    Text(
                        text = "My Watchlist  (${savedMovies.size})",
                        color = textWhite,
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    if (savedMovies.isEmpty()) {

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    surface,
                                    RoundedCornerShape(18.dp)
                                )
                                .padding(20.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "Save movies to watch them later 🎬",
                                color = muted,
                                fontSize = 14.sp
                            )
                        }

                    } else {

                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {

                            items(savedMovies) { movie ->

                                MoviePosterCard(
                                    movie = movie,
                                    isSaved = true,
                                    onWatchlistClick = {
                                        watchlist = watchlist - movie.id
                                    },
                                    textWhite = textWhite,
                                    muted = muted
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
@Composable
fun MoviePosterCard(
    movie: MovieItem,
    isSaved: Boolean,
    onWatchlistClick: () -> Unit,
    textWhite: Color,
    muted: Color
) {
    Column(
        modifier = Modifier.width(155.dp)
    ) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(215.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            movie.color1,
                            movie.color2
                        )
                    )
                )
        ) {

            // Decorative glow
            Box(
                modifier = Modifier
                    .align(Alignment.Center)
                    .size(130.dp)
                    .background(
                        movie.color1.copy(alpha = 0.5f),
                        CircleShape
                    )
            )

            Icon(
                imageVector = movie.icon,
                contentDescription = movie.title,
                tint = Color.White.copy(alpha = 0.85f),
                modifier = Modifier
                    .align(Alignment.Center)
                    .size(75.dp)
            )

            // Movie category
            Box(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(10.dp)
                    .background(
                        Color.Black.copy(alpha = 0.35f),
                        RoundedCornerShape(50.dp)
                    )
                    .padding(horizontal = 10.dp, vertical = 6.dp)
            ) {

                Text(
                    text = movie.category,
                    color = Color.White,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Medium
                )
            }

            // Watchlist Button
            IconButton(
                onClick = onWatchlistClick,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(6.dp)
                    .size(36.dp)
                    .background(
                        Color.Black.copy(alpha = 0.35f),
                        CircleShape
                    )
            ) {

                Icon(
                    imageVector = if (isSaved)
                        Icons.Default.Favorite
                    else
                        Icons.Default.BookmarkBorder,
                    contentDescription = "Watchlist",
                    tint = if (isSaved)
                        Color(0xFFFF4D6D)
                    else
                        Color.White,
                    modifier = Modifier.size(19.dp)
                )
            }

            // Rating
            Row(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = null,
                    tint = Color(0xFFFFC857),
                    modifier = Modifier.size(15.dp)
                )

                Spacer(modifier = Modifier.width(4.dp))

                Text(
                    text = movie.rating,
                    color = Color.White,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = movie.title,
            color = textWhite,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 1
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = movie.duration,
            color = muted,
            fontSize = 12.sp
        )
    }
}
@Composable
fun FeaturedMovieCard(
    accent: Color,
    textWhite: Color
) {

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(230.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(
                Brush.linearGradient(
                    colors = listOf(
                        Color(0xFF153D64),
                        Color(0xFF12192B),
                        Color(0xFF35185C)
                    )
                )
            )
    ) {

        Icon(
            imageVector = Icons.Default.Movie,
            contentDescription = null,
            tint = Color.White.copy(alpha = 0.08f),
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .size(190.dp)
        )

        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(22.dp)
        ) {

            Text(
                text = "EDITOR'S PICK",
                color = accent,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Interstellar",
                color = textWhite,
                fontSize = 28.sp,
                fontWeight = FontWeight.ExtraBold
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Sci-Fi  •  2h 49m  •  ⭐ 8.7",
                color = Color.White.copy(alpha = 0.75f),
                fontSize = 12.sp
            )

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier
                    .background(
                        accent,
                        RoundedCornerShape(50.dp)
                    )
                    .padding(
                        horizontal = 18.dp,
                        vertical = 10.dp
                    ),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Icon(
                    imageVector = Icons.Default.PlayArrow,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(20.dp)
                )

                Spacer(modifier = Modifier.width(5.dp))

                Text(
                    text = "Watch Trailer",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp
                )
            }
        }
    }
}
@Composable
fun TrendingMovieCard(
    movie: MovieItem,
    textWhite: Color,
    muted: Color
) {

    Row(
        modifier = Modifier
            .width(260.dp)
            .background(
                Color(0xFF171F32),
                RoundedCornerShape(18.dp)
            )
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Box(
            modifier = Modifier
                .size(85.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(
                    Brush.linearGradient(
                        listOf(
                            movie.color1,
                            movie.color2
                        )
                    )
                ),
            contentAlignment = Alignment.Center
        ) {

            Icon(
                imageVector = movie.icon,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(38.dp)
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        Column(
            modifier = Modifier.weight(1f)
        ) {

            Text(
                text = movie.title,
                color = textWhite,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                maxLines = 1
            )

            Spacer(modifier = Modifier.height(5.dp))

            Text(
                text = movie.category,
                color = muted,
                fontSize = 12.sp
            )

            Spacer(modifier = Modifier.height(5.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = null,
                    tint = Color(0xFFFFC857),
                    modifier = Modifier.size(14.dp)
                )

                Spacer(modifier = Modifier.width(4.dp))

                Text(
                    text = movie.rating,
                    color = textWhite,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
data class MovieItem(
    val id: Int,
    val title: String,
    val category: String,
    val rating: String,
    val duration: String,
    val color1: Color,
    val color2: Color,
    val icon: ImageVector
)
