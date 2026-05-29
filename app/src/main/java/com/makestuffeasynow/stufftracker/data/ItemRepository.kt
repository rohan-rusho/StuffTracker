package com.makestuffeasynow.stufftracker.data

import androidx.lifecycle.LiveData

class ItemRepository(private val itemDao: ItemDao) {
    val allItems: LiveData<List<Item>> = itemDao.getAllItems()
    val favouriteItems: LiveData<List<Item>> = itemDao.getFavourites()

    fun getItemById(id: Int): LiveData<Item> = itemDao.getItemById(id)

    suspend fun insert(item: Item) = itemDao.insertItem(item)
    suspend fun insertAll(items: List<Item>) = itemDao.insertItems(items)
    suspend fun update(item: Item) = itemDao.updateItem(item)
    suspend fun delete(item: Item) = itemDao.deleteItem(item)
    suspend fun deleteAll() = itemDao.deleteAllItems()
    fun search(query: String) = itemDao.searchItems("%$query%")
}
