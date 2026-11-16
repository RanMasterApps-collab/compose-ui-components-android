

// Product Data Model
data class ShopProduct(
    val id: Int,
    val name: String,
    val category: String,
    val price: String,
    val oldPrice: String,
    val discount: String,
    val rating: String,
    val imageRes: Int,
    val imageBackground: Color
)

private val sampleProducts = listOf(

    ShopProduct(
        1, "Premium Sneakers", "Footwear",
        "$49.99", "$79.99", "38% OFF", "4.8",
        R.drawable.running_shoe,
        Color(0xFFE9E4FF)
    ),

    ShopProduct(
        2, "Wireless Headphones", "Electronics",
        "$59.99", "$89.99", "33% OFF", "4.9",
        R.drawable.headphone,
        Color(0xFFE0F2F1)
    ),

    ShopProduct(
        3, "Classic Watch", "Accessories",
        "$39.99", "$59.99", "34% OFF", "4.7",
        R.drawable.watch,
        //R.drawable.product_watch,
        Color(0xFFFFE9D8)
    ),

    ShopProduct(
        4, "Travel Backpack", "Bags",
        "$34.99", "$49.99", "30% OFF", "4.6",
        R.drawable.bagx,
        Color(0xFFE3EEFF)
    ),

    ShopProduct(
        5, "Smart Camera", "Electronics",
        "$89.99", "$119.99", "25% OFF", "4.8",
        R.drawable.camera,
       // R.drawable.product_camera,
        Color(0xFFFFE5EB)
    ),

    ShopProduct(
        6, "Classic Sunglasses", "Accessories",
        "$24.99", "$39.99", "37% OFF", "4.5",
        R.drawable.glass,
        //R.drawable.product_sunglasses,
        Color(0xFFE4F5E7)
    )
)

private val ShopPurple = Color(0xFF6C5CE7)
private val ShopBackground = Color(0xFFF7F7FC)

@Composable
fun PremiumShoppingGridScreen() {

    var favorites by remember {
        mutableStateOf(setOf<Int>())
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(vertical = 20.dp)
            .background(ShopBackground)
    ) {

        // HEADER
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = 20.dp,
                    vertical = 18.dp
                )
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Column {
                    Text(
                        text = "Discover",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF20243A)
                    )

                    Text(
                        text = "Find your perfect style",
                        fontSize = 13.sp,
                        color = Color.Gray
                    )
                }

                Surface(
                    shape = CircleShape,
                    color = Color(0xFFE9E5FF),
                    modifier = Modifier.size(48.dp)
                ) {
                    Box(
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.ShoppingBag,
                            contentDescription = "Shopping Bag",
                            tint = ShopPurple
                        )
                    }
                }
            }

            Spacer(Modifier.height(22.dp))

            Text(
                text = "Popular Products",
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF20243A)
            )

            Spacer(Modifier.height(4.dp))

            Text(
                text = "Explore our handpicked collection",
                fontSize = 12.sp,
                color = Color.Gray
            )

            Spacer(Modifier.height(18.dp))

            // CATEGORY CHIPS
            Row(
                horizontalArrangement = Arrangement.spacedBy(9.dp)
            ) {
                listOf(
                    "All",
                    "Electronics",
                    "Fashion",
                    "Accessories"
                ).forEachIndexed { index, category ->

                    Surface(
                        shape = RoundedCornerShape(50.dp),
                        color = if (index == 0) {
                            ShopPurple
                        } else {
                            Color.White
                        }
                    ) {
                        Text(
                            text = category,
                            modifier = Modifier.padding(
                                horizontal = 14.dp,
                                vertical = 9.dp
                            ),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = if (index == 0) {
                                Color.White
                            } else {
                                Color(0xFF55556A)
                            }
                        )
                    }
                }
            }

            Spacer(Modifier.height(20.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Featured Collection",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF20243A)
                )

                Text(
                    text = "${sampleProducts.size} Products",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }
        }

        // LAZY VERTICAL GRID
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = 4.dp,
                bottom = 24.dp
            ),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            items(
                items = sampleProducts,
                key = { product -> product.id }
            ) { product ->

                // PRODUCT CARD
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    ),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 3.dp
                    )
                ) {

                    Column(
                        modifier = Modifier.padding(10.dp)
                    ) {

                        // PRODUCT IMAGE
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(145.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(
                                    Brush.verticalGradient(
                                        colors = listOf(
                                            product.imageBackground,
                                            Color.White
                                        )
                                    )
                                ),
                            contentAlignment = Alignment.Center
                        ) {

                            Image(
                                painter = painterResource(
                                    id = product.imageRes
                                ),
                                contentDescription = product.name,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(12.dp),
                                contentScale = ContentScale.Fit
                            )

                            // DISCOUNT BADGE
                            Surface(
                                modifier = Modifier
                                    .align(Alignment.TopStart)
                                    .padding(8.dp),
                                shape = RoundedCornerShape(8.dp),
                                color = ShopPurple
                            ) {
                                Text(
                                    text = product.discount,
                                    modifier = Modifier.padding(
                                        horizontal = 8.dp,
                                        vertical = 5.dp
                                    ),
                                    color = Color.White,
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            // FAVOURITE BUTTON
                            Surface(
                                modifier = Modifier
                                    .align(Alignment.TopEnd)
                                    .padding(6.dp),
                                shape = CircleShape,
                                color = Color.White
                            ) {
                                IconButton(
                                    onClick = {
                                        favorites =
                                            if (product.id in favorites) {
                                                favorites - product.id
                                            } else {
                                                favorites + product.id
                                            }
                                    },
                                    modifier = Modifier.size(34.dp)
                                ) {
                                    Icon(
                                        imageVector =
                                            if (product.id in favorites) {
                                                Icons.Outlined.Favorite
                                            } else {
                                                Icons.Outlined.FavoriteBorder
                                            },
                                        contentDescription = "Favourite",
                                        tint = if (product.id in favorites) {
                                            Color(0xFFE85D75)
                                        } else {
                                            Color.DarkGray
                                        },
                                        modifier = Modifier.size(19.dp)
                                    )
                                }
                            }
                        }

                        Spacer(Modifier.height(12.dp))

                        // CATEGORY
                        Text(
                            text = product.category,
                            fontSize = 10.sp,
                            color = Color.Gray
                        )

                        Spacer(Modifier.height(4.dp))

                        // PRODUCT NAME
                        Text(
                            text = product.name,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFF20243A),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )

                        Spacer(Modifier.height(7.dp))

                        // RATING
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "★ ${product.rating}",
                                color = Color(0xFFFFA000),
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Spacer(Modifier.height(8.dp))

                        // PRICE
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = product.price,
                                color = ShopPurple,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(Modifier.width(6.dp))

                            Text(
                                text = product.oldPrice,
                                color = Color.Gray,
                                fontSize = 10.sp,
                                textDecoration = TextDecoration.LineThrough
                            )
                        }

                        Spacer(Modifier.height(10.dp))

                        // ADD TO CART BUTTON
                        Button(
                            onClick = { },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(40.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = ShopPurple
                            ),
                            contentPadding = PaddingValues(4.dp)
                        ) {
                            Text(
                                text = "Add to Cart",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
            }
        }
    }
}
