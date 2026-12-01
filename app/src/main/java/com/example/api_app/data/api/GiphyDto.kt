package com.example.api_app.data.api

data class GiphyResponse(
    val data: List<GiphyItem>,
    val pagination: Pagination
)

data class Pagination(
    val total_count: Int,
    val count: Int,
    val offset: Int
)

data class GiphyItem(
    val id: String,
    val title: String,
    val images: Images
)

data class Images(
    val fixed_width: ImageSize,
    val original: ImageSize
)

data class ImageSize(
    val url: String,
    val width: Int,
    val height: Int
)