package com.example.remedialucp2.view.uicontroler

import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import com.example.remedialucp2.room.Buku
import com.example.remedialucp2.viewmodel.EntryBukuViewModel

@Composable
fun HalamanEntryBuku() {
    val viewModel = EntryBukuViewModel()
    var judul by remember { mutableStateOf("") }
    var isbn by remember { mutableStateOf("") }
    var deskripsi by remember { mutableStateOf("") }

    OutlinedTextField(
        value = judul,
        onValueChange = { judul = it },
        label = { Text("Judul Buku") }
    )

    OutlinedTextField(
        value = isbn,
        onValueChange = { isbn = it },
        label = { Text("ISBN") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
    )

    OutlinedTextField(
        value = deskripsi,
        onValueChange = { deskripsi = it },
        label = { Text("Deskripsi") },
        maxLines = 5
    )
}

@Preview
@Composable
fun PreviewHalamanEntryBuku() {
    HalamanEntryBuku()
}