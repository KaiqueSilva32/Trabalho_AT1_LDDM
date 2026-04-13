package com.example

import com.example.models.Product

class ProductRepository {

    private val products = mutableListOf<Product>()
    private var id = 1

    fun getAll() = products

    fun getById(id: Int) = products.find { it.id == id }

    fun create(product: Product): Product {
        val newProduct = product.copy(id = id++)
        products.add(newProduct)
        return newProduct
    }

    fun update(id: Int, product: Product): Product? {
        val index = products.indexOfFirst { it.id == id }
        if (index == -1) return null

        val updated = product.copy(id = id)
        products[index] = updated
        return updated
    }

    fun delete(id: Int) = products.removeIf { it.id == id }
}