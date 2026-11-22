import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.RocketLaunch
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch

@Composable
fun OnboardingPagerScreen() {

    val pages = listOf(
        OnboardingPage(
            title = "Discover Amazing Features",
            description = "Explore powerful tools designed to make your experience simple and enjoyable.",
            icon = Icons.Default.Explore,
            accent = Color(0xFF14B8A6)
        ),
        OnboardingPage(
            title = "Create Your Own Style",
            description = "Personalize everything and make the app experience truly yours.",
            icon = Icons.Default.Palette,
            accent = Color(0xFF8B5CF6)
        ),
        OnboardingPage(
            title = "Ready to Get Started?",
            description = "Everything you need is right here. Let's begin your journey!",
            icon = Icons.Default.RocketLaunch,
            accent = Color(0xFFFF8A00)
        )
    )

    val pagerState = rememberPagerState(
        initialPage = 0,
        pageCount = { pages.size }
    )

    val scope = rememberCoroutineScope()

    val currentPage = pagerState.currentPage
    val isLastPage = currentPage == pages.lastIndex

    val background = Color(0xFF0B1120)
    val surface = Color(0xFF151F32)
    val white = Color(0xFFF8FAFC)
    val muted = Color(0xFF94A3B8)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(background)
    ) {

        // Background glow
        Box(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .size(350.dp)
                .offset(y = (-100).dp)
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            Color(0xFF14B8A6).copy(alpha = 0.16f),
                            Color.Transparent
                        )
                    ),
                    CircleShape
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp)
        ) {

            // Top bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 24.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = "WELCOME",
                    color = Color(0xFF14B8A6),
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp
                )

                TextButton(
                    onClick = {
                        scope.launch {
                            pagerState.animateScrollToPage(
                                pages.lastIndex
                            )
                        }
                    }
                ) {
                    Text(
                        text = "Skip",
                        color = muted,
                        fontSize = 15.sp
                    )
                }
            }

            // Pager
            HorizontalPager(
                state = pagerState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                pageSpacing = 16.dp
            ) { pageIndex ->

                val page = pages[pageIndex]

                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {

                    // Illustration
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(320.dp),
                        contentAlignment = Alignment.Center
                    ) {

                        // Outer circle
                        Box(
                            modifier = Modifier
                                .size(250.dp)
                                .background(
                                    page.accent.copy(alpha = 0.08f),
                                    CircleShape
                                )
                                .border(
                                    1.dp,
                                    page.accent.copy(alpha = 0.25f),
                                    CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {

                            // Inner circle
                            Box(
                                modifier = Modifier
                                    .size(190.dp)
                                    .shadow(
                                        25.dp,
                                        CircleShape,
                                        spotColor = page.accent.copy(alpha = 0.4f)
                                    )
                                    .background(
                                        Brush.linearGradient(
                                            colors = listOf(
                                                page.accent,
                                                page.accent.copy(
                                                    red = page.accent.red * 0.65f,
                                                    green = page.accent.green * 0.65f,
                                                    blue = page.accent.blue * 0.65f
                                                )
                                            )
                                        ),
                                        CircleShape
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                AnimatedOnboardingIcon(
                                    icon = page.icon,
                                    accent = page.accent,
                                    page = pageIndex
                                )
/*
                                Icon(
                                    imageVector = page.icon,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(85.dp)
                                )
*/
                            }
                        }

                        // Floating badge
                        Box(
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .padding(end = 48.dp, top = 35.dp)
                                .size(58.dp)
                                .shadow(12.dp, CircleShape)
                                .background(surface, CircleShape)
                                .border(
                                    1.dp,
                                    page.accent.copy(alpha = 0.5f),
                                    CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = null,
                                tint = page.accent,
                                modifier = Modifier.size(28.dp)
                            )
                        }

                        // Small floating dot
                        Box(
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .padding(start = 60.dp, bottom = 45.dp)
                                .size(18.dp)
                                .background(page.accent, CircleShape)
                        )
                    }

                    Spacer(modifier = Modifier.height(30.dp))

                    // Title
                    Text(
                        text = page.title,
                        color = white,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        lineHeight = 36.sp
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Description
                    Text(
                        text = page.description,
                        color = muted,
                        fontSize = 15.sp,
                        lineHeight = 24.sp,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 12.dp)
                    )
                }
            }

            // Page Indicator
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 28.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {

                pages.indices.forEach { index ->

                    val selected = currentPage == index

                    val width by animateDpAsState(
                        targetValue = if (selected) 32.dp else 8.dp,
                        label = "indicatorWidth"
                    )

                    Box(
                        modifier = Modifier
                            .padding(horizontal = 4.dp)
                            .height(8.dp)
                            .width(width)
                            .clip(CircleShape)
                            .background(
                                if (selected) pages[index].accent
                                else Color(0xFF334155)
                            )
                    )
                }
            }

            // Bottom Button
            Button(
                onClick = {
                    if (!isLastPage) {
                        scope.launch {
                            pagerState.animateScrollToPage(
                                currentPage + 1
                            )
                        }
                    } else {
                        // Get Started action
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp),
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = pages[currentPage].accent
                )
            ) {

                Text(
                    text = if (isLastPage) "Get Started" else "Continue",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )

                Spacer(modifier = Modifier.width(10.dp))

                Icon(
                    imageVector = if (isLastPage)
                        Icons.Default.Check
                    else
                        Icons.Default.ArrowForward,
                    contentDescription = null
                )
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}
data class OnboardingPage(
    val title: String,
    val description: String,
    val icon: ImageVector,
    val accent: Color
)
@Composable
fun AnimatedOnboardingIcon(
    icon: ImageVector,
    accent: Color,
    page: Int
) {
    val infiniteTransition = rememberInfiniteTransition(label = "iconAnimation")

    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = if (page == 1) 1.08f else 1.12f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 1200,
                easing = FastOutSlowInEasing
            ),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )

    val rotation by infiniteTransition.animateFloat(
        initialValue = -8f,
        targetValue = 8f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 1800,
                easing = FastOutSlowInEasing
            ),
            repeatMode = RepeatMode.Reverse
        ),
        label = "rotation"
    )

    val floatingY by infiniteTransition.animateFloat(
        initialValue = -8f,
        targetValue = 8f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 1500,
                easing = FastOutSlowInEasing
            ),
            repeatMode = RepeatMode.Reverse
        ),
        label = "floating"
    )

    Icon(
        imageVector = icon,
        contentDescription = null,
        tint = Color.White,
        modifier = Modifier
            .size(85.dp)
            .graphicsLayer {
                when (page) {
                    0 -> {
                        scaleX = pulseScale
                        scaleY = pulseScale
                        rotationZ = rotation * 0.5f
                    }

                    1 -> {
                        scaleX = pulseScale
                        scaleY = pulseScale
                        rotationZ = rotation
                    }

                    2 -> {
                        scaleX = 1.05f
                        scaleY = 1.05f
                        translationY = floatingY * density
                    }
                }
            }
    )
}
