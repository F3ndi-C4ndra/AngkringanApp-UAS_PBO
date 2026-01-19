package com.example.ngangkringlow.data.dao

import androidx.room.*
import com.example.ngangkringlow.data.entity.MenuEntity

@Dao
interface MenuDao {

    @Query("SELECT * FROM menu ORDER BY nama ASC")
    fun getAllMenu(): List<MenuEntity>

    @Query("SELECT * FROM menu WHERE id = :id LIMIT 1")
    fun getMenuById(id: Int): MenuEntity?   // ⬅️ HARUS nullable

    @Insert
    fun insert(menu: MenuEntity)

    @Update
    fun update(menu: MenuEntity)

    @Delete
    fun delete(menu: MenuEntity)
}
