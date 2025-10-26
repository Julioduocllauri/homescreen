package com.evalenzuela.diseno.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class Product(
    val id: Int,
    val name: String,
    val price: Int,
    val imageUrl: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen() {
    var searchText by remember { mutableStateOf("") }

    val products = listOf(
        Product(1, "Polera Oversize Blanca", 14990, "https://via.placeholder.com/300x400.png?text=Polera"),
        Product(2, "Pantalón Cargo Negro", 24990, "https://via.placeholder.com/300x400.png?text=Pantalon"),
        Product(3, "Chaqueta Jeans", 29990, "https://via.placeholder.com/300x400.png?text=Chaqueta"),
        Product(4, "Zapatillas Urbanas", 39990, "https://via.placeholder.com/300x400.png?text=Zapatillas")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("MiTienda") },
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(Color(0xFFF5F5F5))
        ) {
            // Categorías
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                listOf("Hombre", "Mujer", "Accesorios").forEach { category ->
                    Text(
                        text = category,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .clickable { /* TODO: Filtrar productos */ }
                            .padding(8.dp)
                    )
                }
            }

            // Grid de productos
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(8.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(products) { product ->
                    ProductCard(product)
                }
            }
        }
    }
}

@Composable
fun ProductCard(product: Product) {
    Card(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(8.dp))
            Text(product.name, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text("$${product.price}", color = Color(0xFF4CAF50), fontSize = 14.sp)
            Spacer(Modifier.height(4.dp))
            Button(
                onClick = { /* TODO: agregar al carrito */ },
                modifier = Modifier.padding(8.dp)
            ) {
                Text("Agregar")
            }
        }
    }
}
