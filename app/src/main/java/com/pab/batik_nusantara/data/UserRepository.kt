package com.pab.batik_nusantara.data

import com.pab.batik_nusantara.data.db.UserDao
import com.pab.batik_nusantara.data.models.UserEntity

class UserRepository(private val userDao: UserDao) {

    suspend fun getUserByEmail(email: String): UserEntity? {
        return userDao.getUserByEmail(email)
    }

    suspend fun addUser(user: UserEntity): Long {
        return userDao.addUser(user)
    }

    suspend fun updatePass(newPass: String, userId: Int): Int {
        return userDao.updatePass(newPass, userId)
    }

    suspend fun updateUser(fullname: String, email: String, userId: Int): Int {
        return userDao.updateUser(fullname, email, userId)
    }

    suspend fun updateProfileImage(path: String, userId: Int): Int {
        return userDao.updateProfileImage(path, userId)
    }

    suspend fun getUserById(userId: Int): UserEntity? {
        return userDao.getUserById(userId)
    }

}