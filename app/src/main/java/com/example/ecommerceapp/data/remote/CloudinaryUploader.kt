package com.example.ecommerceapp.data.remote

import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.asRequestBody
import org.json.JSONObject
import java.io.File

object CloudinaryUploader {

    private const val CLOUD_NAME = "tywnkqqp"
    private const val UPLOAD_PRESET = "ecommerce_products"

    private val client = OkHttpClient()

    suspend fun uploadImage(file: File): String {

        val requestBody = file.asRequestBody(
            "image/*".toMediaType()
        )

        val multipartBody = MultipartBody.Builder()
            .setType(MultipartBody.FORM)
            .addFormDataPart(
                "file",
                file.name,
                requestBody
            )
            .addFormDataPart(
                "upload_preset",
                UPLOAD_PRESET
            )
            .build()

        val request = Request.Builder()
            .url(
                "https://api.cloudinary.com/v1_1/$CLOUD_NAME/image/upload"
            )
            .post(multipartBody)
            .build()

        client.newCall(request).execute().use { response ->

            if (!response.isSuccessful) {
                throw Exception(
                    "Cloudinary upload failed: ${response.code}"
                )
            }

            val responseBody =
                response.body?.string()
                    ?: throw Exception("Empty Cloudinary response")

            return JSONObject(responseBody)
                .getString("secure_url")
        }
    }
}
