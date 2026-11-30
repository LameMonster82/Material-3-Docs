package samples.variants

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.*
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.material3.carousel.HorizontalCenteredHeroCarousel
import androidx.compose.material3.carousel.rememberCarouselState
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/* ---------------- Buttons ---------------- */

// example: button.tonal
// title: A tonal button
@Composable
fun ButtonTonal() {
    FilledTonalButton(onClick = {}) { Text("Add to cart") }
}

// example: button.elevated
// title: An elevated button
@Composable
fun ButtonElevated() {
    ElevatedButton(onClick = {}) { Text("Reply") }
}

// example: button.outlined
// title: An outlined button
@Composable
fun ButtonOutlined() {
    OutlinedButton(onClick = {}) { Text("Cancel") }
}

// example: button.text
// title: A text button
@Composable
fun ButtonText() {
    TextButton(onClick = {}) { Text("Learn more") }
}

/* ---------------- Cards ---------------- */

// example: card.elevated
// title: An elevated card
@Composable
fun CardElevated() {
    ElevatedCard(Modifier.size(240.dp, 100.dp)) {
        Text("Elevated card", Modifier.padding(16.dp))
    }
}

// example: card.outlined
// title: An outlined card
@Composable
fun CardOutlined() {
    OutlinedCard(Modifier.size(240.dp, 100.dp)) {
        Text("Outlined card", Modifier.padding(16.dp))
    }
}

/* ---------------- Chips ---------------- */

// example: chip.suggestion
// title: Suggestion chips
@Composable
fun ChipSuggestion() {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        SuggestionChip(onClick = {}, label = { Text("Sounds good") })
        SuggestionChip(onClick = {}, label = { Text("See you then") })
    }
}

// example: chip.elevated.assist
// title: An elevated assist chip
@Composable
fun ChipElevatedAssist() {
    ElevatedAssistChip(
        onClick = {},
        label = { Text("Add to calendar") },
        leadingIcon = { Icon(Icons.Filled.DateRange, null, Modifier.size(AssistChipDefaults.IconSize)) },
    )
}

// example: chip.elevated.filter
// title: Elevated filter chips, one selected
@Composable
fun ChipElevatedFilter() {
    var selected by remember { mutableStateOf(true) }
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        ElevatedFilterChip(
            selected = selected,
            onClick = { selected = !selected },
            label = { Text("Open now") },
            leadingIcon = if (selected) {
                { Icon(Icons.Filled.Done, null, Modifier.size(FilterChipDefaults.IconSize)) }
            } else null,
        )
        ElevatedFilterChip(selected = false, onClick = {}, label = { Text("Top rated") })
    }
}

// example: chip.elevated.suggestion
// title: An elevated suggestion chip
@Composable
fun ChipElevatedSuggestion() {
    ElevatedSuggestionChip(onClick = {}, label = { Text("Sounds good") })
}

/* ---------------- Icon buttons ---------------- */

// example: iconbutton.filled
// title: A filled icon button
@Composable
fun IconButtonFilled() {
    FilledIconButton(onClick = {}) { Icon(Icons.Filled.Add, contentDescription = "Add") }
}

// example: iconbutton.tonal
// title: A tonal icon button
@Composable
fun IconButtonTonal() {
    FilledTonalIconButton(onClick = {}) { Icon(Icons.Filled.Edit, contentDescription = "Edit") }
}

// example: iconbutton.outlined
// title: An outlined icon button
@Composable
fun IconButtonOutlined() {
    OutlinedIconButton(onClick = {}) { Icon(Icons.Filled.Share, contentDescription = "Share") }
}

/* ---------------- Icon toggle buttons ---------------- */

// example: icontogglebutton.filled
// title: Filled, off and on
@Composable
fun IconToggleFilled() {
    val checked = remember { mutableStateListOf(false, true) }
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        checked.forEachIndexed { i, isChecked ->
            FilledIconToggleButton(checked = isChecked, onCheckedChange = { checked[i] = it }) {
                Icon(Icons.Filled.Favorite, contentDescription = "Favorite")
            }
        }
    }
}

// example: icontogglebutton.tonal
// title: Tonal, off and on
@Composable
fun IconToggleTonal() {
    val checked = remember { mutableStateListOf(false, true) }
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        checked.forEachIndexed { i, isChecked ->
            FilledTonalIconToggleButton(checked = isChecked, onCheckedChange = { checked[i] = it }) {
                Icon(Icons.Filled.Star, contentDescription = "Star")
            }
        }
    }
}

// example: icontogglebutton.outlined
// title: Outlined, off and on
@Composable
fun IconToggleOutlined() {
    val checked = remember { mutableStateListOf(false, true) }
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        checked.forEachIndexed { i, isChecked ->
            OutlinedIconToggleButton(checked = isChecked, onCheckedChange = { checked[i] = it }) {
                Icon(Icons.Filled.Notifications, contentDescription = "Notifications")
            }
        }
    }
}

/* ---------------- Toggle buttons ---------------- */

// example: togglebutton.elevated
// title: Elevated, off and on
// theme: expressive
@Composable
fun ToggleElevated() {
    val checked = remember { mutableStateListOf(false, true) }
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        checked.forEachIndexed { i, isChecked ->
            ElevatedToggleButton(checked = isChecked, onCheckedChange = { checked[i] = it }) { Text("Bold") }
        }
    }
}

// example: togglebutton.tonal
// title: Tonal, off and on
// theme: expressive
@Composable
fun ToggleTonal() {
    val checked = remember { mutableStateListOf(false, true) }
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        checked.forEachIndexed { i, isChecked ->
            TonalToggleButton(checked = isChecked, onCheckedChange = { checked[i] = it }) { Text("Bold") }
        }
    }
}

// example: togglebutton.outlined
// title: Outlined, off and on
// theme: expressive
@Composable
fun ToggleOutlined() {
    val checked = remember { mutableStateListOf(false, true) }
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        checked.forEachIndexed { i, isChecked ->
            OutlinedToggleButton(checked = isChecked, onCheckedChange = { checked[i] = it }) { Text("Bold") }
        }
    }
}

/* ---------------- FABs ---------------- */

// example: fab.small
// title: A small FAB
@Composable
fun FabSmall() {
    SmallFloatingActionButton(onClick = {}) { Icon(Icons.Filled.Add, "Add") }
}

// example: fab.medium
// title: A medium FAB
// theme: expressive
@Composable
fun FabMedium() {
    MediumFloatingActionButton(onClick = {}) {
        Icon(Icons.Filled.Add, "Add", Modifier.size(FloatingActionButtonDefaults.MediumIconSize))
    }
}

// example: fab.large
// title: A large FAB
@Composable
fun FabLarge() {
    LargeFloatingActionButton(onClick = {}) {
        Icon(Icons.Filled.Add, "Add", Modifier.size(FloatingActionButtonDefaults.LargeIconSize))
    }
}

// example: fab.extended.small
// title: A small extended FAB
// theme: expressive
@Composable
fun FabExtendedSmall() {
    SmallExtendedFloatingActionButton(
        text = { Text("Compose") },
        icon = { Icon(Icons.Filled.Edit, null) },
        onClick = {},
    )
}

// example: fab.extended.medium
// title: A medium extended FAB
// theme: expressive
@Composable
fun FabExtendedMedium() {
    MediumExtendedFloatingActionButton(
        text = { Text("Compose") },
        icon = { Icon(Icons.Filled.Edit, null, Modifier.size(FloatingActionButtonDefaults.MediumIconSize)) },
        onClick = {},
    )
}

// example: fab.extended.large
// title: A large extended FAB
// theme: expressive
@Composable
fun FabExtendedLarge() {
    LargeExtendedFloatingActionButton(
        text = { Text("Compose") },
        icon = { Icon(Icons.Filled.Edit, null, Modifier.size(FloatingActionButtonDefaults.LargeIconSize)) },
        onClick = {},
    )
}

/* ---------------- Dialog ---------------- */

// example: dialog.custom
// title: A basic dialog with your own layout
@Composable
fun DialogCustom() {
    // The Box only gives the picture a size. In an app, show the dialog when a state is true.
    Box(Modifier.size(360.dp, 300.dp)) {
        BasicAlertDialog(onDismissRequest = {}) {
            Surface(shape = MaterialTheme.shapes.large, tonalElevation = AlertDialogDefaults.TonalElevation) {
                Column(Modifier.padding(24.dp)) {
                    Text("Wi-Fi is off. Some photos may not load until you connect.")
                    Spacer(Modifier.height(24.dp))
                    TextButton(onClick = {}, modifier = Modifier.align(Alignment.End)) { Text("OK") }
                }
            }
        }
    }
}

/* ---------------- App bars ---------------- */

// example: appbarcolumn.overflow
// title: Actions in a column; extra ones go into a menu
// theme: expressive
@Composable
fun AppBarColumnOverflow() {
    AppBarColumn(maxItemCount = 3) {
        clickableItem(onClick = {}, icon = { Icon(Icons.Filled.Edit, null) }, label = "Edit")
        clickableItem(onClick = {}, icon = { Icon(Icons.Filled.Share, null) }, label = "Share")
        clickableItem(onClick = {}, icon = { Icon(Icons.Filled.Favorite, null) }, label = "Favorite")
        clickableItem(onClick = {}, icon = { Icon(Icons.Filled.Settings, null) }, label = "Settings")
    }
}

// example: bottomappbar.flexible
// title: A flexible bottom app bar
// theme: expressive
@Composable
fun BottomAppBarFlexible() {
    FlexibleBottomAppBar(Modifier.width(360.dp)) {
        IconButton(onClick = {}) { Icon(Icons.Filled.Home, "Home") }
        IconButton(onClick = {}) { Icon(Icons.Filled.Search, "Search") }
        FilledIconButton(onClick = {}) { Icon(Icons.Filled.Add, "Add") }
        IconButton(onClick = {}) { Icon(Icons.Filled.Favorite, "Favorites") }
        IconButton(onClick = {}) { Icon(Icons.Filled.Person, "Profile") }
    }
}

// Top app bars have the same color as the page. The border only shows where the bar ends.
private val barOutline @Composable get() = Modifier.width(360.dp).border(1.dp, MaterialTheme.colorScheme.outlineVariant)

// example: topappbar.center
// title: A center-aligned top app bar
@Composable
fun TopAppBarCenter() {
    CenterAlignedTopAppBar(
        title = { Text("Photos") },
        navigationIcon = { IconButton(onClick = {}) { Icon(Icons.Filled.Menu, "Menu") } },
        actions = { IconButton(onClick = {}) { Icon(Icons.Filled.Person, "Account") } },
        modifier = barOutline,
    )
}

// example: topappbar.medium
// title: A medium top app bar
@Composable
fun TopAppBarMedium() {
    MediumTopAppBar(
        title = { Text("Photos") },
        navigationIcon = { IconButton(onClick = {}) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back") } },
        modifier = barOutline,
    )
}

// example: topappbar.large
// title: A large top app bar
@Composable
fun TopAppBarLarge() {
    LargeTopAppBar(
        title = { Text("Photos") },
        navigationIcon = { IconButton(onClick = {}) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back") } },
        modifier = barOutline,
    )
}

// example: topappbar.large.flexible
// title: A large flexible top app bar with a subtitle
// theme: expressive
@Composable
fun TopAppBarLargeFlexible() {
    LargeFlexibleTopAppBar(
        title = { Text("Photos") },
        subtitle = { Text("1,204 items") },
        navigationIcon = { IconButton(onClick = {}) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back") } },
        modifier = barOutline,
    )
}

// example: topappbar.tworows
// title: A two-row bar with a title that depends on the state
// theme: expressive
@Composable
fun TopAppBarTwoRows() {
    TwoRowsTopAppBar(
        // expanded is true while the bar shows both rows.
        title = { expanded -> Text(if (expanded) "All photos" else "Photos") },
        navigationIcon = { IconButton(onClick = {}) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back") } },
        collapsedHeight = 64.dp,
        expandedHeight = 120.dp,
        modifier = barOutline,
    )
}

/* ---------------- Bottom sheets ---------------- */

// example: sheet.scaffold
// title: A sheet that stays at the bottom of the screen
@Composable
fun SheetScaffold() {
    Box(Modifier.size(360.dp, 400.dp)) {
        BottomSheetScaffold(
            sheetContent = {
                Column(Modifier.padding(horizontal = 16.dp).padding(bottom = 24.dp)) {
                    Text("12 places nearby", style = MaterialTheme.typography.titleMedium)
                    Text("Drag up to see the list")
                }
            },
            sheetPeekHeight = 120.dp,
        ) { padding ->
            Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) { Text("Map") }
        }
    }
}

// example: sheet.standalone
// title: A sheet on its own, without a dim layer
@Composable
fun SheetStandalone() {
    Box(Modifier.size(360.dp, 300.dp)) {
        BottomSheet(state = rememberBottomSheetState(SheetValue.Expanded)) {
            Text("Filters", Modifier.padding(horizontal = 16.dp), style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(80.dp))
        }
    }
}

/* ---------------- Carousel ---------------- */

// example: carousel.hero
// title: A centered hero carousel: one big item in the middle
// theme: expressive
@Composable
fun CarouselHero() {
    val colors = listOf(Color(0xFF8E6CEF), Color(0xFFEF6C8E), Color(0xFF6CB4EF), Color(0xFF6CEF9B))
    HorizontalCenteredHeroCarousel(
        state = rememberCarouselState(initialItem = 1) { colors.size },
        itemSpacing = 8.dp,
        modifier = Modifier.width(360.dp).height(200.dp),
    ) { index ->
        Box(Modifier.fillMaxSize().maskClip(MaterialTheme.shapes.extraLarge).background(colors[index]))
    }
}

/* ---------------- Drawers ---------------- */

@Composable
private fun DrawerItems() {
    var selected by remember { mutableIntStateOf(0) }
    Text("Mail", Modifier.padding(16.dp))
    listOf("Inbox" to Icons.Filled.Email, "Favorites" to Icons.Filled.Favorite).forEachIndexed { i, (label, icon) ->
        NavigationDrawerItem(
            label = { Text(label) },
            icon = { Icon(icon, null) },
            selected = selected == i,
            onClick = { selected = i },
            modifier = Modifier.padding(horizontal = 12.dp),
        )
    }
}

// example: drawer.dismissible
// title: An open dismissible drawer pushes the content aside
@Composable
fun DrawerDismissible() {
    // Open only for this picture. Normally: rememberDrawerState(DrawerValue.Closed)
    val drawerState = rememberDrawerState(DrawerValue.Open)
    Box(Modifier.size(480.dp, 300.dp)) {
        DismissibleNavigationDrawer(
            drawerState = drawerState,
            drawerContent = { DismissibleDrawerSheet(Modifier.width(240.dp)) { DrawerItems() } },
        ) {
            Box(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.surfaceContainer), contentAlignment = Alignment.Center) { Text("Content") }
        }
    }
}

// example: drawer.permanent
// title: A permanent drawer next to the content
@Composable
fun DrawerPermanent() {
    Box(Modifier.size(480.dp, 300.dp)) {
        PermanentNavigationDrawer(
            drawerContent = { PermanentDrawerSheet(Modifier.width(240.dp)) { DrawerItems() } },
        ) {
            Box(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.surfaceContainer), contentAlignment = Alignment.Center) { Text("Content") }
        }
    }
}

/* ---------------- Floating toolbar ---------------- */

// example: toolbar.vertical
// title: A vertical floating toolbar
// theme: expressive
@Composable
fun ToolbarVertical() {
    VerticalFloatingToolbar(expanded = true) {
        IconButton(onClick = {}) { Icon(Icons.Filled.Edit, "Edit") }
        IconButton(onClick = {}) { Icon(Icons.Filled.Share, "Share") }
        IconButton(onClick = {}) { Icon(Icons.Filled.Favorite, "Favorite") }
    }
}

/* ---------------- List ---------------- */

// example: listitem.segmented
// title: Segmented items: only the outer corners are round
// theme: expressive
@Composable
fun ListItemSegmented() {
    val items = listOf("Wi-Fi", "Bluetooth", "Mobile data")
    Column(Modifier.width(360.dp), verticalArrangement = Arrangement.spacedBy(ListItemDefaults.SegmentedGap)) {
        items.forEachIndexed { index, label ->
            SegmentedListItem(
                onClick = {},
                shapes = ListItemDefaults.segmentedShapes(index = index, count = items.size),
                trailingContent = { Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, null) },
            ) { Text(label) }
        }
    }
}

/* ---------------- Loading ---------------- */

// example: loading.contained
// title: A contained loading indicator
// theme: expressive
@Composable
fun LoadingContained() {
    ContainedLoadingIndicator()
}

/* ---------------- Search ---------------- */

// example: searchbar.docked
// title: A docked search bar with suggestions open
@Composable
fun SearchBarDocked() {
    var query by remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(true) }
    DockedSearchBar(
        inputField = {
            SearchBarDefaults.InputField(
                query = query,
                onQueryChange = { query = it },
                onSearch = { expanded = false },
                expanded = expanded,
                onExpandedChange = { expanded = it },
                placeholder = { Text("Search photos") },
                leadingIcon = { Icon(Icons.Filled.Search, null) },
            )
        },
        expanded = expanded,
        onExpandedChange = { expanded = it },
        modifier = Modifier.width(360.dp),
    ) {
        listOf("Beach", "Mountains", "Snow").forEach { ListItem(headlineContent = { Text(it) }) }
    }
}

// example: searchbar.appbar
// title: A search field in an app bar
// theme: expressive
@Composable
fun SearchBarAppBar() {
    val text = rememberTextFieldState()
    val state = rememberSearchBarState()
    AppBarWithSearch(
        state = state,
        inputField = {
            SearchBarDefaults.InputField(
                textFieldState = text,
                searchBarState = state,
                onSearch = {},
                placeholder = { Text("Search photos") },
            )
        },
        navigationIcon = { IconButton(onClick = {}) { Icon(Icons.Filled.Menu, "Menu") } },
        actions = { IconButton(onClick = {}) { Icon(Icons.Filled.Person, "Account") } },
        modifier = Modifier.width(400.dp),
    )
}

@Composable
private fun Suggestions() {
    listOf("Beach", "Mountains", "Snow").forEach {
        ListItem(
            headlineContent = { Text(it) },
            leadingContent = { Icon(Icons.Filled.Search, null) },
            colors = ListItemDefaults.colors(containerColor = Color.Transparent),
        )
    }
}

// The search bar and its expanded form share one state and one text field state.
// Open only for this picture. Normally: rememberSearchBarState()

// example: searchbar.expanded.fullscreen
// title: Expanded to the full screen
// theme: expressive
@Composable
fun SearchBarExpandedFullScreen() {
    val text = rememberTextFieldState()
    val state = rememberSearchBarState(SearchBarValue.Expanded)
    val field = @Composable {
        SearchBarDefaults.InputField(textFieldState = text, searchBarState = state, onSearch = {}, placeholder = { Text("Search photos") })
    }
    Box(Modifier.size(360.dp, 360.dp)) {
        SearchBar(state = state, inputField = field)
        ExpandedFullScreenSearchBar(state = state, inputField = field) { Suggestions() }
    }
}

// example: searchbar.expanded.contained
// title: Expanded to the full screen, contained style
// theme: expressive
@Composable
fun SearchBarExpandedContained() {
    val text = rememberTextFieldState()
    val state = rememberSearchBarState(SearchBarValue.Expanded)
    val field = @Composable {
        SearchBarDefaults.InputField(textFieldState = text, searchBarState = state, onSearch = {}, placeholder = { Text("Search photos") })
    }
    Box(Modifier.size(360.dp, 360.dp)) {
        SearchBar(state = state, inputField = field)
        ExpandedFullScreenContainedSearchBar(state = state, inputField = field) { Suggestions() }
    }
}

// example: searchbar.expanded.docked
// title: Expanded as a drop-down under the field
// theme: expressive
@Composable
fun SearchBarExpandedDocked() {
    val text = rememberTextFieldState()
    val state = rememberSearchBarState(SearchBarValue.Expanded)
    val field = @Composable {
        SearchBarDefaults.InputField(textFieldState = text, searchBarState = state, onSearch = {}, placeholder = { Text("Search photos") })
    }
    Box(Modifier.size(360.dp, 320.dp)) {
        SearchBar(state = state, inputField = field, modifier = Modifier.width(328.dp))
        ExpandedDockedSearchBar(state = state, inputField = field) { Suggestions() }
    }
}

// example: searchbar.expanded.gap
// title: Expanded as a separate drop-down with a gap
// theme: expressive
@Composable
fun SearchBarExpandedGap() {
    val text = rememberTextFieldState()
    val state = rememberSearchBarState(SearchBarValue.Expanded)
    val field = @Composable {
        SearchBarDefaults.InputField(textFieldState = text, searchBarState = state, onSearch = {}, placeholder = { Text("Search photos") })
    }
    Box(Modifier.size(360.dp, 320.dp)) {
        SearchBar(state = state, inputField = field, modifier = Modifier.width(328.dp))
        ExpandedDockedSearchBarWithGap(state = state, inputField = field) { Suggestions() }
    }
}

/* ---------------- Tabs ---------------- */

// example: tabs.secondary.scrollable
// title: Secondary tabs that scroll
@Composable
fun TabsSecondaryScrollable() {
    var selected by remember { mutableIntStateOf(0) }
    val titles = listOf("Overview", "Specifications", "Reviews", "Questions", "Related")
    SecondaryScrollableTabRow(selectedTabIndex = selected, modifier = Modifier.width(360.dp)) {
        titles.forEachIndexed { index, title ->
            Tab(selected = selected == index, onClick = { selected = index }, text = { Text(title) })
        }
    }
}

/* ---------------- Text fields ---------------- */

// example: textfield.outlined
// title: An outlined text field
@Composable
fun TextFieldOutlined() {
    val state = rememberTextFieldState("Ada")
    OutlinedTextField(state = state, label = { Text("First name") })
}

// example: textfield.secure.filled
// title: A filled password field
@Composable
fun TextFieldSecureFilled() {
    val state = rememberTextFieldState("hunter2")
    SecureTextField(state = state, label = { Text("Password") })
}

/* ---------------- Theme ---------------- */

// example: theme.expressive
// title: The Expressive theme with its default values
@Composable
fun ThemeExpressive() {
    // Values left out (colors, shapes, ...) use the Expressive defaults.
    MaterialExpressiveTheme {
        Surface {
            Row(Modifier.padding(16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = {}, shapes = ButtonDefaults.shapes()) { Text("Save") }
                ContainedLoadingIndicator(Modifier.size(40.dp))
            }
        }
    }
}

/* ---------------- Wide navigation rail ---------------- */

// example: widerail.modal
// title: An expanded modal wide rail over the content
// theme: expressive
@Composable
fun WideRailModal() {
    var selected by remember { mutableIntStateOf(0) }
    // Open only for this picture. Normally: rememberWideNavigationRailState()
    val state = rememberWideNavigationRailState(WideNavigationRailValue.Expanded)
    val items = listOf("Home" to Icons.Filled.Home, "Favorites" to Icons.Filled.Favorite, "Settings" to Icons.Filled.Settings)
    Box(Modifier.size(400.dp, 320.dp)) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text("Content") }
        ModalWideNavigationRail(state = state, hideOnCollapse = true) {
            items.forEachIndexed { index, (label, icon) ->
                WideNavigationRailItem(
                    railExpanded = true,
                    selected = selected == index,
                    onClick = { selected = index },
                    icon = { Icon(icon, contentDescription = null) },
                    label = { Text(label) },
                )
            }
        }
    }
}

/* ---------------- Small helpers ---------------- */

// example: small.providetextstyle
// title: Two texts that take the style from ProvideTextStyle
@Composable
fun SmallProvideTextStyle() {
    ProvideTextStyle(MaterialTheme.typography.headlineSmall) {
        Column {
            Text("Both lines")
            Text("use headlineSmall")
        }
    }
}

// example: small.scrim
// title: A scrim over some content
@Composable
fun SmallScrim() {
    Box(Modifier.size(240.dp, 120.dp)) {
        Text("Content under the scrim", Modifier.padding(16.dp))
        Scrim(contentDescription = "Close", onClick = { /* close what is on top */ }, alpha = { 0.6f })
    }
}

// example: small.draghandle
// title: A handle between two panes
// theme: expressive
@Composable
fun SmallDragHandle() {
    Row(Modifier.size(320.dp, 140.dp), verticalAlignment = Alignment.CenterVertically) {
        Surface(Modifier.weight(1f).fillMaxHeight(), color = MaterialTheme.colorScheme.surfaceContainer, shape = MaterialTheme.shapes.large) {}
        VerticalDragHandle(Modifier.padding(horizontal = 8.dp))
        Surface(Modifier.weight(1f).fillMaxHeight(), color = MaterialTheme.colorScheme.surfaceContainer, shape = MaterialTheme.shapes.large) {}
    }
}

// example: small.label
// title: A label that is always shown
// theme: expressive
@Composable
fun SmallLabel() {
    Box(Modifier.size(160.dp, 100.dp), contentAlignment = Alignment.BottomCenter) {
        Label(
            label = { PlainTooltip { Text("Favorite") } },
            // Always shown. Without it, the label shows on hover or long press.
            isPersistent = true,
        ) {
            Icon(Icons.Filled.Favorite, contentDescription = "Favorite")
        }
    }
}

// example: small.scrollfield
// title: A scroll field to pick a minute
// theme: expressive
@Composable
fun SmallScrollField() {
    val state = rememberScrollFieldState(itemCount = 60, index = 15)
    ScrollField(state = state, modifier = Modifier.size(96.dp, 160.dp))
}
