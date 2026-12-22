

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF0B1120)
private val SurfaceDark = Color(0xFF151F32)
private val PrimaryBlue = Color(0xFF829FE3)
private val SecondaryText = Color(0xFF9CAAC0)



@Composable
fun SearchAppBarScreen() {
    var searchQuery by remember { mutableStateOf("") }
    var isSearchActive by remember { mutableStateOf(false) }
    var showFilters by remember { mutableStateOf(false) }

    val recentSearches = listOf(
        "Jetpack Compose",
        "Android Development",
        "Kotlin Tutorials",
        "UI Design"
    )

    val allItems = listOf(
        "Jetpack Compose",
        "Android Development",
        "Kotlin Programming",
        "Material Design 3",
        "UI Components",
        "App Development",
        "Search Bar Design",
        "Custom App Bar"
    )

    val filteredItems = allItems.filter {
        it.contains(searchQuery, ignoreCase = true)
    }

    val searchColor by animateColorAsState(
        targetValue = if (isSearchActive) PrimaryBlue
        else Color(0xFF29364D),
        label = "SearchBorder"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
    ) {

        // Premium Search Top App Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 15.dp)
                .padding(horizontal = 18.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            // Back Button
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(SurfaceDark)
                    .clickable {
                        if (isSearchActive) {
                            isSearchActive = false
                            searchQuery = ""
                        }
                    },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back",
                    tint = Color.White
                )
            }

            // Search Field
            Row(
                modifier = Modifier
                    .weight(1f)
                    .height(52.dp)
                    .clip(RoundedCornerShape(17.dp))
                    .background(SurfaceDark)
                    .padding(horizontal = 15.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Search",
                    tint = PrimaryBlue,
                    modifier = Modifier.size(23.dp)
                )

                Spacer(modifier = Modifier.width(10.dp))

                BasicTextField(
                    value = searchQuery,
                    onValueChange = {
                        searchQuery = it
                        isSearchActive = true
                    },
                    modifier = Modifier.weight(1f),
                    singleLine = true,
                    cursorBrush = SolidColor(PrimaryBlue),
                    textStyle = androidx.compose.ui.text.TextStyle(
                        color = Color.White,
                        fontSize = 14.sp
                    ),
                    decorationBox = { innerTextField ->
                        Box {
                            if (searchQuery.isEmpty()) {
                                Text(
                                    text = "Search anything...",
                                    color = SecondaryText,
                                    fontSize = 14.sp
                                )
                            }
                            innerTextField()
                        }
                    }
                )

                AnimatedVisibility(
                    visible = searchQuery.isNotEmpty()
                ) {
                    Icon(
                        imageVector = Icons.Default.Clear,
                        contentDescription = "Clear search",
                        tint = SecondaryText,
                        modifier = Modifier
                            .size(21.dp)
                            .clickable {
                                searchQuery = ""
                            }
                    )
                }
            }

            // Filter Button
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(15.dp))
                    .background(PrimaryBlue)
                    .clickable {
                        showFilters = true
                    },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Tune,
                    contentDescription = "Filters",
                    tint = Background
                )
            }
        }

        // Header
        Text(
            text = if (searchQuery.isBlank())
                "Explore"
            else
                "Search Results",
            color = Color.White,
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(
                start = 22.dp,
                top = 20.dp,
                bottom = 6.dp
            )
        )

        Text(
            text = if (searchQuery.isBlank())
                "Find what you're looking for"
            else
                "${filteredItems.size} results found",
            color = SecondaryText,
            fontSize = 13.sp,
            modifier = Modifier.padding(
                start = 22.dp,
                bottom = 20.dp
            )
        )

        // Recent Searches
        if (searchQuery.isBlank()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 22.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    Icons.Default.History,
                    contentDescription = null,
                    tint = PrimaryBlue,
                    modifier = Modifier.size(19.dp)
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    "Recent Searches",
                    color = Color.White,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp
                )
            }

            Spacer(Modifier.height(14.dp))

            Column(
                modifier = Modifier.padding(horizontal = 18.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                recentSearches.forEach { item ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(SurfaceDark)
                            .clickable {
                                searchQuery = item
                                isSearchActive = true
                            }
                            .padding(15.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.History,
                            contentDescription = null,
                            tint = SecondaryText
                        )
                        Spacer(Modifier.width(12.dp))
                        Text(
                            item,
                            color = Color.White,
                            fontSize = 14.sp
                        )
                    }
                }
            }
        } else {
            // Live Search Results
            LazyColumn(
                contentPadding = PaddingValues(
                    horizontal = 18.dp,
                    vertical = 8.dp
                ),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(filteredItems) { item ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(SurfaceDark)
                            .clickable {
                                searchQuery = item
                            }
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.Search,
                            contentDescription = null,
                            tint = PrimaryBlue
                        )
                        Spacer(Modifier.width(12.dp))
                        Text(
                            item,
                            color = Color.White,
                            fontSize = 15.sp
                        )
                    }
                }

                if (filteredItems.isEmpty()) {
                    item {
                        Text(
                            "No results found",
                            color = SecondaryText,
                            modifier = Modifier.padding(20.dp)
                        )
                    }
                }
            }
        }
    }

    // Filter Dialog
    if (showFilters) {
        AlertDialog(
            onDismissRequest = { showFilters = false },
            containerColor = SurfaceDark,
            title = {
                Text(
                    "Search Filters",
                    color = Color.White
                )
            },
            text = {
                Text(
                    "Customize your search experience.",
                    color = SecondaryText
                )
            },
            confirmButton = {
                TextButton(
                    onClick = { showFilters = false }
                ) {
                    Text("Apply", color = PrimaryBlue)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showFilters = false }
                ) {
                    Text("Cancel", color = SecondaryText)
                }
            }
        )
    }
}
