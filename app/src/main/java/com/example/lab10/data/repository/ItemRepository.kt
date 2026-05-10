package com.example.lab10.data.repository

import com.example.lab10.data.local.Item
import com.example.lab10.data.local.ItemDao
import com.example.lab10.data.remote.FirebaseRepository
import kotlinx.coroutines.flow.Flow

class ItemRepository(
    private val dao: ItemDao,
    private val firebase: FirebaseRepository
) {

    fun getAllItemsStream(): Flow<List<Item>> = dao.getAllItems()

    fun getItemStream(id: Int): Flow<Item?> = dao.getItem(id)

    suspend fun insertItem(item: Item) {
        dao.insert(item)
        firebase.addItem(item)
    }

    suspend fun deleteItem(item: Item) {
        dao.delete(item)
        firebase.deleteItem(item)
    }

    suspend fun updateItem(item: Item) {
        dao.update(item)
        firebase.addItem(item) // Firestore .set() sẽ cập nhật nếu document đã tồn tại
    }
}
