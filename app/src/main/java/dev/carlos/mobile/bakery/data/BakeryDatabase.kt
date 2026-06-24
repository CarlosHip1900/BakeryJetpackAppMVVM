package dev.carlos.mobile.bakery.data

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import dev.carlos.mobile.bakery.model.Product

@Database(
    entities = [Product::class],
    version = 3,
)
@TypeConverters(Converters::class)
abstract class BakeryDatabase : RoomDatabase() {

    abstract fun productDao(): ProductDao
}