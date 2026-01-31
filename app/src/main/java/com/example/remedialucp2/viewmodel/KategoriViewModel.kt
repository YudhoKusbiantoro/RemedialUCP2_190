package com.example.remedialucp2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.remedialucp2.repositori.RepositoriBuku
import com.example.remedialucp2.room.Kategori
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class KategoriViewModel(private val repositoriBuku: RepositoriBuku) : ViewModel() {
    val semuaKategori: StateFlow<List<Kategori>> = repositoriBuku.getAllKategoriStream()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    var errorMessage: String? = null
        private set

    fun insertKategori(kategori: Kategori) {
        viewModelScope.launch {
            try {
                repositoriBuku.insertKategori(kategori)
                errorMessage = null
            } catch (e: Exception) {
                errorMessage = e.message
            }
        }
    }

    fun updateKategori(kategori: Kategori) {
        viewModelScope.launch {
            try {
                repositoriBuku.updateKategori(kategori)
                errorMessage = null
            } catch (e: Exception) {
                errorMessage = e.message
            }
        }
    }

    fun deleteKategori(kategoriId: Int) {
        viewModelScope.launch {
            try {
                repositoriBuku.deleteKategori(kategoriId)
                errorMessage = null
            } catch (e: Exception) {
                errorMessage = e.message
            }
        }
    }
}