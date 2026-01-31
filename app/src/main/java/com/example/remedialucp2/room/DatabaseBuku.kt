package com.example.remedialucp2.room

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [Buku::class, Penulis::class, Kategori::class, BookAuthorCrossRef::class],
    version = 1,
    exportSchema = false
)
abstract class DatabaseBuku : RoomDatabase() {
    abstract fun bukuDao(): BukuDao
    abstract fun penulisDao(): PenulisDao
    abstract fun kategoriDao(): KategoriDao

    companion object {
        @Volatile private var INSTANCE: DatabaseBuku? = null

        fun getDatabase(context: Context): DatabaseBuku {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    DatabaseBuku::class.java,
                    "database_buku"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}