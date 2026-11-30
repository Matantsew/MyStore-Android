package com.matan.mystore.ui.category

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.matan.mystore.data.repository.CategoryRepositoryImpl
import com.matan.mystore.data.repository.test.FakeCategoryRepository
import com.matan.mystore.domain.model.Category
import com.matan.mystore.domain.repository.CategoryRepository
import com.matan.mystore.ui.theme.MyStoreTheme

class CategoryListFragment(
    private val categoryRepository: CategoryRepository = CategoryRepositoryImpl(),
) : Fragment() {

    private val viewModel: CategoryListViewModel by viewModels {
        CategoryListViewModel.Factory(categoryRepository)
    }

    var onCategorySelectedListener: ((Category) -> Unit)? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        return ComposeView(requireContext()).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                MyStoreTheme {
                    CategoryListScreen(
                        viewModel = viewModel,
                        onCategoryClick = { category ->
                            onCategorySelectedListener?.invoke(category)
                        },
                    )
                }
            }
        }
    }
}
