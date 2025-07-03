package com.mathwalapanga.presentation.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.mathwalapanga.presentation.ui.screens.*

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object Dashboard : Screen("dashboard", "Home", Icons.Default.Home)
    object Algebra : Screen("algebra", "Solve", Icons.Default.Calculate)
    object Graph : Screen("graph", "Graph", Icons.Default.ShowChart)
    object Trigonometry : Screen("trigonometry", "Trig", Icons.Default.Functions)
    object Logarithm : Screen("logarithm", "Log", Icons.Default.Science)
    object Converter : Screen("converter", "Convert", Icons.Default.SwapHoriz)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MathWalaPangaApp() {
    val navController = rememberNavController()
    val items = listOf(
        Screen.Dashboard,
        Screen.Algebra,
        Screen.Graph,
        Screen.Trigonometry,
        Screen.Logarithm,
        Screen.Converter
    )

    Scaffold(
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination
                
                items.forEach { screen ->
                    NavigationBarItem(
                        icon = { Icon(screen.icon, contentDescription = screen.title) },
                        label = { Text(screen.title) },
                        selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                        onClick = {
                            navController.navigate(screen.route) {
                                // Pop up to the start destination of the graph and save state
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                // Avoid multiple copies of the same destination when reselecting the same item
                                launchSingleTop = true
                                // Restore state when reselecting a previously selected item
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Dashboard.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Dashboard.route) {
                DashboardScreen(
                    onNavigateToFeature = { route ->
                        navController.navigate(route)
                    }
                )
            }
            composable(Screen.Algebra.route) {
                AlgebraScreen()
            }
            composable(Screen.Graph.route) {
                GraphScreen()
            }
            composable(Screen.Trigonometry.route) {
                TrigonometryScreen()
            }
            composable(Screen.Logarithm.route) {
                LogarithmScreen()
            }
            composable(Screen.Converter.route) {
                ConverterScreen()
            }
        }
    }
}

