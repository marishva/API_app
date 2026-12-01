package com.example.api_app.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "gifs")
data class GifEntity(
    @PrimaryKey val id: String,
    val title: String,
    val url: String,
    val width: Int,
    val height: Int,
    val position: Int
)