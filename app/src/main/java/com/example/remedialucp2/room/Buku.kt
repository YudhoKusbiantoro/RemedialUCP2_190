package com.example.remedialucp2.room

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey

@Entity(tableName = "buku")
data class Buku(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val judul: String,
    val isbn: String,
    val deskripsi: String,
    val kategoriId: Int? = null
)

@Entity(
    tableName = "book_author_cross_ref",
    primaryKeys = ["bukuId", "penulisId"],
    foreignKeys = [
        ForeignKey(
            entity = Buku::class,
            parentColumns = ["id"],
            childColumns = ["bukuId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = Penulis::class,
            parentColumns = ["id"],
            childColumns = ["penulisId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class BookAuthorCrossRef(
    val bukuId: Int,
    val penulisId: Int
)