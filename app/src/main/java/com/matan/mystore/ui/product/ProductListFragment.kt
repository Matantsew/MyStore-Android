package com.matan.mystore.ui.product

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.matan.mystore.data.repository.test.FakeProductRepository
import com.matan.mystore.domain.model.Product
import com.matan.mystore.domain.repository.ProductRepository
import com.matan.mystore.ui.theme.MyStoreTheme

class ProductListFragment(
    private val productRepository: ProductRepository = FakeProductRepository(),
) : Fragment() {

    companion object {
        const val ARG_CATEGORY_ID = "category_id"
        const val ARG_CATEGORY_NAME = "category_name"

        fun newInstance(
            categoryId: Int,
            categoryName: String? = null,
            productRepository: ProductRepository = FakeProductRepository(),
        ): ProductListFragment {
            return ProductListFragment(productRepository).apply {
                arguments = Bundle().apply {
                    putInt(ARG_CATEGORY_ID, categoryId)
                    putString(ARG_CATEGORY_NAME, categoryName)
                }
            }
        }
    }

    private val categoryId: Int? by lazy {
        arguments?.getInt(ARG_CATEGORY_ID)
    }

    private val categoryName: String? by lazy {
        arguments?.getString(ARG_CATEGORY_NAME)
    }

    private val viewModel: ProductListViewModel by viewModels {
        ProductListViewModel.Factory(
            productRepository = productRepository,
            categoryId = categoryId,
        )
    }

    var onBackPressedListener: (() -> Unit)? = null
    var onProductSelectedListener: ((Product) -> Unit)? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        return ComposeView(requireContext()).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                MyStoreTheme {
                    ProductListScreen(
                        viewModel = viewModel,
                        categoryName = categoryName,
                        onBackClick = onBackPressedListener?.let { { it.invoke() } },
                        onProductClick = { product ->
                            onProductSelectedListener?.invoke(product)
                        },
                    )
                }
            }
        }
    }
}
