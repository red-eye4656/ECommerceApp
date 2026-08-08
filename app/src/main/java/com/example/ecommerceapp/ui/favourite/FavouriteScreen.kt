package com.example.ecommerceapp.ui.favorite

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.ecommerceapp.data.local.FavoriteProduct
import com.example.ecommerceapp.viewmodel.FavoriteViewModel

@Composable
fun FavouriteScreen(
    viewModel: FavoriteViewModel = hiltViewModel()
) {
    val favorites by viewModel.favorites.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Favorites",
            style = MaterialTheme.typography.headlineMedium
        )

        if (favorites.isEmpty()) {

            Text(
                text = "No favorite products yet.",
                modifier = Modifier.padding(top = 20.dp)
            )

        } else {

            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                items(
                    items = favorites,
                    key = { product -> product.id }
                ) { product ->

                    FavoriteItem(
                        product = product,
                        onRemove = {
                            viewModel.removeFavorite(product)
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun FavoriteItem(
    product: FavoriteProduct,
    onRemove: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = product.title,
                style = MaterialTheme.typography.titleLarge
            )

            Text(
                text = product.description,
                modifier = Modifier.padding(top = 6.dp)
            )

            Text(
                text = "₹${product.price}",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(top = 6.dp)
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 10.dp)
            ) {

                Button(
                    onClick = onRemove
                ) {
                    Text("Remove")
                }
            }
        }
    }
}
