package com.example.ecommerceapp.ui.product

import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.example.ecommerceapp.data.repository.CloudinaryRepository
import com.example.ecommerceapp.viewmodel.ProductViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Composable
fun UploadProductScreen(
    navController: NavHostController,
    viewModel: ProductViewModel = hiltViewModel()
) {
    val context = LocalContext.current

    var title by remember {
        mutableStateOf("")
    }

    var description by remember {
        mutableStateOf("")
    }

    var price by remember {
        mutableStateOf("")
    }

    var selectedImages by remember {
        mutableStateOf<List<Uri>>(emptyList())
    }

    var uploading by remember {
        mutableStateOf(false)
    }

    val cloudinaryRepository = remember {
        CloudinaryRepository()
    }

    val galleryLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.GetMultipleContents()
        ) { uris ->

            if (uris.isNotEmpty()) {
                selectedImages = uris.take(3)
            }
        }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        item {

            Text(
                text = "Upload Product",
                style = MaterialTheme.typography.headlineMedium
            )
        }

        item {

            OutlinedTextField(
                value = title,
                onValueChange = {
                    title = it
                },
                label = {
                    Text("Product Name")
                },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
        }

        item {

            OutlinedTextField(
                value = description,
                onValueChange = {
                    description = it
                },
                label = {
                    Text("Description")
                },
                modifier = Modifier.fillMaxWidth()
            )
        }

        item {

            OutlinedTextField(
                value = price,
                onValueChange = {
                    price = it
                },
                label = {
                    Text("Price")
                },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
        }

        item {

            Button(
                onClick = {
                    galleryLauncher.launch("image/*")
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Select Product Images")
            }
        }

        item {

            Text(
                text = "Selected images: ${selectedImages.size}/3"
            )
        }

        items(selectedImages.size) { index ->

            AsyncImage(
                model = selectedImages[index],
                contentDescription = "Selected product image",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
            )
        }

        item {

            Spacer(
                modifier = Modifier.height(10.dp)
            )

            Button(
                enabled =
                    !uploading &&
                            title.isNotBlank() &&
                            description.isNotBlank() &&
                            price.isNotBlank() &&
                            selectedImages.size == 3,

                onClick = {

                    uploading = true

                    CoroutineScope(Dispatchers.Main).launch {

                        try {

                            val imageUrls =
                                selectedImages.map { uri ->

                                    cloudinaryRepository.uploadImage(
                                        context = context,
                                        uri = uri
                                    )
                                }

                            viewModel.uploadProduct(
                                title = title,
                                description = description,
                                price = price,
                                imageUrls = imageUrls,

                                onComplete = {

                                    uploading = false

                                    Toast.makeText(
                                        context,
                                        "Product uploaded successfully",
                                        Toast.LENGTH_SHORT
                                    ).show()

                                    navController.navigate("products") {
                                        popUpTo("upload") {
                                            inclusive = true
                                        }
                                    }
                                },

                                onError = { message ->

                                    uploading = false

                                    Toast.makeText(
                                        context,
                                        message,
                                        Toast.LENGTH_LONG
                                    ).show()
                                }
                            )

                        } catch (e: Exception) {

                            uploading = false

                            Toast.makeText(
                                context,
                                e.message
                                    ?: "Image upload failed",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    }
                },

                modifier = Modifier.fillMaxWidth()
            ) {

                Text(
                    text = if (uploading) {
                        "Uploading..."
                    } else {
                        "Upload Product"
                    }
                )
            }
        }
    }
}