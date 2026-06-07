package com.kotlin_kmp_sqldelight

interface ProductsDao {
    suspend fun insertProduct(name: String, price: Double)
    suspend fun getAllProducts(): List<Product>
    suspend fun getProductById(id: Long): Product?
    suspend fun deleteProductById(id: Long)
    suspend fun updateProduct(id: Long, name: String, price: Double)
}


class ProductsDaoImpl(
    private val dbHelper: DbHelper
) : ProductsDao {

    override suspend fun insertProduct(name: String, price: Double) {
        dbHelper.withDb<Unit> { db ->
            db.productQueries.insertProduct(name, price)
        }
    }

    override suspend fun getAllProducts(): List<Product> {
        return dbHelper.withDb<List<Product>> { db ->
            db.productQueries.selectAll().executeAsList().map {
                Product(
                    id = it.id,
                    name = it.name,
                    price = it.price
                )
            }
        }
    }

    override suspend fun getProductById(id: Long): Product? {
        return dbHelper.withDb<Product?> { db ->
            db.productQueries.selectProductById(id).executeAsOneOrNull()?.let {
                Product(
                    id = it.id,
                    name = it.name,
                    price = it.price
                )
            }
        }
    }

    override suspend fun deleteProductById(id: Long) {
        dbHelper.withDb<Unit> { db ->
            db.productQueries.deleteProductById(id)
        }
    }

    override suspend fun updateProduct(id: Long, name: String, price: Double) {
        dbHelper.withDb<Unit> { db ->
            db.productQueries.updateProductById(name, price, id)
        }
    }
}