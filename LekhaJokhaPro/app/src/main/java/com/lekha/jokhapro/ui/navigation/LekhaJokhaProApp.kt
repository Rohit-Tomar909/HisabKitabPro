package com.lekha.jokhapro.ui.navigation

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
import com.lekha.jokhapro.ui.screens.*

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object Dashboard : Screen("dashboard", "Dashboard", Icons.Default.Dashboard)
    object Customers : Screen("customers", "Customers", Icons.Default.People)
    object Transactions : Screen("transactions", "Transactions", Icons.Default.AccountBalance)
    object Inventory : Screen("inventory", "Inventory", Icons.Default.Inventory)
    object Bills : Screen("bills", "Bills", Icons.Default.Receipt)
    object Reports : Screen("reports", "Reports", Icons.Default.Analytics)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LekhaJokhaProApp() {
    val navController = rememberNavController()
    
    val items = listOf(
        Screen.Dashboard,
        Screen.Customers,
        Screen.Transactions,
        Screen.Inventory,
        Screen.Bills,
        Screen.Reports
    )
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Lekha Jokha Pro") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination
                
                items.forEach { screen ->
                    NavigationBarItem(
                        icon = { Icon(screen.icon, contentDescription = null) },
                        label = { Text(screen.title) },
                        selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                        onClick = {
                            navController.navigate(screen.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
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
            composable(Screen.Dashboard.route) { DashboardScreen() }
            composable(Screen.Customers.route) { CustomersScreen() }
            composable(Screen.Transactions.route) { TransactionsScreen() }
            composable(Screen.Inventory.route) { InventoryScreen() }
            composable(Screen.Bills.route) { BillsScreen() }
            composable(Screen.Reports.route) { ReportsScreen() }
        }
    }
}