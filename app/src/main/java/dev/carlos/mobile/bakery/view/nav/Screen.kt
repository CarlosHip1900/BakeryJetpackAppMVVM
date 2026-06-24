package dev.carlos.mobile.bakery.view.nav

sealed class Screen(val route: String) {
    data object Home : Screen("home")
    data object Products : Screen("products")
    data object About : Screen("about")
    data object ProductForm : Screen("product_form")

    data object ProductEdit : Screen("product_edit/{productId}") {
        fun createRoute(productId: Int) = "product_edit/$productId"
    }
}