package com.example.remedialucp2.viewmodel

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.remedialucp2.repositori.ContainerApp
import com.example.remedialucp2.repositori.RepositoriBuku

class PenyediaViewModel(private val repositoriBuku: RepositoriBuku) :
    ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(HomeBukuViewModel::class.java) -> {
                HomeBukuViewModel(repositoriBuku) as T
            }
            modelClass.isAssignableFrom(EntryBukuViewModel::class.java) -> {
                EntryBukuViewModel(repositoriBuku) as T
            }
            modelClass.isAssignableFrom(DetailBukuViewModel::class.java) -> {
                DetailBukuViewModel(repositoriBuku) as T
            }
            modelClass.isAssignableFrom(KategoriViewModel::class.java) -> {
                KategoriViewModel(repositoriBuku) as T
            }
            else -> throw IllegalArgumentException("ViewModel tidak diketahui")
        }
    }

    class Factory(application: Application) : ViewModelProvider.AndroidViewModelFactory(application) {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            val container = (application as com.example.remedialucp2.repositori.AplikasiBuku).container
            return PenyediaViewModel(container.repositoriBuku).create(modelClass)
        }
    }
}