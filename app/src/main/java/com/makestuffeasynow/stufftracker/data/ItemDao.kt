package com.makestuffeasynow.stufftracker.data

import androidx.lifecycle.LiveData
import androidx.room.*

@Dao
interface ItemDao {
    @Query("SELECT * FROM items ORDER BY updatedAt DESC")
    fun getAllItems(): LiveData<List<Item>>

    @Query("SELECT * FROM items WHERE isFavourite = 1 ORDER BY updatedAt DESC")
    fun getFavourites(): LiveData<List<Item>>

    @Query("SELECT * FROM items WHERE id = :id")
    fun getItemById(id: Int): LiveData<Item>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertItem(item: Item)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertItems(items: List<Item>)

    @Update
    suspend fun updateItem(item: Item)

    @Delete
    suspend fun deleteItem(item: Item)

    @Query("DELETE FROM items")
    suspend fun deleteAllItems()

    @Query("SELECT * FROM items WHERE name LIKE :query OR location LIKE :query ORDER BY updatedAt DESC")
    fun searchItems(query: String): LiveData<List<Item>>
}
