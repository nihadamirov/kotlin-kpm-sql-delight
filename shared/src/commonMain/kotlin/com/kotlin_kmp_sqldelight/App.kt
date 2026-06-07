package com.kotlin_kmp_sqldelight

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

@Composable
fun App(
    databaseDriverFactory: DatabaseDriverFactory,
) {
    MaterialTheme {

        val dbHelper = remember { DbHelper(databaseDriverFactory) }
        val productsDao = remember { ProductsDaoImpl(dbHelper) }

        val products = remember { mutableStateListOf<Product>() }
        val scope = rememberCoroutineScope()

        LaunchedEffect(Unit) {
            products.clear()
            products.addAll(productsDao.getAllProducts())
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.primaryContainer)
                .safeContentPadding(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Button(
                onClick = {
                    scope.launch {
                        productsDao.insertProduct("test", 1.0)

                        products.clear()
                        products.addAll(productsDao.getAllProducts())
                    }
                }
            ) {
                Text("Insert product")
            }

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(
                modifier = Modifier.fillMaxSize()
            ) {
                items(products, key = { it.id ?: 0 }) { product ->

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Text("${product.name} - ${product.price}")

                        Button(
                            onClick = {
                                scope.launch {
                                    product.id?.let { id ->
                                        productsDao.deleteProductById(id)
                                    }

                                    products.clear()
                                    products.addAll(productsDao.getAllProducts())
                                }
                            }
                        ) {
                            Text("Delete")
                        }
                    }
                }
            }
        }
    }
}