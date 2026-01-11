package com.pab.batik_nusantara.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.pab.batik_nusantara.data.models.BatikEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import com.pab.batik_nusantara.R
import com.pab.batik_nusantara.data.models.UserEntity

@Database(entities = [BatikEntity::class, UserEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun batikDao(): BatikDao
    abstract fun userDao(): UserDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "batik_db"
                )
                    .addCallback(DatabaseCallback(context))
                    .build().also { INSTANCE = it }
            }

        private class DatabaseCallback(private val context: Context) : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                CoroutineScope(Dispatchers.IO).launch {
                    val dao = getInstance(context).batikDao()
                    populateDatabase(dao)
                }
            }

            suspend fun populateDatabase(dao: BatikDao) {
                val listBatik = listOf(
                    BatikEntity(
                        nama = "Batik Parang Rusak",
                        asal = "Solo",
                        filosofi = "Melambangkan kesinambungan, perjuangan tanpa henti, dan jalinan yang tidak pernah putus.",
                        imgResource = R.drawable.parang
                    ),
                    BatikEntity(
                        nama = "Batik Megamendung",
                        asal = "Cirebon",
                        filosofi = "Bentuk awan melambangkan dunia atas yang luas, kebebasan, serta sifat yang tenang dan sabar.",
                        imgResource = R.drawable.megamendung
                    ),
                    BatikEntity(
                        nama = "Batik Sekar Jagad",
                        asal = "Solo",
                        filosofi = "Memiliki arti 'Bunga Dunia', melambangkan keragaman budaya Indonesia dan dunia yang indah.",
                        imgResource = R.drawable.sekar_jagad
                    ),
                    BatikEntity(
                        nama = "Batik Tujuh Rupa",
                        asal = "Pekalongan",
                        filosofi = "Menampilkan nuansa alam (hewan/tumbuhan) yang dipengaruhi budaya China; melambangkan kelembutan.",
                        imgResource = R.drawable.tujuh_rupa
                    ),
                    BatikEntity(
                        nama = "Batik Sido Luhur",
                        asal = "Solo",
                        filosofi = "Biasa digunakan pengantin; bermakna harapan agar pemakainya mencapai kedudukan tinggi dan berbudi luhur.",
                        imgResource = R.drawable.sido_luhur
                    ),
                    BatikEntity(
                        nama = "Batik Kawung",
                        asal = "Yogyakarta",
                        filosofi = "Motif berupa bulatan seperti buah aren; melambangkan keadilan, keperkasaan, dan pengendalian diri.",
                        imgResource = R.drawable.kawung
                    ),
                    BatikEntity(
                        nama = "Batik Pring Sedapur",
                        asal = "Magetan",
                        filosofi = "Motif bambu yang melambangkan kerukunan, ketenteraman hidup, dan persatuan dalam keluarga.",
                        imgResource = R.drawable.pringsedapur
                    ),
                    BatikEntity(
                        nama = "Batik Sido Mulyo",
                        asal = "Solo",
                        filosofi = "Melambangkan kemuliaan dan kemakmuran bagi pemakainya dalam menjalani kehidupan.",
                        imgResource = R.drawable.sidomulyo
                    ),
                    BatikEntity(
                        nama = "Batik Simbut",
                        asal = "Banten",
                        filosofi = "Motif berbentuk daun talas yang sederhana; mencerminkan kedekatan masyarakat dengan alam (suku Baduy).",
                        imgResource = R.drawable.simbut
                    ),
                    BatikEntity(
                        nama = "Batik Gentongan",
                        asal = "Madura",
                        filosofi = "Menggunakan teknik pewarnaan di dalam gentong; melambangkan kebebasan ekspresi dan warna yang berani.",
                        imgResource = R.drawable.gentongan
                    ),
                )
                dao.insertAll(listBatik)
            }
        }
    }
}