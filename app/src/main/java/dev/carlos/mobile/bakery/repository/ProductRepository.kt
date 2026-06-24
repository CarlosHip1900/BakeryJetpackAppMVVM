package dev.carlos.mobile.bakery.repository

import dev.carlos.mobile.bakery.data.ProductDao
import dev.carlos.mobile.bakery.model.Product

class ProductRepository(
    private val dao: ProductDao
) {

    val products =
        dao.getAllProducts()

    suspend fun insert(product: Product) {
        dao.insert(product)
    }

    suspend fun update(product: Product) {
        dao.update(product)
    }

    suspend fun delete(product: Product) {
        dao.delete(product)
    }
}