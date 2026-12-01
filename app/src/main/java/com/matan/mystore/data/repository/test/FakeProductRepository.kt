package com.matan.mystore.data.repository.test

import com.matan.mystore.domain.model.Product
import com.matan.mystore.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map

class FakeProductRepository : ProductRepository {
    private val products = MutableStateFlow(sampleProducts)

    override fun getProducts(): Flow<List<Product>> = products

    override fun getProductsByCategory(categoryId: Long): Flow<List<Product>> {
        return products.map { productList ->
            productList.filter { it.categoryId == categoryId }
        }
    }

    override suspend fun getProductById(productId: Long): Product? {
        return products.value.find { it.id == productId }
    }

    override fun searchProducts(query: String): Flow<List<Product>> {
        return products.map { productList ->
            if (query.isBlank()) {
                productList
            } else {
                productList.filter { product ->
                    product.name.contains(query, ignoreCase = true) ||
                            product.description.contains(query, ignoreCase = true) ||
                            product.tags?.any { it.contains(query, ignoreCase = true) } == true
                }
            }
        }
    }

    override fun getFeaturedProducts(): Flow<List<Product>> {
        return products.map { productList ->
            productList.filter { product ->
                product.rating >= 4.5 && product.isAvailable
            }
        }
    }

    companion object {
        val sampleProducts = listOf(
            Product(
                id = 1,
                categoryId = 1,
                name = "Wireless Noise-Canceling Headphones",
                description = "High-fidelity audio with active noise cancellation and up to 30 hours of battery life.",
                price = "199.99".toBigDecimal(),
                originalPrice = "249.99".toBigDecimal(),
                rating = 4.8,
                reviewCount = 128,
                tags = listOf("audio", "wireless", "headphones", "featured")
            ),
            Product(
                id = 2,
                categoryId = 1,
                name = "Smart Fitness Watch",
                description = "Tracks heart rate, sleep quality, daily steps, and workout sessions with built-in GPS.",
                price = "149.50".toBigDecimal(),
                rating = 4.6,
                reviewCount = 94,
                tags = listOf("wearable", "fitness", "smartwatch")
            ),
            Product(
                id = 3,
                categoryId = 1,
                name = "Ultra-Thin Portable Charger 20000mAh",
                description = "Fast charging power bank with dual USB ports and Type-C power delivery.",
                price = "39.99".toBigDecimal(),
                originalPrice = "49.99".toBigDecimal(),
                rating = 4.4,
                reviewCount = 67,
                tags = listOf("accessories", "charger", "powerbank")
            ),
            Product(
                id = 4,
                categoryId = 2,
                name = "Organic Cotton Classic T-Shirt",
                description = "Soft, breathable premium organic cotton crewneck t-shirt available in multiple colors.",
                price = "24.99".toBigDecimal(),
                rating = 4.5,
                reviewCount = 52,
                tags = listOf("apparel", "tshirt", "cotton")
            ),
            Product(
                id = 5,
                categoryId = 2,
                name = "Lightweight Running Sneakers",
                description = "Cushioned, ergonomic running shoes designed for maximum comfort and responsiveness.",
                price = "89.95".toBigDecimal(),
                originalPrice = "110.00".toBigDecimal(),
                rating = 4.7,
                reviewCount = 210,
                tags = listOf("footwear", "shoes", "running")
            ),
            Product(
                id = 6,
                categoryId = 3,
                name = "Automatic Espresso & Coffee Machine",
                description = "Brew barista-quality espresso, cappuccino, and latte with one-touch controls.",
                price = "299.00".toBigDecimal(),
                originalPrice = "349.99".toBigDecimal(),
                rating = 4.9,
                reviewCount = 85,
                tags = listOf("appliance", "coffee", "kitchen")
            ),
            Product(
                id = 7,
                categoryId = 3,
                name = "Ergonomic Desk Chair",
                description = "Mesh back office chair with adjustable lumbar support and height control.",
                price = "175.00".toBigDecimal(),
                rating = 4.3,
                reviewCount = 41,
                tags = listOf("furniture", "office", "chair")
            ),
            Product(
                id = 8,
                categoryId = 4,
                name = "Hydrating Facial Serum with Hyaluronic Acid",
                description = "Nourishing daily skin serum for intense hydration and youthful glow.",
                price = "28.50".toBigDecimal(),
                rating = 4.6,
                reviewCount = 76,
                tags = listOf("skincare", "serum", "beauty")
            ),
            Product(
                id = 9,
                categoryId = 5,
                name = "Non-Slip Yoga Mat with Carrying Strap",
                description = "Eco-friendly 6mm extra thick yoga mat providing superior cushioning and grip.",
                price = "32.00".toBigDecimal(),
                rating = 4.8,
                reviewCount = 115,
                tags = listOf("fitness", "yoga", "mat")
            ),
            Product(
                id = 10,
                categoryId = 6,
                name = "Modern Android Architecture Guide",
                description = "Comprehensive guide to building scalable, maintainable Android apps with Jetpack Compose.",
                price = "45.00".toBigDecimal(),
                rating = 4.9,
                reviewCount = 38,
                tags = listOf("books", "android", "programming")
            )
        )
    }
}
