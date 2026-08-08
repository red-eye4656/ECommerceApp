
package com.example.ecommerceapp.data.repository

import android.content.Context
import android.net.Uri
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.asRequestBody
import org.json.JSONObject
import java.io.File

class CloudinaryRepository {

    private val client = OkHttpClient()

    private val cloudName = "tywnkqqp"

    private val uploadPreset = "ecommerce_products"

    suspend fun uploadImage(
        context: Context,
        uri: Uri
    ): String = withContext(Dispatchers.IO) {

        val inputStream =
            context.contentResolver.openInputStream(uri)
                ?: throw Exception("Unable to open selected image")

        val tempFile = File.createTempFile(
            "cloudinary_upload_",
            ".jpg",
            context.cacheDir
        )

        inputStream.use { input ->
            tempFile.outputStream().use { output ->
                input.copyTo(output)
            }
        }

        val requestBody =
            tempFile.asRequestBody(
                "image/*".toMediaType()
            )

        val multipartBody =
            MultipartBody.Builder()
                .setType(MultipartBody.FORM)
                .addFormDataPart(
                    "file",
                    tempFile.name,
                    requestBody
                )
                .addFormDataPart(
                    "upload_preset",
                    uploadPreset
                )
                .build()

        val request =
            Request.Builder()
                .url(
                    "https://api.cloudinary.com/v1_1/$cloudName/image/upload"
                )
                .post(multipartBody)
                .build()

        client.newCall(request).execute().use { response ->

            val responseBody =
                response.body?.string()
                    ?: throw Exception("Empty Cloudinary response")

            if (!response.isSuccessful) {
                throw Exception(
                    "Cloudinary upload failed: $responseBody"
                )
            }

            val json = JSONObject(responseBody)

            val secureUrl =
                json.optString("secure_url")

            if (secureUrl.isBlank()) {
                throw Exception(
                    "Cloudinary did not return image URL"
                )
            }

            tempFile.delete()

            secureUrl
        }
    }
}


