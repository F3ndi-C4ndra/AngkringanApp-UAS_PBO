package com.example.ngangkringlow.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.ngangkringlow.data.entity.UserEntity

@Dao
interface UserDao {

    // REGISTER
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun register(user: UserEntity)

    // LOGIN
    @Query("""
        SELECT * FROM users 
        WHERE username = :username 
        AND password = :password
        LIMIT 1
    """)
    suspend fun login(username: String, password: String): UserEntity?

    // CEK USERNAME (optional, biar gak dobel)
    @Query("SELECT COUNT(*) FROM users WHERE username = :username")
    suspend fun countUsername(username: String): Int
}
