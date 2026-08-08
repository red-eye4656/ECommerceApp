package com.example.ecommerceapp.ui.product

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.example.ecommerceapp.viewmodel.ProductViewModel

@Composable
fun ProductListScreen(
    navController: NavHostController,
    viewModel: ProductViewModel = hiltViewModel()
) {

    val products by viewModel.products.collectAsState()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        item {

            Text(
                text = "Products",
                style = MaterialTheme.typography.headlineMedium
            )
        }

        items(
            items = products,
            key = { product -> product.id }
        ) { product ->

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {

                        navController.navigate(
                            "productDetail/${product.id}"
                        )
                    }
            ) {

                Column(
                    modifier = Modifier.padding(12.dp)
                ) {

                    if (product.imageUrls.isNotEmpty()) {

                        AsyncImage(
                            model = product.imageUrls.first(),
                            contentDescription = product.title,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    Text(
                        text = product.title,
                        style = MaterialTheme.typography.titleLarge
                    )

                    Text(
                        text = product.description,
                        maxLines = 2
                    )

                    Text(
                        text = "₹${product.price}",
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }
        }
    }
}