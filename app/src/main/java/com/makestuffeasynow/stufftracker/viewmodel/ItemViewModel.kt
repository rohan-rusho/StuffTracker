package com.makestuffeasynow.stufftracker.viewmodel

import android.app.Application
import androidx.lifecycle.*
import com.makestuffeasynow.stufftracker.data.AppDatabase
import com.makestuffeasynow.stufftracker.data.Item
import com.makestuffeasynow.stufftracker.data.ItemRepository
import kotlinx.coroutines.launch

class ItemViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: ItemRepository
    val allItems: LiveData<List<Item>>
    val favouriteItems: LiveData<List<Item>>

    private val searchQuery = MutableLiveData<String>()
    val searchedItems: LiveData<List<Item>> = searchQuery.switchMap { query ->
        repository.search(query)
    }

    init {
        val itemDao = AppDatabase.getDatabase(application).itemDao()
        repository = ItemRepository(itemDao)
        allItems = repository.allItems
        favouriteItems = repository.favouriteItems
    }

    fun insert(item: Item) = viewModelScope.launch {
        repository.insert(item)
    }

    fun addDummyData() = viewModelScope.launch {
        val dummyItems = listOf(
            Item(name = "Keys", location = "Drawer", category = "Essentials", note = "Daily use", updatedAt = System.currentTimeMillis()),
            Item(name = "Passport", location = "Safe", category = "Documents", note = "Renew in 2026", updatedAt = System.currentTimeMillis()),
            Item(name = "Hammer", location = "Garage", category = "Tools", note = "Red handle", updatedAt = System.currentTimeMillis()),
            Item(name = "Winter Coat", location = "Closet", category = "Clothing", note = "Dry clean only", updatedAt = System.currentTimeMillis()),
            Item(name = "Kindle", location = "Nightstand", category = "Electronics", note = "Check battery", updatedAt = System.currentTimeMillis()),
            Item(name = "Yoga Mat", location = "Gym bag", category = "Sports", note = "Blue color", updatedAt = System.currentTimeMillis()),
            Item(name = "Umbrella", location = "Car", category = "Essentials", note = "Large black", updatedAt = System.currentTimeMillis()),
            Item(name = "Vitamins", location = "Kitchen", category = "Health", note = "Take morning", updatedAt = System.currentTimeMillis()),
            Item(name = "Sunglasses", location = "Hallway", category = "Essentials", note = "Ray-Ban", updatedAt = System.currentTimeMillis()),
            Item(name = "Backup Drive", location = "Office", category = "Electronics", note = "1TB SSD", updatedAt = System.currentTimeMillis()),
            Item(name = "Drill", location = "Garage", category = "Tools", note = "Cordless", updatedAt = System.currentTimeMillis()),
            Item(name = "Car Title", location = "Safe", category = "Documents", note = "Original", updatedAt = System.currentTimeMillis()),
            Item(name = "Headphones", location = "Desk", category = "Electronics", note = "Noise cancelling", updatedAt = System.currentTimeMillis()),
            Item(name = "Backpack", location = "Closet", category = "Personal", note = "Travel size", updatedAt = System.currentTimeMillis()),
            Item(name = "Water Bottle", location = "Kitchen", category = "Sports", note = "Insulated", updatedAt = System.currentTimeMillis()),
            Item(name = "Toolbox", location = "Basement", category = "Tools", note = "Metal", updatedAt = System.currentTimeMillis()),
            Item(name = "Birth Certificate", location = "Safe", category = "Documents", note = "Folder A", updatedAt = System.currentTimeMillis()),
            Item(name = "Running Shoes", location = "Entryway", category = "Sports", note = "Nike", updatedAt = System.currentTimeMillis()),
            Item(name = "External Battery", location = "Backpack", category = "Electronics", note = "20000mAh", updatedAt = System.currentTimeMillis()),
            Item(name = "Flashlight", location = "Drawer", category = "Tools", note = "LED", updatedAt = System.currentTimeMillis())
        )
        repository.insertAll(dummyItems)
    }

    fun update(item: Item) = viewModelScope.launch {
        repository.update(item)
    }

    fun delete(item: Item) = viewModelScope.launch {
        repository.delete(item)
    }

    fun deleteAll() = viewModelScope.launch {
        repository.deleteAll()
    }

    fun getItemById(id: Int): LiveData<Item> {
        return repository.getItemById(id)
    }

    fun setSearchQuery(query: String) {
        searchQuery.value = query
    }
}
