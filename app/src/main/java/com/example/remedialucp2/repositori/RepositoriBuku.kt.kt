package com.example.remedialucp2.repositori

import com.example.remedialucp2.room.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import java.time.LocalDateTime

interface RepositoriBuku {
    fun getAllBukuStream(): Flow<List<Buku>>
    suspend fun insertBuku(buku: Buku, penulisIds: List<Int>, kategoriId: Int?)
    fun getBukuStream(id: Int): Flow<Buku?>
    suspend fun updateBuku(buku: Buku, penulisIds: List<Int>, kategoriId: Int?)
    suspend fun deleteBuku(id: Int)
    fun getAllKategoriStream(): Flow<List<Kategori>>
    suspend fun insertKategori(kategori: Kategori)
    suspend fun updateKategori(kategori: Kategori)
    suspend fun deleteKategori(kategoriId: Int)
    fun getBukuByKategoriStream(kategoriId: Int): Flow<List<Buku>>
    fun getAllBookCopiesStream(bukuId: Int): Flow<List<BookCopy>>
    suspend fun insertBookCopy(bookCopy: BookCopy)
    suspend fun updateBookCopyStatus(id: Int, status: String)
    suspend fun softDeleteBookCopy(id: Int)
}

class OfflineRepositoriBuku(
    private val bukuDao: BukuDao,
    private val kategoriDao: KategoriDao,
    private val bookCopyDao: BookCopyDao,
    private val auditLogDao: AuditLogDao
) : RepositoriBuku {

    override fun getAllBukuStream(): Flow<List<Buku>> = bukuDao.getAllBuku()

    override suspend fun insertBuku(buku: Buku, penulisIds: List<Int>, kategoriId: Int?) {
        if (!validateBukuInput(buku)) throw IllegalArgumentException("Validasi gagal")
        if (kategoriId != null && hasCyclicReference(kategoriId, kategoriId)) {
            throw IllegalStateException("Referensi siklik terdeteksi pada kategori")
        }
        val bukuId = bukuDao.insert(buku)
        for (penulisId in penulisIds) {
            bukuDao.insertBookAuthor(BookAuthorCrossRef(bukuId.toInt(), penulisId))
        }
        if (kategoriId != null) {
            bukuDao.updateKategori(bukuId.toInt(), kategoriId)
        }
        auditLogDao.insert(AuditLog(0, "INSERT", "Buku", "", buku.toString(), LocalDateTime.now()))
    }

    override fun getBukuStream(id: Int): Flow<Buku?> = bukuDao.getBuku(id)

    override suspend fun updateBuku(buku: Buku, penulisIds: List<Int>, kategoriId: Int?) {
        if (!validateBukuInput(buku)) throw IllegalArgumentException("Validasi gagal")
        val oldBuku = bukuDao.getBuku(buku.id).firstOrNull()
        bukuDao.update(buku)
        bukuDao.deleteBookAuthors(buku.id)
        for (penulisId in penulisIds) {
            bukuDao.insertBookAuthor(BookAuthorCrossRef(buku.id, penulisId))
        }
        if (kategoriId != null) {
            bukuDao.updateKategori(buku.id, kategoriId)
        }
        auditLogDao.insert(AuditLog(0, "UPDATE", "Buku", oldBuku.toString(), buku.toString(), LocalDateTime.now()))
    }

    override suspend fun deleteBuku(id: Int) {
        val oldBuku = bukuDao.getBuku(id).firstOrNull()
        bukuDao.softDelete(id)
        bukuDao.deleteBookAuthors(id)
        auditLogDao.insert(AuditLog(0, "SOFT_DELETE", "Buku", oldBuku.toString(), "", LocalDateTime.now()))
    }

    override fun getAllKategoriStream(): Flow<List<Kategori>> = kategoriDao.getAllKategori()

    override suspend fun insertKategori(kategori: Kategori) {
        if (kategori.parentId != null && hasCyclicReference(kategori.parentId, kategori.parentId)) {
            throw IllegalStateException("Referensi siklik terdeteksi")
        }
        kategoriDao.insert(kategori)
    }

    override suspend fun updateKategori(kategori: Kategori) {
        if (kategori.parentId != null && hasCyclicReference(kategori.id, kategori.parentId)) {
            throw IllegalStateException("Referensi siklik terdeteksi")
        }
        kategoriDao.update(kategori)
    }

    override suspend fun deleteKategori(kategoriId: Int) {
        bukuDao.database.withTransaction {
            val borrowed = bookCopyDao.hasBorrowedBooksInKategori(kategoriId)
            if (borrowed) {
                throw IllegalStateException("Kategori tidak dapat dihapus, terdapat buku dipinjam")
            }
            val books = bukuDao.getBukuByKategori(kategoriId)
            for (book in books) {
                bukuDao.updateKategori(book.id, null)
            }
            kategoriDao.softDelete(kategoriId)
        }
    }

    override fun getBukuByKategoriStream(kategoriId: Int): Flow<List<Buku>> = bukuDao.getBukuByKategoriRecursive(kategoriId)

    override fun getAllBookCopiesStream(bukuId: Int): Flow<List<BookCopy>> = bookCopyDao.getBookCopiesByBukuId(bukuId)

    override suspend fun insertBookCopy(bookCopy: BookCopy) {
        bookCopyDao.insert(bookCopy)
    }

    override suspend fun updateBookCopyStatus(id: Int, status: String) {
        if (status !in listOf("tersedia", "dipinjam")) throw IllegalArgumentException("Status tidak valid")
        bookCopyDao.updateStatus(id, status)
    }

    override suspend fun softDeleteBookCopy(id: Int) {
        val oldCopy = bookCopyDao.getBookCopy(id).firstOrNull()
        bookCopyDao.softDelete(id)
        auditLogDao.insert(AuditLog(0, "SOFT_DELETE", "BookCopy", oldCopy.toString(), "", LocalDateTime.now()))
    }

    private fun validateBukuInput(buku: Buku): Boolean {
        return buku.judul.isNotBlank() &&
                buku.isbn.matches(Regex("^\\d{13}\$")) &&
                buku.deskripsi.length <= 1000
    }

    private suspend fun hasCyclicReference(currentId: Int, targetId: Int): Boolean {
        if (currentId == targetId) return true
        val children = kategoriDao.getChildren(currentId)
        return children.any { hasCyclicReference(it.id, targetId) }
    }
}