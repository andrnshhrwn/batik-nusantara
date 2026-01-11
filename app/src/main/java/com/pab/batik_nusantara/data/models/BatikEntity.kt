package com.pab.batik_nusantara.data.models

import android.os.Parcelable
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.parcelize.Parcelize

@Parcelize
@Entity(tableName = "batik")
data class BatikEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nama: String,
    val asal: String,
    val filosofi: String = "",
    val imgResource: Int = 0
): Parcelable