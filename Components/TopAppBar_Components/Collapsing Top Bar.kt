import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandHorizontally
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkHorizontally
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch




import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.input.nestedscroll.nestedScroll

private val Background = Color(0xFF0B1120)
private val PrimaryBlue = Color(0xFF829FE3)
private val CardDark = Color(0xFF172238)
private val TextWhite = Color(0xFFF4F7FF)
private val MutedText = Color(0xFF9BAAC3)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CollapsingTopBarScreen() {

    val scrollBehavior =
        TopAppBarDefaults.exitUntilCollapsedScrollBehavior()

    var selectedCategory by remember {
        mutableStateOf("All")
    }

    val categories = listOf(
        "All", "Design", "Technology", "Lifestyle"
    )

    val articles = listOf(
        Triple("Modern UI Design", "Create beautiful interfaces with Compose.", "UI DESIGN"),
        Triple("Android Development", "Build powerful Android applications.", "ANDROID"),
        Triple("Material Design 3", "Explore modern Material components.", "MATERIAL 3"),
        Triple("Creative Animations", "Add smooth animations to your apps.", "ANIMATION"),
        Triple("Premium App Layouts", "Design clean and responsive screens.", "LAYOUTS")
    )

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .nestedScroll(scrollBehavior.nestedScrollConnection),

        containerColor = Background,

        topBar = {
            LargeTopAppBar(
                title = {
                    Column {
                        Text(
                            text = "WELCOME BACK",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 2.sp,
                            color = Color(0xFF263D68)
                        )

                        Text(
                            text = "Explore",
                            fontSize = 30.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color(0xFF101A32)
                        )
                    }
                },

                navigationIcon = {
                    IconButton(onClick = { }) {
                        Icon(
                            Icons.Default.Menu,
                            contentDescription = "Menu"
                        )
                    }
                },

                actions = {
                    IconButton(onClick = { }) {
                        Icon(
                            Icons.Default.Search,
                            contentDescription = "Search"
                        )
                    }

                    IconButton(onClick = { }) {
                        Icon(
                            Icons.Default.Notifications,
                            contentDescription = "Notifications"
                        )
                    }
                },

                scrollBehavior = scrollBehavior,

                colors = TopAppBarDefaults.largeTopAppBarColors(
                    containerColor = PrimaryBlue,
                    scrolledContainerColor = Color(0xFF6F8FD8),
                    titleContentColor = Color(0xFF101A32),
                    navigationIconContentColor = Color(0xFF101A32),
                    actionIconContentColor = Color(0xFF101A32)
                )
            )
        }
    ) { innerPadding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),

            contentPadding = PaddingValues(
                start = 20.dp,
                end = 20.dp,
                top = 20.dp,
                bottom = 30.dp
            ),

            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {

            item {
                Column {
                    Text(
                        text = "Discover Something New",
                        color = TextWhite,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(Modifier.height(6.dp))

                    Text(
                        text = "Explore ideas, inspiration and creativity.",
                        color = MutedText,
                        fontSize = 14.sp
                    )
                }
            }

            item {
                FeaturedCard()
            }

            item {
                Text(
                    text = "Categories",
                    color = TextWhite,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(12.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    categories.forEach { category ->

                        FilterChip(
                            selected = selectedCategory == category,
                            onClick = {
                                selectedCategory = category
                            },
                            label = {
                                Text(category)
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = PrimaryBlue,
                                selectedLabelColor = Background,
                                labelColor = MutedText
                            )
                        )
                    }
                }
            }

            item {
                Text(
                    text = "Latest Articles",
                    color = TextWhite,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            items(articles) { article ->
                ArticleCard(
                    title = article.first,
                    description = article.second,
                    category = article.third
                )
            }
        }
    }
}

@Composable
fun FeaturedCard() {

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(190.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(
                Brush.linearGradient(
                    colors = listOf(
                        Color(0xFF829FE3),
                        Color(0xFF526FC1),
                        Color(0xFF263D78)
                    )
                )
            )
            .padding(22.dp)
    ) {

        Column(
            modifier = Modifier.align(Alignment.CenterStart)
        ) {
            Text(
                text = "FEATURED COLLECTION",
                color = Color.White.copy(alpha = 0.8f),
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.5.sp
            )

            Spacer(Modifier.height(10.dp))

            Text(
                text = "Design Beyond\nLimits",
                color = Color.White,
                fontSize = 25.sp,
                fontWeight = FontWeight.ExtraBold,
                lineHeight = 30.sp
            )

            Spacer(Modifier.height(12.dp))

            Surface(
                shape = RoundedCornerShape(50.dp),
                color = Color.White
            ) {
                Text(
                    text = "Explore Now  →",
                    modifier = Modifier.padding(
                        horizontal = 16.dp,
                        vertical = 9.dp
                    ),
                    color = Color(0xFF263D78),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Icon(
            imageVector = Icons.Default.AutoAwesome,
            contentDescription = null,
            tint = Color.White.copy(alpha = 0.22f),
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .size(105.dp)
        )
    }
}

@Composable
fun ArticleCard(
    title: String,
    description: String,
    category: String
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(CardDark)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Box(
            modifier = Modifier
                .size(62.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(
                    Brush.linearGradient(
                        listOf(
                            PrimaryBlue,
                            Color(0xFF455FAD)
                        )
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.AutoAwesome,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(30.dp)
            )
        }

        Spacer(Modifier.width(14.dp))

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = category,
                color = PrimaryBlue,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp
            )

            Spacer(Modifier.height(5.dp))

            Text(
                text = title,
                color = TextWhite,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(5.dp))

            Text(
                text = description,
                color = MutedText,
                fontSize = 12.sp
            )
        }

        Icon(
            imageVector = Icons.Default.ChevronRight,
            contentDescription = "Open",
            tint = PrimaryBlue,
            modifier = Modifier.size(26.dp)
        )
    }
}
