package com.example.api_app.data.remote

import androidx.paging.ExperimentalPagingApi
import androidx.paging.LoadType
import androidx.paging.PagingState
import androidx.paging.RemoteMediator
import androidx.room.withTransaction
import com.example.api_app.data.api.GiphyApi
import com.example.api_app.data.db.GifDatabase
import com.example.api_app.data.db.GifEntity
import com.example.api_app.util.NetworkModule
import retrofit2.HttpException
import java.io.IOException

@OptIn(ExperimentalPagingApi::class)
class GiphyRemoteMediator(
    private val query: String,
    private val db: GifDatabase,
    private val api: GiphyApi = NetworkModule.api
) : RemoteMediator<Int, GifEntity>() {

    private val dao = db.gifDao()
    private val pageSize = 10

    override suspend fun load(
        loadType: LoadType,
        state: PagingState<Int, GifEntity>
    ): MediatorResult {
        return try {
            val offset = when (loadType) {
                LoadType.REFRESH -> 0
                LoadType.PREPEND -> return MediatorResult.Success(endOfPaginationReached = true)
                LoadType.APPEND -> {
                    val last = state.lastItemOrNull()
                        ?: return MediatorResult.Success(endOfPaginationReached = true)
                    last.position + 1
                }
            }

            val response = api.search(
                query = query,
                apiKey = NetworkModule.API_KEY,
                limit = pageSize,
                offset = offset
            )

            val items = response.data
            val start = offset

            db.withTransaction {
                if (loadType == LoadType.REFRESH) dao.clearAll()
                dao.insertAll(items.mapIndexed { i, it ->
                    GifEntity(
                        id = it.id,
                        title = it.title,
                        url = it.images.fixed_width.url,
                        width = it.images.fixed_width.width,
                        height = it.images.fixed_width.height,
                        position = start + i
                    )
                })
            }

            MediatorResult.Success(
                endOfPaginationReached = offset + items.size >= response.pagination.total_count
            )
        } catch (e: IOException) {
            MediatorResult.Error(e)
        } catch (e: HttpException) {
            MediatorResult.Error(e)
        }
    }
}