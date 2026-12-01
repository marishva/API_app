package com.example.api_app.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.width
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.api_app.R

@Composable
fun GifScreen(query: String) {
    val context = LocalContext.current
    val vm: GifViewModel = viewModel(factory = GifViewModelFactory(context, query))
    val paging = vm.paging.collectAsLazyPagingItems()

    val isInitialLoading =
        paging.loadState.refresh is LoadState.Loading && paging.itemCount == 0

    when {
        isInitialLoading -> CenterLoader()
        paging.loadState.refresh is LoadState.Error -> {
            ErrorScreen(onRetry = { vm.retry() })
        }
        else -> GifList(paging = paging, onRetry = { vm.retry() })
    }
}

@Composable
private fun CenterLoader() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
        Spacer(Modifier.width(8.dp))
        Text(stringResource(R.string.loading))
    }
}