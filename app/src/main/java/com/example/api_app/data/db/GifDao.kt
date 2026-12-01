package com.example.api_app.data.db

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface GifDao {
    @Query("SELECT * FROM gifs ORDER BY position ASC")
    fun pagingSource(): PagingSource<Int, GifEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<GifEntity>)

    @Query("DELETE FROM gifs")
    suspend fun clearAll()
}