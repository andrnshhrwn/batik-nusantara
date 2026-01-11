package com.pab.batik_nusantara.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.pab.batik_nusantara.data.models.BatikEntity

@Dao
interface BatikDao {
    @Query("SELECT * FROM batik")
    suspend fun getAll(): List<BatikEntity>

    @Query("SELECT * FROM batik WHERE asal = :kategori")
    suspend fun getByKategori(kategori: String): List<BatikEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(data: List<BatikEntity>)
}