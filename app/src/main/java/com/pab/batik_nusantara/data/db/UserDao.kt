package com.pab.batik_nusantara.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.pab.batik_nusantara.data.models.UserEntity

@Dao
interface UserDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addUser(user: UserEntity): Long

    @Query("UPDATE users SET password = :newPass WHERE id = :userId")
    suspend fun updatePass(newPass: String, userId: Int): Int

    @Query("UPDATE users SET fullname = :username, email = :email WHERE id = :userId")
    suspend fun updateUser(username: String, email: String, userId: Int): Int

    @Query("SELECT * FROM users WHERE email = :findEmail LIMIT 1")
    suspend fun getUserByEmail(findEmail: String): UserEntity?

    @Query("UPDATE users SET imagePath = :path WHERE id = :userId")
    suspend fun updateProfileImage(path: String, userId: Int): Int

    @Query("SELECT * FROM users WHERE id = :userId")
    suspend fun getUserById(userId: Int): UserEntity?

}