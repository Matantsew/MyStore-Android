package com.matan.mystore.ui.category

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.matan.mystore.data.repository.CategoryRepositoryImpl
import com.matan.mystore.data.repository.test.FakeCategoryRepository
import com.matan.mystore.domain.model.Category
import com.matan.mystore.domain.repository.CategoryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

sealed interface CategoryUiState {
    data object Loading : CategoryUiState
    data class Success(val categories: List<Category>) : CategoryUiState
    data class Error(val message: String) : CategoryUiState
}

class CategoryListViewModel(
    private val categoryRepository: CategoryRepository = CategoryRepositoryImpl()
) : ViewModel() {

    private val _uiState = MutableStateFlow<CategoryUiState>(CategoryUiState.Loading)
    val uiState: StateFlow<CategoryUiState> = _uiState.asStateFlow()

    init {
        loadCategories()
    }

    fun loadCategories() {
        viewModelScope.launch {
            _uiState.value = CategoryUiState.Loading
            categoryRepository.getCategories()
                .catch { e ->
                    _uiState.value = CategoryUiState.Error(e.message ?: "Failed to load categories")
                }
                .collect { categories ->
                    _uiState.value = CategoryUiState.Success(categories)
                }
        }
    }

    class Factory(
        private val categoryRepository: CategoryRepository = CategoryRepositoryImpl()
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return CategoryListViewModel(categoryRepository) as T
        }
    }
}
