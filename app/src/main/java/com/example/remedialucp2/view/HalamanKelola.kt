package com.example.remedialucp2.view.uicontroler

import androidx.compose.foundation.Text
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.liveData
import androidx.compose.runtime.remember
import androidx.compose.ui.tooling.preview.Preview
import com.example.remedialucp2.room.Kategori
import com.example.remedialucp2.viewmodel.KategoriViewModel

@Composable
fun HalamanKelolaKategori() {
    val viewModel = KategoriViewModel()
    val kategoriList by remember { liveData { viewModel.semuaKategori } }

    kategoriList.value.forEach { kategori ->
        Text(text = "Kategori: ${kategori.nama}")
    }
}

@Preview
@Composable
fun PreviewHalamanKelolaKategori() {
    HalamanKelolaKategori()
}