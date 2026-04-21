implementation("io.coil-kt:coil-compose:2.6.0")
implementation("io.coil-kt:coil-svg:2.6.0")


// ═══════════════════════════════════════════════════════════════
//  DESIGN TOKENS
// ═══════════════════════════════════════════════════════════════

private val BgCard        = Color(0xFF13132E)
private val BgSurface     = Color(0xFF1A1A3A)
private val VioletCore    = Color(0xFF7B18E0)
private val GoldAccent    = Color(0xFFF0A500)
private val TextPrimary   = Color(0xFFF0F0FF)
private val TextSecondary = Color(0xFF9090B8)
private val TextMuted     = Color(0xFF5A5A80)
private val DividerColor  = Color(0xFF22224A)
private val CarouselFade  = Color(0xFF0C0C22)
private val BrandStripBg  = Color(0xFF090918)

// ═══════════════════════════════════════════════════════════════
//  DATA MODELS
// ═══════════════════════════════════════════════════════════════

data class SneakerItem(val name: String, val colorCount: String, val price: String, val imageUrl: String)
data class BrandItem(val name: String, val logoUrl: String, val isItalic: Boolean = false)
data class CategoryItem(val label: String, val emoji: String, val count: String)
data class TrendingItem(val name: String, val price: String, val tag: String, val imageUrl: String, val tagColor: Color)

val sneakerItems = listOf(
    SneakerItem("Air Jordan 1 Retro High OG", "2 Colour", "$180",
        "https://cdn.flightclub.com/TEMPLATE/802799/1.jpg"),
    SneakerItem("Air Jordan 3 Retro", "1 Colour", "$210",
        "https://cms-cdn.thesolesupplier.co.uk/2023/07/air-jordan-3-green-glow-ct8532-031.jpeg"),
    SneakerItem("Air Jordan 6 Retro", "1 Colour", "$195",
        "https://cdn.flightclub.com/TEMPLATE/012073/1.jpg"),
    SneakerItem("Air Jordan 9 G", "1 Colour", "$165",
        "https://s3.amazonaws.com/images.kicksfinder.com/products/thumbs/c74e6369d333f348344fc9cb3128c946_1740844300.jpg"),
    SneakerItem("Air Jordan 1 Low SE", "2 Colour", "$130",
        "https://media.endclothing.com/media/f_auto,q_auto:eco,w_1600/prodmedia/media/catalog/product/2/0/20-03-2023-JB_DV1309-051_2_1.jpg"),
    SneakerItem("Air Jordan 3 Retro SE", "1 Colour", "$220",
        "https://www.sneakerstad.nl/wp-content/uploads/2024/02/nike-air-jordan-3-retro-se-fire-red-denim.webp"),
)

val brandItems = listOf(
    BrandItem("Google", "https://cdn.simpleicons.org/google", isItalic = true),
    BrandItem("BOSCH", "https://cdn.simpleicons.org/bosch"),
    BrandItem("Infosys", "https://cdn.simpleicons.org/infosys", isItalic = true),
    BrandItem("Samsung", "https://cdn.simpleicons.org/samsung"),
    BrandItem("TCS", "https://cdn.simpleicons.org/tcs", isItalic = true),
    BrandItem("Ford", "https://cdn.simpleicons.org/ford")
)

val categories = listOf(
    CategoryItem("Running", "🏃", "240+"),
    CategoryItem("Basketball", "🏀", "185+"),
    CategoryItem("Lifestyle", "✨", "320+"),
    CategoryItem("Training", "💪", "140+"),
)

val trendingItems = listOf(
    TrendingItem("Nike Air Max 97", "$185", "🔥 Hot", "https://static.nike.com/a/images/t_PDP_1280_v1/f_auto,q_auto:eco/e6da41fa-1be4-4ce5-b89c-22be4f1f02d4/air-max-97-shoes-9SV5JR.png", Color(0xFFFF4E4E)),
    TrendingItem("Yeezy Boost 350", "$320", "🆕 New", "https://cdn.flightclub.com/TEMPLATE/802799/1.jpg", Color(0xFF5B8CFF)),
    TrendingItem(
        "New Balance 550",
        "$110",
        "⚡ Sale",
        "https://nb.scene7.com/is/image/NB/bb550wt1_nb_02_i?\$pdpflexf2\$&qlt=80&fmt=webp&wid=440&hei=440",
        Color(0xFF00C896)
    )
)

// ═══════════════════════════════════════════════════════════════
//  BACKGROUND  (8-layer rich navy-violet canvas)
// ═══════════════════════════════════════════════════════════════

private fun DrawScope.drawRichBackground() {
    val w = size.width; val h = size.height

    drawRect(brush = Brush.linearGradient(
        colors = listOf(Color(0xFF070718), Color(0xFF0D0D26), Color(0xFF090920)),
        start = Offset(0f, 0f), end = Offset(w, h)
    ))

    // Violet bloom — top-right
    drawCircle(brush = Brush.radialGradient(
        colors = listOf(Color(0xDD7B18E0), Color(0x884B0FAA), Color(0x332A0880), Color.Transparent),
        center = Offset(w * 0.92f, h * 0.02f), radius = w * 0.80f
    ))

    // Crimson accent — mid-left (Jordan red echo)
    drawCircle(brush = Brush.radialGradient(
        colors = listOf(Color(0x44C0143C), Color(0x228A0A28), Color.Transparent),
        center = Offset(w * 0.05f, h * 0.38f), radius = w * 0.62f
    ))

    // Blue accent — bottom-right
    drawCircle(brush = Brush.radialGradient(
        colors = listOf(Color(0x331A5FD4), Color(0x180A3AAA), Color.Transparent),
        center = Offset(w * 0.90f, h * 0.85f), radius = w * 0.50f
    ))

    // Gold warmth — bottom-left
    drawCircle(brush = Brush.radialGradient(
        colors = listOf(Color(0x18F0A500), Color.Transparent),
        center = Offset(0f, h), radius = w * 0.45f
    ))

    // Dot grid texture
    val sp = 32f
    var dx = sp * 0.5f
    while (dx < w) {
        var dy = sp * 0.5f
        while (dy < h) {
            drawCircle(color = Color(0x10FFFFFF), radius = 1.1f, center = Offset(dx, dy))
            dy += sp
        }
        dx += sp
    }

    // Halo rings around violet bloom
    listOf(0.44f, 0.60f, 0.76f).forEach { r ->
        drawCircle(color = Color(0x08FFFFFF), radius = w * r,
            center = Offset(w * 0.90f, h * 0.04f), style = Stroke(0.7f))
    }

    // Diagonal accent lines — bottom-left
    repeat(6) { i ->
        val off = i * 26f
        drawLine(Color(0x08FFFFFF), Offset(0f, h * 0.74f + off), Offset(w * 0.20f, h + off), 0.5f)
    }

    // Top shimmer band
    drawRect(brush = Brush.verticalGradient(
        colors = listOf(Color(0x0CFFFFFF), Color.Transparent), startY = 0f, endY = h * 0.16f
    ))
}

// ═══════════════════════════════════════════════════════════════
//  ROOT SCREEN — full dashboard
// ═══════════════════════════════════════════════════════════════

@Composable
fun ShoesAppDashboard() {
    val screenWidth = LocalConfiguration.current.screenWidthDp.dp
    val cardWidth   = screenWidth / 3.45f
    val cardHeight  = cardWidth * 1.24f

    Box(modifier = Modifier.fillMaxSize().drawBehind { drawRichBackground() }) {

        // Glass card frame
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(10.dp)
                .clip(RoundedCornerShape(26.dp))
                .border(
                    width = 1.dp,
                    brush = Brush.linearGradient(
                        colors = listOf(Color(0x55A060FF), Color(0x18FFFFFF), Color(0x44C020FF))
                    ),
                    shape = RoundedCornerShape(26.dp)
                )
                .background(Color(0x18000010))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
            ) {
                // ── TOP SECTION ─────────────────────────────
                TopHeaderSection()
                HeroBannerSection()

                SectionDivider()

                // ── MID CAROUSELS ────────────────────────────
                SectionLabel(title = "New Arrivals", subtitle = "Fresh drops this week")
                Spacer(modifier = Modifier.height(12.dp))

                CarouselWithFade(fadeColor = CarouselFade, fadeWidthDp = 15) {
                    SneakerCarousel(
                        items = sneakerItems, cardWidth = cardWidth,
                        cardHeight = cardHeight, gap = 12.dp, durationMs = 9_000
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                SectionLabel(title = "Partner Brands", subtitle = "Trusted worldwide")
                Spacer(modifier = Modifier.height(10.dp))

                CarouselWithFade(fadeColor = BrandStripBg, fadeWidthDp = 15) {
                    BrandCarousel(items = brandItems, itemWidth = 118.dp, gap = 20.dp, durationMs = 9_000)
                }

                SectionDivider()

                // ── BOTTOM SECTION ───────────────────────────
                CategorySection()
                SectionDivider()
                TrendingSection()
                BottomPromoCard()
                Spacer(modifier = Modifier.height(28.dp))
            }
        }
    }
}

// ═══════════════════════════════════════════════════════════════
//  TOP — Header bar
// ═══════════════════════════════════════════════════════════════

@Composable
fun TopHeaderSection() {
    Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 18.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text("Good Morning 👋", fontSize = 12.sp, color = TextSecondary,
                fontWeight = FontWeight.Normal)
            Spacer(modifier = Modifier.height(2.dp))
            Text("Find Your Pair", fontSize = 22.sp, color = TextPrimary,
                fontWeight = FontWeight.Bold, letterSpacing = (-0.3).sp)
        }

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
            // Search icon pill
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(BgSurface)
                    .border(1.dp, DividerColor, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Rounded.Search, contentDescription = "Search",
                    tint = TextSecondary, modifier = Modifier.size(20.dp))
            }
            // Avatar
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(
                        Brush.linearGradient(
                            colors = listOf(VioletCore, Color(0xFFC020FF))
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text("AJ", fontSize = 13.sp, color = Color.White, fontWeight = FontWeight.Bold)
            }
        }
    }
}

// ═══════════════════════════════════════════════════════════════
//  TOP — Hero Banner
// ═══════════════════════════════════════════════════════════════

@Composable
fun HeroBannerSection() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .height(170.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(
                Brush.linearGradient(
                    colors = listOf(Color(0xFF1C0A40), Color(0xFF2A0E5A), Color(0xFF1A0A50))
                )
            )
            .border(1.dp, Color(0xFF3A1A6A), RoundedCornerShape(20.dp))
    ) {
        // Background glow inside banner
        Box(modifier = Modifier.fillMaxSize().drawBehind {
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(Color(0x447B18E0), Color.Transparent),
                    center = Offset(size.width * 0.8f, 0f),
                    radius = size.width * 0.7f
                )
            )
        })

        Row(modifier = Modifier.fillMaxSize().padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                // Badge
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(Color(0xFF3A1060))
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Text("🔥 Limited Drop", fontSize = 10.sp, color = Color(0xFFD090FF),
                        fontWeight = FontWeight.Medium)
                }
                Spacer(modifier = Modifier.height(10.dp))
                Text("Nike Air Jordan\nRetro OG", fontSize = 20.sp, color = TextPrimary,
                    fontWeight = FontWeight.ExtraBold, lineHeight = 24.sp, letterSpacing = (-0.5).sp)
                Spacer(modifier = Modifier.height(8.dp))
                Text("From $180", fontSize = 13.sp, color = GoldAccent, fontWeight = FontWeight.SemiBold)
                Spacer(modifier = Modifier.height(14.dp))
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(Brush.horizontalGradient(listOf(VioletCore, Color(0xFFC020FF))))
                        .padding(horizontal = 18.dp, vertical = 8.dp)
                ) {
                    Text("Shop Now", fontSize = 12.sp, color = Color.White, fontWeight = FontWeight.SemiBold)
                }
            }

            // Hero shoe image
            Box(
                modifier = Modifier
                    .size(130.dp)
                    .clip(RoundedCornerShape(16.dp)),
                contentAlignment = Alignment.Center
            ) {
                AsyncImage(
                    model = "https://cdn.flightclub.com/TEMPLATE/802799/1.jpg",
                    contentDescription = "Hero shoe",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.fillMaxSize().padding(4.dp)
                )
            }
        }
    }
    Spacer(modifier = Modifier.height(20.dp))
}

// ═══════════════════════════════════════════════════════════════
//  HELPERS — Labels & Dividers
// ═══════════════════════════════════════════════════════════════

@Composable
fun SectionLabel(title: String, subtitle: String) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Bottom
    ) {
        Column {
            Text(title, fontSize = 18.sp, color = TextPrimary, fontWeight = FontWeight.Bold,
                letterSpacing = (-0.2).sp)
            Text(subtitle, fontSize = 11.sp, color = TextMuted, fontWeight = FontWeight.Normal)
        }
        Text("See all", fontSize = 11.sp, color = Color(0xFFA060FF), fontWeight = FontWeight.Medium)
    }
}

@Composable
fun SectionDivider() {
    Spacer(modifier = Modifier.height(20.dp))
    Box(
        modifier = Modifier.fillMaxWidth().height(0.5.dp)
            .background(
                Brush.horizontalGradient(
                    colors = listOf(Color.Transparent, DividerColor, DividerColor, Color.Transparent)
                )
            )
    )
    Spacer(modifier = Modifier.height(20.dp))
}

// ═══════════════════════════════════════════════════════════════
//  BOTTOM — Categories
// ═══════════════════════════════════════════════════════════════

@Composable
fun CategorySection() {
    SectionLabel(title = "Categories", subtitle = "Browse by style")
    Spacer(modifier = Modifier.height(14.dp))

    Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        categories.forEach { cat ->
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(80.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(BgCard)
                    .border(1.dp, DividerColor, RoundedCornerShape(14.dp)),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(cat.emoji, fontSize = 20.sp)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(cat.label, fontSize = 10.sp, color = TextPrimary, fontWeight = FontWeight.SemiBold,
                        maxLines = 1)
                    Text(cat.count, fontSize = 9.sp, color = TextMuted)
                }
            }
        }
    }
}

// ═══════════════════════════════════════════════════════════════
//  BOTTOM — Trending
// ═══════════════════════════════════════════════════════════════

@Composable
fun TrendingSection() {
    SectionLabel(title = "Trending Now", subtitle = "What everyone's wearing")
    Spacer(modifier = Modifier.height(14.dp))

    Column(
        modifier = Modifier.padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        trendingItems.forEach { item ->
            TrendingCard(item = item)
        }
    }
}

@Composable
fun TrendingCard(item: TrendingItem) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(76.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(BgCard)
            .border(1.dp, DividerColor, RoundedCornerShape(16.dp))
            .padding(10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Shoe thumbnail
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(Color.White),
            contentAlignment = Alignment.Center
        ) {
            AsyncImage(
                model = item.imageUrl, contentDescription = item.name,
                contentScale = ContentScale.Fit,
                modifier = Modifier.fillMaxSize().padding(4.dp)
            )
        }

        Column(modifier = Modifier.weight(1f)) {
            Text(item.name, fontSize = 13.sp, color = TextPrimary, fontWeight = FontWeight.SemiBold,
                maxLines = 1, overflow = TextOverflow.Ellipsis)
            Spacer(modifier = Modifier.height(3.dp))
            // Tag badge
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(20.dp))
                    .background(item.tagColor.copy(alpha = 0.15f))
                    .padding(horizontal = 8.dp, vertical = 2.dp)
            ) {
                Text(item.tag, fontSize = 9.sp, color = item.tagColor, fontWeight = FontWeight.Medium)
            }
        }

        Column(horizontalAlignment = Alignment.End) {
            Text(item.price, fontSize = 16.sp, color = GoldAccent, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(4.dp))
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .clip(CircleShape)
                    .background(BgSurface)
                    .border(1.dp, DividerColor, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Rounded.FavoriteBorder, contentDescription = null,
                    tint = TextMuted, modifier = Modifier.size(14.dp))
            }
        }
    }
}

// ═══════════════════════════════════════════════════════════════
//  BOTTOM — Promo CTA Card
// ═══════════════════════════════════════════════════════════════

@Composable
fun BottomPromoCard() {
    Spacer(modifier = Modifier.height(20.dp))

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .height(100.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(
                Brush.linearGradient(
                    colors = listOf(Color(0xFF1A0640), Color(0xFF0E1260), Color(0xFF0A1A50))
                )
            )
            .border(1.dp, Color(0xFF2A2060), RoundedCornerShape(20.dp))
    ) {
        // Inner accent glow
        Box(modifier = Modifier.fillMaxSize().drawBehind {
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(Color(0x33F0A500), Color.Transparent),
                    center = Offset(size.width * 0.85f, size.height * 0.5f),
                    radius = size.width * 0.4f
                )
            )
        })

        Row(
            modifier = Modifier.fillMaxSize().padding(horizontal = 22.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text("Members Get 20% Off", fontSize = 15.sp, color = TextPrimary,
                    fontWeight = FontWeight.Bold)
                Text("Join Sole Club today", fontSize = 11.sp, color = TextSecondary)
                Spacer(modifier = Modifier.height(8.dp))
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(GoldAccent)
                        .padding(horizontal = 16.dp, vertical = 6.dp)
                ) {
                    Text("Join Free", fontSize = 11.sp, color = Color(0xFF1A0A00),
                        fontWeight = FontWeight.Bold)
                }
            }
            Text("👟", fontSize = 48.sp)
        }
    }
}

// ═══════════════════════════════════════════════════════════════
//  CAROUSEL FADE WRAPPER
// ═══════════════════════════════════════════════════════════════

@Composable
fun CarouselWithFade(
    fadeColor: Color,
    fadeWidthDp: Int = 15,
    content: @Composable BoxScope.() -> Unit
) {
    Box(modifier = Modifier.fillMaxWidth()) {
        content()
        Box(
            modifier = Modifier.matchParentSize().align(Alignment.CenterStart)
                .wrapContentWidth(Alignment.Start, unbounded = false).width(fadeWidthDp.dp)
                .background(Brush.horizontalGradient(
                    colorStops = arrayOf(0f to fadeColor, 0.6f to fadeColor.copy(alpha = 0.7f), 1f to Color.Transparent)
                ))
        )
        Box(
            modifier = Modifier.matchParentSize().align(Alignment.CenterEnd)
                .wrapContentWidth(Alignment.End, unbounded = false).width(fadeWidthDp.dp)
                .background(Brush.horizontalGradient(
                    colorStops = arrayOf(0f to Color.Transparent, 0.4f to fadeColor.copy(alpha = 0.7f), 1f to fadeColor)
                ))
        )
    }
}

// ═══════════════════════════════════════════════════════════════
//  SNEAKER CAROUSEL  (right → left)
// ═══════════════════════════════════════════════════════════════

@Composable
fun SneakerCarousel(
    items: List<SneakerItem>, cardWidth: Dp, cardHeight: Dp, gap: Dp, durationMs: Int
) {
    val density     = LocalDensity.current
    val cardWidthPx = with(density) { cardWidth.toPx() }
    val gapPx       = with(density) { gap.toPx() }
    val totalPx     = (cardWidthPx + gapPx) * items.size
    val loopList    = items + items + items

    val transition = rememberInfiniteTransition(label = "sneaker")
    val offsetX by transition.animateFloat(
        initialValue = 0f, targetValue = -totalPx,
        animationSpec = infiniteRepeatable(tween(durationMs, easing = LinearEasing), RepeatMode.Restart),
        label = "sneaker_x"
    )

    Box(modifier = Modifier.fillMaxWidth().height(cardHeight).clipToBounds()) {
        Row(
            modifier = Modifier.wrapContentWidth(unbounded = true)
                .offset { IntOffset(offsetX.toInt(), 0) },
            horizontalArrangement = Arrangement.spacedBy(gap)
        ) {
            loopList.forEach { SneakerCard(it, cardWidth, cardHeight) }
        }
    }
}

@Composable
fun SneakerCard(item: SneakerItem, width: Dp, height: Dp) {
    Column(
        modifier = Modifier.width(width).height(height)
            .clip(RoundedCornerShape(16.dp))
            .border(1.5.dp, Color(0xFFCECECE), RoundedCornerShape(16.dp))
    ) {
        Box(
            modifier = Modifier.fillMaxWidth().weight(1f).background(Color.White),
            contentAlignment = Alignment.Center
        ) {
            AsyncImage(
                model = item.imageUrl, contentDescription = item.name,
                contentScale = ContentScale.Fit,
                modifier = Modifier.fillMaxSize().padding(8.dp)
            )
        }
        Column(
            modifier = Modifier.fillMaxWidth().background(Color(0xFFF6F6F6))
                .padding(horizontal = 10.dp, vertical = 8.dp)
        ) {
            Text(item.name, fontSize = 12.sp, fontWeight = FontWeight.SemiBold,
                color = Color(0xFF141414), maxLines = 1, overflow = TextOverflow.Ellipsis)
            Spacer(modifier = Modifier.height(2.dp))
            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Text(item.colorCount, fontSize = 10.sp, color = Color(0xFF999999))
                Text(item.price, fontSize = 11.sp, color = Color(0xFF5533AA), fontWeight = FontWeight.Bold)
            }
        }
    }
}

// ═══════════════════════════════════════════════════════════════
//  BRAND CAROUSEL  (left → right)
// ═══════════════════════════════════════════════════════════════

@Composable
fun BrandCarousel(items: List<BrandItem>, itemWidth: Dp, gap: Dp, durationMs: Int) {
    val density     = LocalDensity.current
    val itemWidthPx = with(density) { itemWidth.toPx() }
    val gapPx       = with(density) { gap.toPx() }
    val totalPx     = (itemWidthPx + gapPx) * items.size
    val loopList    = items + items + items

    val transition = rememberInfiniteTransition(label = "brand")
    val offsetX by transition.animateFloat(
        initialValue = -totalPx, targetValue = 0f,
        animationSpec = infiniteRepeatable(tween(durationMs, easing = LinearEasing), RepeatMode.Restart),
        label = "brand_x"
    )

    Box(
        modifier = Modifier.fillMaxWidth().height(52.dp)
            .background(BrandStripBg).clipToBounds()
    ) {
        Row(
            modifier = Modifier.wrapContentWidth(unbounded = true)
                .offset { IntOffset(offsetX.toInt(), 0) }.align(Alignment.CenterStart),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(gap)
        ) {
            loopList.forEach { brand ->
                Row(
                    modifier = Modifier.width(itemWidth),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    AsyncImage(
                        model = brand.logoUrl,
                        contentDescription = brand.name,
                        modifier = Modifier.size(20.dp),
                        imageLoader = ImageLoader.Builder(LocalContext.current)
                            .components { add(SvgDecoder.Factory()) }
                            .build()
                    )

                    Spacer(modifier = Modifier.width(6.dp))

                    Text(
                        text = brand.name,
                        color = Color(0xCCFFFFFF),
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        fontStyle = if (brand.isItalic) FontStyle.Italic else FontStyle.Normal,
                        maxLines = 1
                    )
                }
            }
        }
    }
}



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color    = Color(0xFF050507)
                ) {
                    ShoesAppDashboard()
                }
            }
        }
    }
}
