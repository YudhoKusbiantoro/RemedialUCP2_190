package com.example.remedialucp2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.remedialucp2.repositori.RepositoriBuku
import com.example.remedialucp2.room.Buku
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class DetailBukuViewModel(private val repositoriBuku: RepositoriBuku) : ViewModel() {
    private var _bukuId: Int = 0
    lateinit var bukuDetail: StateFlow<Buku?>

    fun setBukuId(id: Int) {
        _bukuId = id
        bukuDetail = repositoriBuku.getBukuStream(id)
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)
    }

    fun deleteBuku() {
        viewModelScope.launch {
            repositoriBuku.deleteBuku(_bukuId)
        }
    }
}