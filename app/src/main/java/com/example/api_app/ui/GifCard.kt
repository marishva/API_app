package com.example.api_app.ui

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.ImageLoader
import coil.compose.AsyncImage
import coil.decode.GifDecoder
import com.example.api_app.R
import com.example.api_app.data.db.GifEntity

@Composable
fun GifCard(item: GifEntity, number: Int) {
    // ★ ctx выносим СЮДА, на уровень Composable-функции
    val ctx = LocalContext.current
    val ratio = if (item.height > 0) item.width.toFloat() / item.height else 1f

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(ratio)
            .clip(RoundedCornerShape(12.dp))
            .background(Color.DarkGray)
            .clickable {
                // ★ Здесь ctx уже готов — просто показываем Toast
                Toast.makeText(ctx, "№$number: ${item.title}", Toast.LENGTH_SHORT).show()
            }
    ) {
        AsyncImage(
            model = item.url,
            contentDescription = stringResource(R.string.image_desc),
            contentScale = ContentScale.Crop,
            imageLoader = coilImageLoader(),
            modifier = Modifier.fillMaxSize()
        )
        Text(
            text = stringResource(R.string.item_number, number),
            color = Color.White,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(8.dp)
        )
    }
}

@Composable
private fun coilImageLoader(): ImageLoader {
    val ctx = LocalContext.current
    return remember(ctx) {
        ImageLoader.Builder(ctx)
            .components { add(GifDecoder.Factory()) }
            .build()
    }
}