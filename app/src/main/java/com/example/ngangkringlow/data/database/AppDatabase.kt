package com.example.ngangkringlow.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.ngangkringlow.data.dao.MenuDao
import com.example.ngangkringlow.data.dao.UserDao
import com.example.ngangkringlow.data.entity.MenuEntity
import com.example.ngangkringlow.data.entity.UserEntity

@Database(
    entities = [MenuEntity::class, UserEntity::class],
    version = 2
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun menuDao(): MenuDao
    abstract fun userDao(): UserDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "ngangkringlow_db"
                )
                    .allowMainThreadQueries() // ⬅️ INI KUNCINYA
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
