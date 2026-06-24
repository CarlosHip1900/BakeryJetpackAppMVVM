package dev.carlos.mobile.bakery.data

import android.content.Context
import androidx.room.Room

object AppDatabaseProvider {

    @Volatile
    private var INSTANCE: BakeryDatabase? = null

    fun getDatabase(
        context: Context,
    ): BakeryDatabase {

        return INSTANCE ?: synchronized(this) {

            val instance = Room.databaseBuilder(
                context.applicationContext,
                BakeryDatabase::class.java,
                "bakery_database"
            )
                .fallbackToDestructiveMigration(dropAllTables = true)
                .build()

            INSTANCE = instance

            instance
        }
    }
}