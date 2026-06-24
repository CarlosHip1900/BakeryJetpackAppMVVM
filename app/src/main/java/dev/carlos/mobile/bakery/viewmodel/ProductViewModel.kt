package dev.carlos.mobile.bakery.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.carlos.mobile.bakery.model.Product
import dev.carlos.mobile.bakery.repository.ProductRepository
import kotlinx.coroutines.launch

class ProductViewModel(
    private val repository: ProductRepository
) : ViewModel() {

    val products = repository.products

    fun addProduct(
        name: String,
        description: String,
        category: String,
        price: Double,
        sellerName: String,
        sellerPhone: String,
        password: String
    ) {
        viewModelScope.launch {
            repository.insert(
                Product(
                    name = name,
                    description = description,
                    category = category,
                    price = price,
                    sellerName = sellerName,
                    sellerPhone = sellerPhone,
                    password = password
                )
            )
        }
    }

    fun updateProduct(product: Product) {
        viewModelScope.launch {
            repository.update(product)
        }
    }

    fun deleteProduct(product: Product) {
        viewModelScope.launch {
            repository.delete(product)
        }
    }

    fun checkPassword(product: Product, input: String): Boolean {
        return product.password == input
    }
}