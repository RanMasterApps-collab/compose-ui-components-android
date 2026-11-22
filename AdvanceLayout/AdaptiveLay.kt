@Composable
fun AdaptiveDashboardScreen() {

    val background = Color(0xFFF5F7FA)
    val navy = Color(0xFF102A43)
    val teal = Color(0xFF14B8A6)
    val purple = Color(0xFF6C63FF)
    val orange = Color(0xFFFF8A00)

    BoxWithConstraints(
        modifier = Modifier.fillMaxSize()
    ) {

        val isTablet = maxWidth >= 600.dp

        val horizontalPadding = if (isTablet) 32.dp else 20.dp

        val cardColumns = if (isTablet) 4 else 2

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(background)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = horizontalPadding, vertical = 20.dp)
                .padding(top = 24.dp, bottom = 24.dp)
        ) {

            // HEADER
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Good Morning 👋",
                        fontSize = if (isTablet) 20.sp else 16.sp,
                        color = Color.Gray
                    )

                    Text(
                        text = "Dashboard",
                        fontSize = if (isTablet) 34.sp else 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = navy
                    )
                }

                Box(
                    modifier = Modifier
                        .size(if (isTablet) 60.dp else 50.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFE1F5F2)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "Profile",
                        tint = teal,
                        modifier = Modifier.size(28.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // WELCOME CARD
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = navy
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = "Your Overview",
                            color = Color.White.copy(alpha = 0.7f),
                            fontSize = 14.sp
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Let's check your\nperformance today",
                            color = Color.White,
                            fontSize = if (isTablet) 28.sp else 22.sp,
                            fontWeight = FontWeight.Bold,
                            lineHeight = 32.sp
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = "View Analytics  →",
                            color = Color(0xFF5EEAD4),
                            fontWeight = FontWeight.SemiBold
                        )
                    }

                    Icon(
                        imageVector = Icons.Default.BarChart,
                        contentDescription = null,
                        tint = teal,
                        modifier = Modifier.size(if (isTablet) 80.dp else 60.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // SECTION TITLE
            Text(
                text = "Statistics",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = navy
            )

            Spacer(modifier = Modifier.height(16.dp))

            // ADAPTIVE STAT CARDS
            val stats = listOf(
                Triple("Total Revenue", "$12,840", Icons.Default.AttachMoney),
                Triple("Total Users", "8,249", Icons.Default.People),
                Triple("Orders", "1,482", Icons.Default.ShoppingCart),
                Triple("Growth", "+24.8%", Icons.Default.TrendingUp)
            )

            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                for (rowIndex in 0 until (stats.size / cardColumns)) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        for (columnIndex in 0 until cardColumns) {

                            val index = rowIndex * cardColumns + columnIndex
                            val stat = stats[index]

                            Card(
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(20.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = Color.White
                                )
                            ) {
                                Column(
                                    modifier = Modifier.padding(
                                        if (isTablet) 20.dp else 16.dp
                                    )
                                ) {
                                    Icon(
                                        imageVector = stat.third,
                                        contentDescription = null,
                                        tint = teal,
                                        modifier = Modifier.size(28.dp)
                                    )

                                    Spacer(modifier = Modifier.height(14.dp))

                                    Text(
                                        text = stat.first,
                                        color = Color.Gray,
                                        fontSize = if (isTablet) 15.sp else 12.sp
                                    )

                                    Spacer(modifier = Modifier.height(6.dp))

                                    Text(
                                        text = stat.second,
                                        color = navy,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = if (isTablet) 24.sp else 20.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // LOWER CONTENT
            if (isTablet) {

                // TABLET: Side-by-side
                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {

                    Card(
                        modifier = Modifier.weight(1.5f),
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp)
                        ) {
                            Text(
                                text = "Performance",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = navy
                            )

                            Spacer(modifier = Modifier.height(20.dp))

                            Row(
                                horizontalArrangement = Arrangement.SpaceEvenly,
                                verticalAlignment = Alignment.Bottom,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(180.dp)
                            ) {
                                val heights = listOf(
                                    80.dp, 120.dp, 100.dp,
                                    150.dp, 130.dp, 175.dp
                                )

                                heights.forEachIndexed { index, height ->
                                    Box(
                                        modifier = Modifier
                                            .width(32.dp)
                                            .height(height)
                                            .clip(
                                                RoundedCornerShape(
                                                    topStart = 10.dp,
                                                    topEnd = 10.dp
                                                )
                                            )
                                            .background(
                                                if (index == 5) teal
                                                else teal.copy(alpha = 0.25f)
                                            )
                                    )
                                }
                            }
                        }
                    }

                    Card(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp)
                        ) {
                            Text(
                                text = "Recent Activity",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = navy
                            )

                            Spacer(modifier = Modifier.height(20.dp))

                            listOf(
                                "New Order Received",
                                "New User Registered",
                                "Payment Completed"
                            ).forEach { activity ->

                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.padding(bottom = 16.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(12.dp)
                                            .clip(CircleShape)
                                            .background(teal)
                                    )

                                    Spacer(modifier = Modifier.width(10.dp))

                                    Text(
                                        text = activity,
                                        fontSize = 14.sp,
                                        color = navy
                                    )
                                }
                            }
                        }
                    }
                }

            } else {

                // MOBILE: Vertical content
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {
                        Text(
                            text = "Performance",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = navy
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        Row(
                            horizontalArrangement = Arrangement.SpaceEvenly,
                            verticalAlignment = Alignment.Bottom,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(160.dp)
                        ) {
                            val heights = listOf(
                                70.dp, 110.dp, 90.dp,
                                140.dp, 120.dp, 160.dp
                            )

                            heights.forEachIndexed { index, height ->
                                Box(
                                    modifier = Modifier
                                        .width(30.dp)
                                        .height(height)
                                        .clip(
                                            RoundedCornerShape(
                                                topStart = 8.dp,
                                                topEnd = 8.dp
                                            )
                                        )
                                        .background(
                                            if (index == 5) teal
                                            else teal.copy(alpha = 0.25f)
                                        )
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {
                        Text(
                            text = "Recent Activity",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = navy
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        listOf(
                            "New Order Received",
                            "New User Registered",
                            "Payment Completed"
                        ).forEach { activity ->

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(bottom = 16.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(12.dp)
                                        .clip(CircleShape)
                                        .background(teal)
                                )

                                Spacer(modifier = Modifier.width(10.dp))

                                Text(
                                    text = activity,
                                   fontSize = 14.sp,
                                    color = navy
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
/*@Preview(showBackground = true, showSystemUi = true)
@Composable
fun AdaptiveDashboardPreview() {
    AdaptiveDashboardScreen()
}*/
@Preview(
    name = "Mobile",
    showSystemUi = true,
    device = "spec:width=393dp,height=873dp"
)
@Composable
fun MobilePreview() {
    AdaptiveDashboardScreen()
}

@Preview(
    name = "Tablet",
    showSystemUi = true,
    device = "spec:width=800dp,height=1280dp"
)
@Composable
fun TabletPreview() {
    AdaptiveDashboardScreen()
}
