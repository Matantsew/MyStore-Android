package com.matan.mystore.ui.product

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.matan.mystore.data.repository.test.FakeProductRepository
import com.matan.mystore.domain.model.Product
import com.matan.mystore.domain.repository.ProductRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

sealed interface ProductUiState {
    data object Loading : ProductUiState
    data class Success(val products: List<Product>) : ProductUiState
    data class Error(val message: String) : ProductUiState
}

class ProductListViewModel(
    private val productRepository: ProductRepository = FakeProductRepository(),
    initialCategoryId: Int? = null
) : ViewModel() {

    private val _uiState = MutableStateFlow<ProductUiState>(ProductUiState.Loading)
    val uiState: StateFlow<ProductUiState> = _uiState.asStateFlow()

    private val _selectedCategoryId = MutableStateFlow<Int?>(initialCategoryId)
    val selectedCategoryId: StateFlow<Int?> = _selectedCategoryId.asStateFlow()

    init {
        loadProducts(initialCategoryId)
    }

    fun loadProducts(categoryId: Int? = _selectedCategoryId.value) {
        _selectedCategoryId.value = categoryId
        viewModelScope.launch {
            _uiState.value = ProductUiState.Loading
            val productsFlow = if (categoryId == null) {
                productRepository.getProducts()
            } else {
                productRepository.getProductsByCategory(categoryId)
            }

            productsFlow
                .catch { e ->
                    _uiState.value = ProductUiState.Error(e.message ?: "Failed to load products")
                }
                .collect { products ->
                    _uiState.value = ProductUiState.Success(products)
                }
        }
    }

    class Factory(
        private val productRepository: ProductRepository = FakeProductRepository(),
        private val categoryId: Int? = null
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return ProductListViewModel(productRepository, categoryId) as T
        }
    }
}
