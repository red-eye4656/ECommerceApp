package com.example.ecommerceapp.data.repository

import com.example.ecommerceapp.data.model.Product
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProductRepository @Inject constructor(
    private val firestore: FirebaseFirestore,
    private val auth: FirebaseAuth
) {

    private val productsCollection = firestore.collection("products")

    suspend fun getProducts(): List<Product> {
        return productsCollection
            .get()
            .await()
            .documents
            .mapNotNull { document ->
                document.toObject(Product::class.java)?.copy(
                    id = document.id
                )
            }
    }

    suspend fun getProductById(id: String): Product? {
        val document = productsCollection
            .document(id)
            .get()
            .await()

        return if (document.exists()) {
            document.toObject(Product::class.java)?.copy(
                id = document.id
            )
        } else {
            null
        }
    }

    suspend fun addProduct(product: Product) {
        val currentUser = auth.currentUser

        val finalProduct = product.copy(
            uploaderId = currentUser?.uid ?: "",
            uploaderName = currentUser?.displayName ?: "Unknown User",
            uploaderEmail = currentUser?.email ?: ""
        )

        productsCollection
            .document(finalProduct.id)
            .set(finalProduct)
            .await()
    }

    suspend fun deleteProduct(id: String) {
        productsCollection
            .document(id)
            .delete()
            .await()
    }
}