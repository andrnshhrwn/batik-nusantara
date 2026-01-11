package com.pab.batik_nusantara.viewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pab.batik_nusantara.auth.SessionManager
import com.pab.batik_nusantara.data.UserRepository
import com.pab.batik_nusantara.data.models.UserEntity
import kotlinx.coroutines.launch

class UserViewModel(
    private val repository: UserRepository,
    private val sessionManager: SessionManager
) : ViewModel() {

    private val _navigationEvent = MutableLiveData<Int?>()
    val navigationEvent: LiveData<Int?> = _navigationEvent

    val loginStatus = MutableLiveData<String>()
    val registStatus = MutableLiveData<String>()
    val checkEmailStatus = MutableLiveData<String>()
    val resetStatus = MutableLiveData<String>()
    val updateStatus = MutableLiveData<String>()

    fun login(email: String, password: String) {
        viewModelScope.launch {
            val user = repository.getUserByEmail(email)

            when {
                user == null -> {
                    loginStatus.value = "Email tidak terdaftar"
                }

                user.password != password -> {
                    loginStatus.value = "Password salah"
                }

                else -> {
                    sessionManager.saveSession(user)
                    loginStatus.value = "Berhasil"
                }
            }
        }
    }

    fun register(fullname: String, email: String, password: String) {
        viewModelScope.launch {

            fun dataUser(): UserEntity {
                return UserEntity(
                    fullname = fullname,
                    email = email,
                    password = password
                )
            }

            val user = repository.addUser(dataUser())

            when {
                user == -1L -> {
                    registStatus.value = "Registrasi Tidak Berhasil"
                }

                else -> {
                    registStatus.value = "Registrasi Berhasil"
                }
            }

        }
    }

    fun forget(email: String) {
        viewModelScope.launch {
            val user = repository.getUserByEmail(email)
            when (user) {
                null -> {
                    checkEmailStatus.value = "Email Tidak Ditemukan"
                }

                else -> {
                    _navigationEvent.value = user.id
                }
            }
        }
    }

    fun reset(newPass: String, userId: Int) {
        viewModelScope.launch {
            val user = repository.updatePass(newPass, userId)
            when {
                user > 0 -> {
                    resetStatus.value = "Password berhasil diganti"
                }

                else -> {
                    resetStatus.value = "Password gagal diganti"
                }
            }
        }
    }

    fun updateUser(fullname: String, email: String, userId: Int, imagePath: String?) {
        viewModelScope.launch {
            repository.updateUser(fullname, email, userId)

            imagePath?.let {
                repository.updateProfileImage(it, userId)
            }

            val userData: UserEntity? = repository.getUserById(userId)

            if (userData != null) {
                sessionManager.updateUser(userData)
                updateStatus.value = "Data User Berhasil Diganti"
            } else {
                updateStatus.value = "Data User Gagal Di Update"
            }
        }
    }

    fun onNavigated() {
        _navigationEvent.value = null
    }

}