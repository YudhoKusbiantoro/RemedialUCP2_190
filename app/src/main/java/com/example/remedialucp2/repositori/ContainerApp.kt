package com.example.remedialucp2.repositori

import android.app.Application
import android.content.Context
import com.example.remedialucp2.room.DatabaseBuku

interface ContainerApp {
    val repositoriBuku: `RepositoriBuku.kt`
}

class ContainerDataApp(private val context: Context) : ContainerApp {
    override val repositoriBuku: `RepositoriBuku.kt` by lazy {
        OfflineRepositoriBuku(
            DatabaseBuku.getDatabase(context).bukuDao(),
            DatabaseBuku.getDatabase(context).kategoriDao(),
            DatabaseBuku.getDatabase(context).bookCopyDao(),
            DatabaseBuku.getDatabase(context).auditLogDao()
        )
    }
}

class AplikasiBuku : Application() {
    lateinit var container: ContainerApp

    override fun onCreate() {
        super.onCreate()
        container = ContainerDataApp(this)
    }
}