package com.example.ecommerceapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ecommerceapp.ui.auth.LoginScreen
import com.example.ecommerceapp.ui.auth.RegisterScreen
import com.example.ecommerceapp.ui.favorite.FavouriteScreen
import com.example.ecommerceapp.ui.home.HomeScreen
import com.example.ecommerceapp.ui.product.ProductDetailScreen
import com.example.ecommerceapp.ui.product.ProductListScreen
import com.example.ecommerceapp.ui.product.UploadProductScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {

        composable("login") {
            LoginScreen(navController)
        }

        composable("register") {
            RegisterScreen(navController)
        }

        composable("home") {
            HomeScreen(navController)
        }

        composable("products") {
            ProductListScreen(navController)
        }

        composable("upload") {
            UploadProductScreen(navController)
        }

        composable("favourite") {
            FavouriteScreen()
        }

        composable("productDetail/{productId}") { backStackEntry ->

            val productId =
                backStackEntry.arguments?.getString("productId") ?: ""

            ProductDetailScreen(
                navController = navController,
                productId = productId
            )
        }
    }
}
