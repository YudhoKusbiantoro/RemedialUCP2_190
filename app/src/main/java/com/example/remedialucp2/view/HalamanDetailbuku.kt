package com.example.remedialucp2.view.uicontroler

import androidx.compose.foundation.Text
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.liveData
import androidx.compose.runtime.remember
import androidx.compose.ui.tooling.preview.Preview
import com.example.remedialucp2.room.Buku
import com.example.remedialucp2.viewmodel.DetailBukuViewModel

@Composable
fun HalamanDetailBuku() {
    val viewModel = DetailBukuViewModel()
    val buku by remember { liveData { viewModel.bukuDetail } }

    buku.value?.let { buku ->
        Text(text = "Judul: ${buku.judul}")
        Text(text = "ISBN: ${buku.isbn}")
        Text(text = "Deskripsi: ${buku.deskripsi}")
    }
}

@Preview
@Composable
fun PreviewHalamanDetailBuku() {
    HalamanDetailBuku()
}