package com.example.remedialucp2.view.uicontroler

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.remedialucp2.room.Buku
import com.example.remedialucp2.viewmodel.HomeBukuViewModel

@Composable
fun HalamanHomeBuku() {
    val viewModel = HomeBukuViewModel()

    LazyColumn {
        items(viewModel.semuaBuku.value) { buku ->
            Text(text = "${buku.judul} (ISBN: ${buku.isbn})")
        }
    }
}

@Preview
@Composable
fun PreviewHalamanHomeBuku() {
    HalamanHomeBuku()
}