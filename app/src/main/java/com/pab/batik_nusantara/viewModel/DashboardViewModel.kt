package com.pab.batik_nusantara.viewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.pab.batik_nusantara.data.db.AppDatabase
import com.pab.batik_nusantara.data.models.BatikEntity
import kotlinx.coroutines.launch

class DashboardViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = AppDatabase.Companion.getInstance(application).batikDao()
    val batikData = MutableLiveData<List<BatikEntity>>()

    fun fetchData(kategori: String = "All") {
        viewModelScope.launch {
            val result = if (kategori == "All") dao.getAll() else dao.getByKategori(kategori)
            batikData.postValue(result)
        }
    }
}