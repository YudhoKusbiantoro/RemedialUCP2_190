package com.example.remedialucp2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.remedialucp2.repositori.RepositoriBuku
import com.example.remedialucp2.room.Buku
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class HomeBukuViewModel(private val repositoriBuku: RepositoriBuku) : ViewModel() {
    val semuaBuku: StateFlow<List<Buku>> = repositoriBuku.getAllBukuStream()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val semuaKategori = repositoriBuku.getAllKategoriStream()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
}