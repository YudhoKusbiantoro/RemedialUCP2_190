package com.example.remedialucp2.room

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface BukuDao {
    @Query("SELECT * FROM buku WHERE id = :id")
    fun getBuku(id: Int): Flow<Buku?>

    @Query("SELECT * FROM buku ORDER BY judul ASC")
    fun getAllBuku(): Flow<List<Buku>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(buku: Buku): Long

    @Update
    suspend fun update(buku: Buku)

    @Query("UPDATE buku SET kategoriId = :kategoriId WHERE id = :bukuId")
    suspend fun updateKategori(bukuId: Int, kategoriId: Int?)

    @Query("UPDATE buku SET isDeleted = 1 WHERE id = :id")
    suspend fun softDelete(id: Int)

    @Transaction
    @Query("""
        WITH RECURSIVE category_tree AS (
            SELECT id FROM kategori WHERE id = :kategoriId
            UNION ALL
            SELECT k.id FROM kategori k
            INNER JOIN category_tree ct ON k.parentId = ct.id
        )
        SELECT b.* FROM buku b
        INNER JOIN category_tree ct ON b.kategoriId = ct.id
        ORDER BY b.judul ASC
    """)
    fun getBukuByKategoriRecursive(kategoriId: Int): Flow<List<Buku>>

    @Insert
    suspend fun insertBookAuthor(crossRef: BookAuthorCrossRef)

    @Query("DELETE FROM book_author_cross_ref WHERE bukuId = :bukuId")
    suspend fun deleteBookAuthors(bukuId: Int)
}

@Dao
interface PenulisDao {
    @Query("SELECT * FROM penulis ORDER BY nama ASC")
    fun getAllPenulis(): Flow<List<Penulis>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(penulis: Penulis): Long

    @Query("SELECT * FROM penulis WHERE id = :id")
    suspend fun getPenulis(id: Int): Penulis?
}

@Dao
interface KategoriDao {
    @Query("SELECT * FROM kategori ORDER BY nama ASC")
    fun getAllKategori(): Flow<List<Kategori>>

    @Query("SELECT * FROM kategori WHERE parentId = :parentId ORDER BY nama ASC")
    fun getChildren(parentId: Int): List<Kategori>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(kategori: Kategori)

    @Update
    suspend fun update(kategori: Kategori)

    @Query("UPDATE kategori SET isDeleted = 1 WHERE id = :id")
    suspend fun softDelete(id: Int)
}