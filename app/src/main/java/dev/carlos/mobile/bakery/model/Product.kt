package dev.carlos.mobile.bakery.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(tableName = "products")
data class Product(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val name: String,

    val description: String,

    val category: String,

    val price: Double,

    val sellerName: String,

    val sellerPhone: String,

    val password : String
)