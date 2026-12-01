package com.example.api_app.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.api_app.data.db.GifDatabase
import com.example.api_app.data.db.GifEntity
import com.example.api_app.data.repo.GifRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flatMapLatest

@OptIn(ExperimentalCoroutinesApi::class)   // ← для flatMapLatest
class GifViewModel(private val db: GifDatabase, private val query: String) : ViewModel() {

    private val repo = GifRepository(db)
    private val reloadSignal = MutableStateFlow(Unit)

    // ★ Тип именно Flow, а не StateFlow — cachedIn возвращает Flow
    val paging: Flow<PagingData<GifEntity>> = reloadSignal
        .flatMapLatest { repo.stream(query) }
        .cachedIn(viewModelScope)

    fun retry() { reloadSignal.value = Unit }
}