@OptIn(ExperimentalFoundationApi::class)
@Composable
fun StickyContactsScreen() {

    val background = Color(0xFF0B1220)
    val surface = Color(0xFF172337)
    val accent = Color(0xFF14B8A6)
    val white = Color(0xFFF8FAFC)
    val muted = Color(0xFF94A3B8)

    val contacts = remember {
        listOf(
            Contact("Alex Morgan", "+1 234 567 8901", "AM"),
            Contact("Andrew Smith", "+1 234 567 8902", "AS"),
            Contact("Ava Johnson", "+1 234 567 8903", "AJ"),
            Contact("Benjamin Clark", "+1 234 567 8904", "BC"),
            Contact("Bella Wilson", "+1 234 567 8905", "BW"),
            Contact("Charlie Brown", "+1 234 567 8906", "CB"),
            Contact("Chris Evans", "+1 234 567 8907", "CE"),
            Contact("Daniel James", "+1 234 567 8908", "DJ"),
            Contact("David Miller", "+1 234 567 8909", "DM"),
            Contact("Emily Rose", "+1 234 567 8910", "ER"),
            Contact("Emma Watson", "+1 234 567 8911", "EW"),
            Contact("Frank Martin", "+1 234 567 8912", "FM"),
            Contact("Grace Kelly", "+1 234 567 8913", "GK"),
            Contact("Henry Wilson", "+1 234 567 8914", "HW"),
            Contact("Isabella Moore", "+1 234 567 8915", "IM"),
            Contact("Jack Ryan", "+1 234 567 8916", "JR"),
            Contact("James Anderson", "+1 234 567 8917", "JA"),
            Contact("Kevin Hart", "+1 234 567 8918", "KH"),
            Contact("Liam Scott", "+1 234 567 8919", "LS"),
            Contact("Mia Carter", "+1 234 567 8920", "MC"),
            Contact("Noah Davis", "+1 234 567 8921", "ND"),
            Contact("Olivia Martin", "+1 234 567 8922", "OM"),
            Contact("Ryan Cooper", "+1 234 567 8923", "RC"),
            Contact("Sophia Taylor", "+1 234 567 8924", "ST"),
            Contact("William James", "+1 234 567 8925", "WJ")
        )
    }

    var searchText by remember { mutableStateOf("") }

    val filteredContacts = remember(searchText, contacts) {
        contacts.filter {
            it.name.contains(searchText, ignoreCase = true) ||
                    it.phone.contains(searchText, ignoreCase = true)
        }.sortedBy { it.name }
    }

    val groupedContacts = remember(filteredContacts) {
        filteredContacts.groupBy {
            it.name.first().uppercaseChar()
        }.toSortedMap()
    }

    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()

    // Calculate LazyColumn position of each alphabet section
    val sectionPositions = remember(groupedContacts) {
        var position = 1
        buildMap {
            groupedContacts.forEach { (letter, items) ->
                put(letter, position)
                position += items.size + 1
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(background)
    ) {

        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top=10.dp)
                .padding(horizontal = 22.dp, vertical = 22.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Column {
                Text(
                    "YOUR CONNECTIONS",
                    color = accent,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp
                )

                Spacer(Modifier.height(5.dp))

                Text(
                    "Contacts",
                    color = white,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Box(
                modifier = Modifier
                    .size(46.dp)
                    .clip(CircleShape)
                    .background(surface),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Default.PersonAdd,
                    contentDescription = "Add contact",
                    tint = accent
                )
            }
        }

        // Search Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(surface)
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(
                Icons.Default.Search,
                contentDescription = "Search",
                tint = muted
            )

            Spacer(Modifier.width(12.dp))

            BasicTextField(
                value = searchText,
                onValueChange = { searchText = it },
                singleLine = true,
                textStyle = TextStyle(
                    color = white,
                    fontSize = 14.sp
                ),
                cursorBrush = SolidColor(accent),
                modifier = Modifier
                    .weight(1f)
                    .padding(vertical = 17.dp),
                decorationBox = { innerTextField ->
                    Box {
                        if (searchText.isEmpty()) {
                            Text(
                                "Search contacts...",
                                color = muted,
                                fontSize = 14.sp
                            )
                        }
                        innerTextField()
                    }
                }
            )

            if (searchText.isNotEmpty()) {
                IconButton(
                    onClick = { searchText = "" }
                ) {
                    Icon(
                        Icons.Default.Close,
                        contentDescription = "Clear search",
                        tint = muted
                    )
                }
            }
        }

        Spacer(Modifier.height(18.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {

            // Contact List
            LazyColumn(
                state = listState,
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(bottom = 25.dp)
            ) {

                item {
                    Text(
                        "${filteredContacts.size} CONTACTS",
                        color = muted,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.5.sp,
                        modifier = Modifier.padding(
                            start = 22.dp,
                            top = 8.dp,
                            bottom = 12.dp
                        )
                    )
                }

                groupedContacts.forEach { (letter, people) ->

                    // Sticky Alphabet Header
                    stickyHeader(key = "header_$letter") {

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(background)
                                .padding(
                                    horizontal = 20.dp,
                                    vertical = 9.dp
                                ),
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Box(
                                modifier = Modifier
                                    .size(34.dp)
                                    .clip(RoundedCornerShape(11.dp))
                                    .background(
                                        accent.copy(alpha = 0.15f)
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    letter.toString(),
                                    color = accent,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Spacer(Modifier.width(12.dp))

                            Text(
                                "$letter",
                                color = white,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(Modifier.weight(1f))

                            Text(
                                "${people.size} contacts",
                                color = muted,
                                fontSize = 11.sp
                            )
                        }
                    }

                    items(
                        items = people,
                        key = { it.phone }
                    ) { contact ->

                        ContactRow(
                            contact = contact,
                            accent = accent,
                            surface = surface,
                            white = white,
                            muted = muted
                        )
                    }
                }

                if (filteredContacts.isEmpty()) {
                    item {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(35.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                Icons.Default.PersonSearch,
                                contentDescription = null,
                                tint = muted,
                                modifier = Modifier.size(48.dp)
                            )

                            Spacer(Modifier.height(12.dp))

                            Text(
                                "No contacts found",
                                color = white,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Text(
                                "Try another name or number",
                                color = muted,
                                fontSize = 13.sp
                            )
                        }
                    }
                }
            }

            // Alphabet Fast Navigation
            Column(
                modifier = Modifier
                    .width(30.dp)
                    .fillMaxHeight()
                    .padding(vertical = 8.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceEvenly
            ) {

                ('A'..'Z').forEach { letter ->

                    val available =
                        groupedContacts.containsKey(letter)

                    Text(
                        text = letter.toString(),
                        color = if (available) accent
                        else muted.copy(alpha = 0.3f),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.clickable(
                            enabled = available
                        ) {
                            sectionPositions[letter]?.let { index ->
                                scope.launch {
                                    listState.animateScrollToItem(index)
                                }
                            }
                        }
                    )
                }
            }
        }
    }
}



@Composable
fun ContactRow(
    contact: Contact,
    accent: Color,
    surface: Color,
    white: Color,
    muted: Color
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { }
            .padding(horizontal = 20.dp, vertical = 9.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            accent.copy(alpha = 0.8f),
                            Color(0xFF6366F1)
                        )
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                contact.initials,
                color = Color.White,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(Modifier.width(14.dp))

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                contact.name,
                color = white,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(Modifier.height(4.dp))

            Text(
                contact.phone,
                color = muted,
                fontSize = 12.sp
            )
        }

        IconButton(onClick = {}) {
            Icon(
                Icons.Default.Call,
                contentDescription = "Call",
                tint = accent,
                modifier = Modifier.size(20.dp)
            )
        }

        Icon(
            Icons.Default.ChevronRight,
            contentDescription = null,
            tint = muted
        )
    }
}
data class Contact(
    val name: String,
    val phone: String,
    val initials: String
)
