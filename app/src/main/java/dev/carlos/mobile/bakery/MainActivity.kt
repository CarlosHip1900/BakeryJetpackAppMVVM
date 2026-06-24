package dev.carlos.mobile.bakery

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import dev.carlos.mobile.bakery.data.AppDatabaseProvider
import dev.carlos.mobile.bakery.repository.ProductRepository
import dev.carlos.mobile.bakery.ui.theme.BakeryTheme
import dev.carlos.mobile.bakery.view.nav.BottomNavigationBar
import dev.carlos.mobile.bakery.view.nav.Screen
import dev.carlos.mobile.bakery.view.screen.AboutScreen
import dev.carlos.mobile.bakery.view.screen.HomeScreen
import dev.carlos.mobile.bakery.view.screen.ProductEditScreen
import dev.carlos.mobile.bakery.view.screen.ProductFormScreen
import dev.carlos.mobile.bakery.view.screen.ProductListScreen
import dev.carlos.mobile.bakery.viewmodel.ProductViewModel
import dev.carlos.mobile.bakery.viewmodel.ProductViewModelFactory

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {

            BakeryTheme {

                val database =
                    AppDatabaseProvider.getDatabase(this)

                val repository =
                    ProductRepository(
                        database.productDao(),
                    )

                val productViewModel: ProductViewModel =
                    viewModel(
                        factory = ProductViewModelFactory(
                            repository
                        )
                    )

                val navController =
                    rememberNavController()

                MainScreen(
                    navController = navController,
                    productViewModel = productViewModel
                )
            }
        }
    }
}
@Composable
fun MainScreen(
    navController: NavHostController,
    productViewModel: ProductViewModel
){
    Scaffold(
        bottomBar = {
            BottomNavigationBar(navController)
        }
    ) { padding ->

        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(padding)
        ) {

            composable(Screen.Home.route) {
                HomeScreen()
            }

            composable(Screen.Products.route) {
                ProductListScreen(
                    viewModel = productViewModel,
                    navController = navController
                )
            }


            composable(Screen.About.route) {
                AboutScreen()
            }

            composable(Screen.ProductForm.route) {
                ProductFormScreen(
                    productViewModel = productViewModel,
                    navController = navController
                )
            }

            composable(
                route = Screen.ProductEdit.route,
                arguments = listOf(navArgument("productId") { type = NavType.IntType })
            ) { backStackEntry ->
                val productId = backStackEntry.arguments?.getInt("productId") ?: return@composable
                ProductEditScreen(
                    productId = productId,
                    productViewModel = productViewModel,
                    navController = navController
                )
            }
        }
    }
}