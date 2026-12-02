package com.ranmasterapp.canva_preview

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandHorizontally
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkHorizontally
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CollapsingProfileScreen() {

    val background = Color(0xFF0B1120)
    val surface = Color(0xFF172337)
    val accent = Color(0xFF14B8A6)
    val white = Color(0xFFF8FAFC)
    val muted = Color(0xFF94A3B8)

    val density = LocalDensity.current

    val expandedHeight = 280.dp
    val collapsedHeight = 76.dp

    val expandedPx = with(density) { expandedHeight.toPx() }
    val collapsedPx = with(density) { collapsedHeight.toPx() }
    val collapseRange = expandedPx - collapsedPx

    var toolbarOffset by remember {
        mutableFloatStateOf(0f)
    }

    val scrollFraction by remember {
        derivedStateOf {
            (-toolbarOffset / collapseRange).coerceIn(0f, 1f)
        }
    }

    val nestedScrollConnection = remember(collapseRange) {
        object : NestedScrollConnection {

            override fun onPreScroll(
                available: Offset,
                source: NestedScrollSource
            ): Offset {
                val delta = available.y

                if (delta < 0 && toolbarOffset > -collapseRange) {
                    val previous = toolbarOffset
                    toolbarOffset = (toolbarOffset + delta)
                        .coerceIn(-collapseRange, 0f)

                    return Offset(
                        x = 0f,
                        y = toolbarOffset - previous
                    )
                }

                return Offset.Zero
            }

            override fun onPostScroll(
                consumed: Offset,
                available: Offset,
                source: NestedScrollSource
            ): Offset {
                val delta = available.y

                if (delta > 0 && toolbarOffset < 0f) {
                    val previous = toolbarOffset
                    toolbarOffset = (toolbarOffset + delta)
                        .coerceIn(-collapseRange, 0f)

                    return Offset(
                        x = 0f,
                        y = toolbarOffset - previous
                    )
                }

                return Offset.Zero
            }
        }
    }

    val posts = listOf(
        ProfilePost(
            "Exploring new places and creating memories ✨",
            "2 hours ago",
            Icons.Default.Explore,
            Color(0xFF2563EB)
        ),
        ProfilePost(
            "Building something amazing today! 🚀",
            "Yesterday",
            Icons.Default.Code,
            Color(0xFF7C3AED)
        ),
        ProfilePost(
            "Good vibes, great moments and new goals.",
            "2 days ago",
            Icons.Default.Favorite,
            Color(0xFFDB2777)
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(background)
            .nestedScroll(nestedScrollConnection)
    ) {

        // Scrollable content
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                top = expandedHeight,
                bottom = 30.dp
            ),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {

            // Profile action buttons
            item {

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 10.dp)
                        .padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    Button(
                        onClick = {},
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = accent
                        ),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Icon(
                            Icons.Default.PersonAdd,
                            contentDescription = null
                        )
                        Spacer(Modifier.width(8.dp))
                        Text("Follow")
                    }

                    OutlinedButton(
                        onClick = {},
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp),
                        border = BorderStroke(
                            1.dp,
                            accent.copy(alpha = 0.6f)
                        ),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Icon(
                            Icons.Default.Message,
                            contentDescription = null,
                            tint = accent
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(
                            "Message",
                            color = white
                        )
                    }
                }
            }

            // About section
            item {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(surface)
                        .padding(18.dp)
                ) {

                    Text(
                        "About Me",
                        color = white,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(Modifier.height(10.dp))

                    Text(
                        "Android Developer | UI Designer | Tech Enthusiast. " +
                                "Creating beautiful digital experiences with passion.",
                        color = muted,
                        fontSize = 14.sp,
                        lineHeight = 22.sp
                    )

                    Spacer(Modifier.height(14.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.LocationOn,
                            null,
                            tint = accent,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            "Karachi, Pakistan",
                            color = muted,
                            fontSize = 13.sp
                        )
                    }
                }
            }

            // Posts heading
            item {

                Text(
                    "Recent Posts",
                    color = white,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
            }

            // Posts list
            items(posts) { post ->

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(surface)
                        .padding(16.dp)
                ) {

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .clip(CircleShape)
                                .background(post.color.copy(alpha = 0.2f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                post.icon,
                                null,
                                tint = post.color
                            )
                        }

                        Spacer(Modifier.width(12.dp))

                        Column {
                            Text(
                                "Alex Morgan",
                                color = white,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            )
                            Text(
                                post.time,
                                color = muted,
                                fontSize = 12.sp
                            )
                        }
                    }

                    Spacer(Modifier.height(14.dp))

                    Text(
                        post.description,
                        color = white,
                        fontSize = 14.sp,
                        lineHeight = 21.sp
                    )

                    Spacer(Modifier.height(16.dp))

                    HorizontalDivider(
                        color = Color.White.copy(alpha = 0.08f)
                    )

                    Spacer(Modifier.height(12.dp))

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(24.dp)
                    ) {
                        Icon(
                            Icons.Default.FavoriteBorder,
                            null,
                            tint = muted,
                            modifier = Modifier.size(20.dp)
                        )
                        Icon(
                            Icons.Default.ChatBubbleOutline,
                            null,
                            tint = muted,
                            modifier = Modifier.size(20.dp)
                        )
                        Icon(
                            Icons.Default.Share,
                            null,
                            tint = muted,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
        }

        // Collapsing Profile Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(
                    with(density) {
                        (expandedPx + toolbarOffset).toDp()
                    }
                )
                .clip(
                    RoundedCornerShape(
                        bottomStart = 28.dp,
                        bottomEnd = 28.dp
                    )
                )
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            Color(0xFF123D55),
                            Color(0xFF172554),
                            Color(0xFF241447)
                        )
                    )
                )
        ) {

            // Decorative glow
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = 55.dp, y = (-55).dp)
                    .size(190.dp)
                    .background(
                        accent.copy(alpha = 0.18f),
                        CircleShape
                    )
            )

            // Expanded profile content
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer {
                        alpha = 1f - scrollFraction
                    }
                    .padding(
                        start = 20.dp,
                        end = 20.dp,
                        top = 65.dp,
                        bottom = 16.dp
                    ),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {

                Box(
                    modifier = Modifier
                        .size(86.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.linearGradient(
                                listOf(
                                    accent,
                                    Color(0xFF6366F1)
                                )
                            )
                        )
                        .border(
                            3.dp,
                            Color.White.copy(alpha = 0.8f),
                            CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "AM",
                        color = white,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }

                Spacer(Modifier.height(10.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "Alex Morgan",
                        color = white,
                        fontSize = 23.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(Modifier.width(5.dp))

                    Icon(
                        Icons.Default.Verified,
                        null,
                        tint = accent,
                        modifier = Modifier.size(19.dp)
                    )
                }

                Text(
                    "@alexmorgan",
                    color = Color.White.copy(alpha = 0.65f),
                    fontSize = 13.sp
                )

                Spacer(Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    ProfileStat("Posts", "128", white, muted)
                    ProfileStat("Followers", "24.8K", white, muted)
                    ProfileStat("Following", "860", white, muted)
                }
            }
        }

        // Top toolbar
        // Top Collapsing Toolbar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(top = 10.dp)
                .height(collapsedHeight)
                .background(
                    if (scrollFraction > 0.8f)
                        Color(0xFF111B2D)
                    else
                        Color.Transparent
                )
                .padding(horizontal = 20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            // Expanded / Collapsed Profile Content
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                // Small Avatar appears on collapse
                AnimatedVisibility(
                    visible = scrollFraction > 0.6f,
                    enter = fadeIn() + expandHorizontally(),
                    exit = fadeOut() + shrinkHorizontally()
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(
                                Brush.linearGradient(
                                    listOf(
                                        accent,
                                        Color(0xFF6366F1)
                                    )
                                )
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "AM",
                            color = Color.White,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.width(10.dp))
                }

                Column {

                    Text(
                        text = if (scrollFraction > 0.6f)
                            "Alex Morgan"
                        else
                            "PROFILE",
                        color = white,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )

                    AnimatedVisibility(
                        visible = scrollFraction > 0.6f
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Verified,
                                contentDescription = null,
                                tint = accent,
                                modifier = Modifier.size(13.dp)
                            )

                            Spacer(modifier = Modifier.width(5.dp))

                            Text(
                                text = "24.8K Followers",
                                color = muted,
                                fontSize = 11.sp
                            )
                        }
                    }
                }
            }

            IconButton(onClick = {}) {
                Icon(
                    imageVector = Icons.Default.MoreVert,
                    contentDescription = "More options",
                    tint = white
                )
            }
        }/* Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 10.dp) // Top se automatic space
                .height(collapsedHeight)
                .background(
                    if (scrollFraction > 0.8f)
                        Color(0xFF111B2D)
                    else
                        Color.Transparent
                )
                .padding(horizontal = 20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Text(
                text = if (scrollFraction > 0.6f)
                    "Alex Morgan"
                else
                    "PROFILE",
                color = white,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            IconButton(onClick = {}) {
                Icon(
                    Icons.Default.MoreVert,
                    contentDescription = "More options",
                    tint = white
                )
            }
        }*/
    }
}
@Composable
fun ProfileStat(
    label: String,
    value: String,
    textColor: Color,
    mutedColor: Color
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = value,
            color = textColor,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = label,
            color = mutedColor,
            fontSize = 12.sp
        )
    }
}
data class ProfilePost(
    val description: String,
    val time: String,
    val icon: ImageVector,
    val color: Color
)
