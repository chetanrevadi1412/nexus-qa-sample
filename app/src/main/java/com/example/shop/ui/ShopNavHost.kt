package com.example.shop.ui

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun ShopNavHost() {
    val nav = rememberNavController()
    NavHost(navController = nav, startDestination = "home") {
        composable("home") {
            HomeScreen(
                onSearch = { nav.navigate("search") },
                onCart = { nav.navigate("cart") },
                onProfile = { nav.navigate("profile") },
            )
        }
        composable("search") {
            SearchScreen(onResult = { nav.navigate("product_detail") })
        }
        composable("product_detail") {
            ProductDetailScreen(onAddToCart = { nav.navigate("cart") })
        }
        composable("cart") {
            CartScreen(onCheckout = { nav.navigate("payment") })
        }
        composable("payment") {
            PaymentScreen(onPaid = { nav.navigate("orders") })
        }
        composable("orders") { OrdersScreen() }
        composable("profile") { ProfileScreen() }
    }
}
