import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.cos
import kotlin.math.sin
@Composable
fun CircularMenuScreen() {
    var isExpanded by remember { mutableStateOf(false) }

    val background = Color(0xFF0B1220)
    val surface = Color(0xFF172337)
    val accent = Color(0xFF14B8A6)
    val white = Color(0xFFF8FAFC)

    val menuItems = listOf(
        Icons.Default.Home,
        Icons.Default.Favorite,
        Icons.Default.ShoppingCart,
        Icons.Default.Notifications,
        Icons.Default.Person,
        Icons.Default.Settings
    )

    val labels = listOf(
        "Home", "Favorite", "Cart",
        "Alerts", "Profile", "Settings"
    )

    val radius = 118.dp

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(background),
        contentAlignment = Alignment.Center
    ) {

        // Background decorative glow
        Box(
            modifier = Modifier
                .size(290.dp)
                .background(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            accent.copy(alpha = 0.13f),
                            Color.Transparent
                        )
                    ),
                    shape = CircleShape
                )
        )

        // Menu Items
        menuItems.forEachIndexed { index, icon ->

            val angle = Math.toRadians(
                (index * 60.0) - 90.0
            )

            val x = cos(angle) * radius.value
            val y = sin(angle) * radius.value

            val animatedScale by animateFloatAsState(
                targetValue = if (isExpanded) 1f else 0f,
                animationSpec = spring(
                    dampingRatio = 0.65f,
                    stiffness = 350f
                ),
                label = "menuScale"
            )

            Box(
                modifier = Modifier
                    .align(Alignment.Center)
                    .offset(
                        x = (x * animatedScale).dp,
                        y = (y * animatedScale).dp
                    )
                    .size(64.dp)
                    .graphicsLayer {
                        scaleX = animatedScale
                        scaleY = animatedScale
                        alpha = animatedScale
                    }
                    .shadow(
                        elevation = 12.dp,
                        shape = CircleShape,
                        ambientColor = accent.copy(alpha = 0.2f),
                        spotColor = accent.copy(alpha = 0.2f)
                    )
                    .clip(CircleShape)
                    .background(surface)
                    .border(
                        width = 1.dp,
                        color = accent.copy(alpha = 0.35f),
                        shape = CircleShape
                    )
                    .clickable {
                        // Menu item click
                    },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = labels[index],
                    tint = accent,
                    modifier = Modifier.size(26.dp)
                )
            }
        }

        // Center Menu Button
        Box(
            modifier = Modifier
                .size(88.dp)
                .shadow(
                    elevation = 24.dp,
                    shape = CircleShape,
                    spotColor = accent.copy(alpha = 0.6f)
                )
                .clip(CircleShape)
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(
                            Color(0xFF20D6C1),
                            Color(0xFF0F766E)
                        )
                    )
                )
                .border(
                    2.dp,
                    Color.White.copy(alpha = 0.15f),
                    CircleShape
                )
                .clickable {
                    isExpanded = !isExpanded
                },
            contentAlignment = Alignment.Center
        ) {
            AnimatedContent(
                targetState = isExpanded,
                label = "menuIcon"
            ) { expanded ->
                Icon(
                    imageVector = if (expanded)
                        Icons.Default.Close
                    else
                        Icons.Default.Menu,
                    contentDescription = "Toggle Menu",
                    tint = Color.White,
                    modifier = Modifier.size(34.dp)
                )
            }
        }
    }
}
