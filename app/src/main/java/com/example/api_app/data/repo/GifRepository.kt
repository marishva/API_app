package com.example.api_app.data.repo

import androidx.paging.ExperimentalPagingApi
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.api_app.data.db.GifDatabase
import com.example.api_app.data.db.GifEntity
import com.example.api_app.data.remote.GiphyRemoteMediator
import kotlinx.coroutines.flow.Flow

@OptIn(ExperimentalPagingApi::class)
class GifRepository(private val db: GifDatabase) {

    fun stream(query: String): Flow<PagingData<GifEntity>> =
        Pager(
            config = PagingConfig(
                pageSize = 10,
                enablePlaceholders = false,
                prefetchDistance = 5
            ),
            remoteMediator = GiphyRemoteMediator(query, db),
            pagingSourceFactory = { db.gifDao().pagingSource() }
        ).flow
}