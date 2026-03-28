package com.quantumpick.lottery.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.quantumpick.lottery.ui.screens.GeneratorScreen
import com.quantumpick.lottery.ui.screens.HistoryScreen
import com.quantumpick.lottery.ui.screens.HomeScreen
import com.quantumpick.lottery.ui.screens.SettingsScreen
import com.quantumpick.lottery.ui.theme.OrbitronFamily
import com.quantumpick.lottery.ui.theme.QuantumBlack
import com.quantumpick.lottery.ui.theme.QuantumBorder
import com.quantumpick.lottery.ui.theme.QuantumGreen
import com.quantumpick.lottery.ui.theme.QuantumTextMuted

sealed class Screen(val route: String, val label: String, val icon: ImageVector) {
    data object Home : Screen("home", "Home", Icons.Default.Home)
    data object History : Screen("history", "History", Icons.Default.History)
    data object Settings : Screen("settings", "Settings", Icons.Default.Settings)
    data object Generator : Screen("generator/{gameId}", "Generator", Icons.Default.Home) {
        fun createRoute(gameId: String) = "generator/$gameId"
    }
}

private val bottomNavItems = listOf(Screen.Home, Screen.History, Screen.Settings)

@Composable
fun QuantumNavGraph(
    isPro: Boolean,
    onUpgradeClick: () -> Unit,
    onShowInterstitial: () -> Unit,
    onShowRewarded: (onRewarded: () -> Unit) -> Unit
) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    val showBottomBar = currentDestination?.route?.startsWith("generator") != true
    val currentRoute = currentDestination?.route

    Scaffold(
        containerColor = QuantumBlack,
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(
                    containerColor = QuantumBlack,
                    tonalElevation = 0.dp
                ) {
                    bottomNavItems.forEach { screen ->
                        val selected = currentDestination?.hierarchy?.any {
                            it.route == screen.route
                        } == true

                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                navController.navigate(screen.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = {
                                Icon(
                                    imageVector = screen.icon,
                                    contentDescription = screen.label
                                )
                            },
                            label = {
                                Text(
                                    text = screen.label.uppercase(),
                                    fontFamily = OrbitronFamily,
                                    fontWeight = FontWeight.Medium,
                                    fontSize = 9.sp
                                )
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = QuantumGreen,
                                selectedTextColor = QuantumGreen,
                                unselectedIconColor = QuantumTextMuted,
                                unselectedTextColor = QuantumTextMuted,
                                indicatorColor = QuantumGreen.copy(alpha = 0.1f)
                            )
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
            NavHost(
                navController = navController,
                startDestination = Screen.Home.route
            ) {
                composable(Screen.Home.route) {
                    HomeScreen(
                        onGameSelected = { gameId ->
                            navController.navigate(Screen.Generator.createRoute(gameId))
                        }
                    )
                }

                composable(Screen.History.route) {
                    HistoryScreen()
                }

                composable(Screen.Settings.route) {
                    SettingsScreen(
                        isPro = isPro,
                        onUpgradeClick = onUpgradeClick
                    )
                }

                composable(
                    route = Screen.Generator.route,
                    arguments = listOf(navArgument("gameId") { type = NavType.StringType })
                ) { backStackEntry ->
                    val gameId = backStackEntry.arguments?.getString("gameId") ?: return@composable
                    GeneratorScreen(
                        gameId = gameId,
                        isPro = isPro,
                        onBack = { navController.popBackStack() },
                        onShowInterstitial = onShowInterstitial,
                        onShowRewarded = onShowRewarded
                    )
                }
            }

            // PRO badge overlay — visible on all screens except Settings
            if (isPro && currentRoute != Screen.Settings.route) {
                Text(
                    text = "PRO",
                    fontFamily = OrbitronFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 9.sp,
                    color = QuantumBlack,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .statusBarsPadding()
                        .padding(top = 8.dp, end = 16.dp)
                        .zIndex(10f)
                        .clip(RoundedCornerShape(8.dp))
                        .background(QuantumGreen)
                        .padding(horizontal = 8.dp, vertical = 3.dp)
                )
            }
        }
    }
}
