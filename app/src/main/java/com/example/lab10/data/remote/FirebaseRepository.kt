package com.example.lab10.data.remote

import android.util.Log
import com.example.lab10.data.local.Item
import com.google.firebase.firestore.FirebaseFirestore
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FirebaseRepository @Inject constructor() {

    private val db = FirebaseFirestore.getInstance()
    private val itemsCollection = db.collection("items")

    fun addItem(item: Item) {
        // Tạo một Map để đảm bảo các trường được đặt tên đúng trên Firestore
        val itemData = hashMapOf(
            "name" to item.name,
            "price" to item.price,
            "quantity" to item.quantity
        )

        Log.d("FirebaseRepo", "Đang gửi dữ liệu lên Firestore...")
        
        // Sử dụng .add() để Firestore tự động tạo Document ID ngẫu nhiên
        itemsCollection.add(itemData)
            .addOnSuccessListener { documentReference ->
                Log.d("FirebaseRepo", "LƯU THÀNH CÔNG! ID mới: ${documentReference.id}")
            }
            .addOnFailureListener { e ->
                Log.e("FirebaseRepo", "LỖI KHI LƯU: ${e.message}")
            }
    }

    fun deleteItem(item: Item) {
        // Để xóa được, chúng ta cần tìm document có tên tương ứng
        // Tạm thời tập trung vào việc thêm dữ liệu thành công trước
    }
}
