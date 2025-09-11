package com.deepakjetpackcompose.rideping.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.deepakjetpackcompose.rideping.ui.model.BottomBarModel
import com.deepakjetpackcompose.rideping.ui.viewmodels.AuthViewModel
import com.google.accompanist.pager.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalPagerApi::class)
@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    authViewModel: AuthViewModel = hiltViewModel<AuthViewModel>()
) {
    val pagerState = rememberPagerState()
    val scope = rememberCoroutineScope()
    val selectedIndex = remember { mutableIntStateOf(0) }
    val user = authViewModel.userinfo.collectAsStateWithLifecycle()
    val searchText = remember { mutableStateOf("") }

    val listOfBottomBar = listOf(
        BottomBarModel("Home", Icons.Default.Home) { selectedIndex.intValue = 0 },
        BottomBarModel("Map", Icons.Default.LocationOn) { selectedIndex.intValue = 1 },
        BottomBarModel("Alerts", Icons.Default.Notifications) { selectedIndex.intValue = 2 },
        BottomBarModel("Profile", Icons.Default.Person) { selectedIndex.intValue = 3 }
    )

    // fetch user info once
    LaunchedEffect(Unit) { authViewModel.getUserInfo() }

    // auto-scroll carousel
    LaunchedEffect(pagerState) {
        scope.launch {
            while (true) {
                delay(3000)
                val nextPage = (pagerState.currentPage + 1) % pagerState.pageCount
                pagerState.animateScrollToPage(nextPage)
            }
        }
    }

    Scaffold(
        bottomBar = {
            NavigationBar {
                listOfBottomBar.forEachIndexed { index, bottomBarModel ->
                    NavigationBarItem(
                        selected = selectedIndex.intValue == index,
                        onClick = bottomBarModel.onClick,
                        icon = { Icon(bottomBarModel.icon, contentDescription = null) },
                        label = { Text(bottomBarModel.title) }
                    )
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            // Welcome
            Text(
                text = "👋 Hi ${user.value.name},",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Track your metro in real-time with ease",
                fontSize = 16.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Search
            OutlinedTextField(
                value = searchText.value,
                onValueChange = { searchText.value = it },
                placeholder = { Text("Search for stations or routes") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.onSurfaceVariant
                )
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Carousel
            HorizontalPager(
                count = 4,
                state = pagerState,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
            ) { page ->
                val texts = listOf(
                    "🚇 Track your metro in real time",
                    "⏰ Get alerts when your station is near",
                    "🛡️ Plan safe & secure travel",
                    "⭐ Save your favorite routes"
                )
                Card(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(8.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    )
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = texts[page],
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Pager Indicator
            HorizontalPagerIndicator(
                pagerState = pagerState,
                modifier = Modifier.align(Alignment.CenterHorizontally),
                activeColor = MaterialTheme.colorScheme.primary,
                inactiveColor = Color.Gray
            )

            Spacer(modifier = Modifier.height(28.dp))

            // Quick Actions
            Text(
                text = "Quick Actions",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                FeatureCard("Nearby", Icons.Default.Place)
                FeatureCard("Live Arrivals", Icons.Default.ShoppingCart)
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                FeatureCard("Station Alerts", Icons.Default.Info)
                FeatureCard("Favorites", Icons.Default.Star)
            }

            Spacer(modifier = Modifier.height(28.dp))

            // Live Updates Section
            Text(
                text = "Live Metro Updates",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(12.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("🚧 Blue Line Delay - Expect +10 mins", fontSize = 14.sp, fontWeight = FontWeight.Medium)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("🛠️ Maintenance work on Violet Line tonight", fontSize = 14.sp, fontWeight = FontWeight.Medium)
                }
            }
        }
    }
}

@Composable
fun FeatureCard(title: String, icon: androidx.compose.ui.graphics.vector.ImageVector) {
    Card(
        modifier = Modifier
            .size(150.dp, 100.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer
        )
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(icon, contentDescription = title, tint = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.height(8.dp))
            Text(title, fontWeight = FontWeight.Medium)
        }
    }
}
