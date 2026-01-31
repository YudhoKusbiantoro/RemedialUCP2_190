package com.example.remedialucp2.view.route

import androidx.navigation.NavController
import androidx.navigation.compose.composable

const val DestinasiNavigasiBuku = "navigasi_buku"
const val DestinasiHomeBuku = "home_buku"
const val DestinasiEntryBuku = "entry_buku"
const val DestinasiDetailBuku = "detail_buku"
const val DestinasiEditBuku = "edit_buku"
const val DestinasiKelolaKategori = "kelola_kategori"

fun NavController.navigasiBuku() {
    composable(DestinasiHomeBuku) {
        HalamanHomeBuku()
    }
    composable(DestinasiEntryBuku) {
        HalamanEntryBuku()
    }
    composable(DestinasiDetailBuku) {
        HalamanDetailBuku()
    }
    composable(DestinasiEditBuku) {
        HalamanEditBuku()
    }
    composable(DestinasiKelolaKategori) {
        HalamanKelolaKategori()
    }
}