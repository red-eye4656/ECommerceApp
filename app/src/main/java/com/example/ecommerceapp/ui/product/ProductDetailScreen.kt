package com.example.ecommerceapp.ui.product

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.example.ecommerceapp.data.local.FavoriteProduct
import com.example.ecommerceapp.data.model.Product
import com.example.ecommerceapp.viewmodel.FavoriteViewModel
import com.example.ecommerceapp.viewmodel.ProductViewModel
import kotlinx.coroutines.launch

@Composable
fun ProductDetailScreen(
    navController: NavHostController,
    productId: String,
    viewModel: ProductViewModel = hiltViewModel(),
    favoriteViewModel: FavoriteViewModel = hiltViewModel()
) {

    var product by remember {
        mutableStateOf<Product?>(null)
    }

    var isFavorite by remember {
        mutableStateOf(false)
    }

    val coroutineScope = rememberCoroutineScope()

    LaunchedEffect(productId) {

        viewModel.getProductById(productId) {
            product = it
        }

        isFavorite = favoriteViewModel.isFavorite(productId)
    }

    val currentProduct = product

    if (currentProduct == null) {

        Text(
            text = "Loading...",
            modifier = Modifier.padding(20.dp)
        )

        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {

        Text(
            text = currentProduct.title,
            style = MaterialTheme.typography.headlineMedium
        )

        if (currentProduct.imageUrls.isNotEmpty()) {

            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                items(
                    items = currentProduct.imageUrls
                ) { imageUrl ->

                    Card(
                        modifier = Modifier
                            .width(280.dp)
                            .height(300.dp),
                        shape = RoundedCornerShape(12.dp)
                    ) {

                        AsyncImage(
                            model = imageUrl,
                            contentDescription = currentProduct.title,
                            modifier = Modifier
                                .fillMaxSize()
                                .clip(
                                    RoundedCornerShape(12.dp)
                                ),
                            contentScale = ContentScale.Crop
                        )
                    }
                }
            }
        }

        Text(
            text = currentProduct.description,
            style = MaterialTheme.typography.bodyLarge
        )

        Text(
            text = "₹${currentProduct.price}",
            style = MaterialTheme.typography.headlineSmall
        )

        Text(
            text = "Uploaded by: ${
                currentProduct.uploaderName.ifBlank {
                    "Unknown User"
                }
            }",
            style = MaterialTheme.typography.bodyLarge
        )

        Text(
            text = "Email: ${
                currentProduct.uploaderEmail.ifBlank {
                    "Not available"
                }
            }",
            style = MaterialTheme.typography.bodyLarge
        )

        Button(
            onClick = {

                if (!isFavorite) {

                    val favoriteProduct = FavoriteProduct(
                        id = currentProduct.id,
                        title = currentProduct.title,
                        description = currentProduct.description,
                        price = currentProduct.price,
                        imageUrl = currentProduct.imageUrls.firstOrNull()
                            ?: ""
                    )

                    favoriteViewModel.addFavorite(
                        favoriteProduct
                    )

                    isFavorite = true
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {

            Text(
                text = if (isFavorite) {
                    "Added to Favorites"
                } else {
                    "Add to Favorites"
                }
            )
        }
    }
}