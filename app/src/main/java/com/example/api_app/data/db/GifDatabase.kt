package com.example.api_app.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [GifEntity::class], version = 1, exportSchema = false)
abstract class GifDatabase : RoomDatabase() {
    abstract fun gifDao(): GifDao

    companion object {
        @Volatile private var INSTANCE: GifDatabase? = null

        fun get(context: Context): GifDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    GifDatabase::class.java,
                    "gifs.db"
                ).build().also { INSTANCE = it }
            }
    }
}