package com.example.remedialucp2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.remedialucp2.repositori.RepositoriBuku
import com.example.remedialucp2.room.Buku
import com.example.remedialucp2.room.Penulis
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class EntryBukuViewModel(private val repositoriBuku: RepositoriBuku) : ViewModel() {
    val semuaPenulis: StateFlow<List<Penulis>> = repositoriBuku.penulisDao.getAllPenulis()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val semuaKategori = repositoriBuku.getAllKategoriStream()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    var errorMessage: String? = null
        private set

    fun insertBuku(buku: Buku, penulisIds: List<Int>, kategoriId: Int?) {
        viewModelScope.launch {
            try {
                repositoriBuku.insertBuku(buku, penulisIds, kategoriId)
                errorMessage = null
            } catch (e: Exception) {
                errorMessage = e.message
            }
        }
    }

    fun updateBuku(buku: Buku, penulisIds: List<Int>, kategoriId: Int?) {
        viewModelScope.launch {
            try {
                repositoriBuku.updateBuku(buku, penulisIds, kategoriId)
                errorMessage = null
            } catch (e: Exception) {
                errorMessage = e.message
            }
        }
    }
}