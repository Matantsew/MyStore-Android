package com.matan.mystore

import android.content.Context
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.fragment.app.FragmentManager
import com.matan.mystore.domain.model.Category
import com.matan.mystore.ui.category.CategoryListFragment
import com.matan.mystore.ui.product.ProductListFragment

class MainActivity : FragmentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        setupFragmentListeners()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        if (savedInstanceState == null) {
            val categoryListFragment = CategoryListFragment()
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, categoryListFragment)
                .commit()
        }
    }

    private fun setupFragmentListeners() {
        supportFragmentManager.registerFragmentLifecycleCallbacks(
            object : FragmentManager.FragmentLifecycleCallbacks() {
                override fun onFragmentAttached(fm: FragmentManager, f: Fragment, context: Context) {
                    wireFragmentListeners(f)
                }
            },
            true,
        )
        supportFragmentManager.fragments.forEach { wireFragmentListeners(it) }
    }

    private fun wireFragmentListeners(fragment: Fragment) {
        when (fragment) {
            is CategoryListFragment -> {
                fragment.onCategorySelectedListener = { category ->
                    navigateToProductList(category)
                }
            }
            is ProductListFragment -> {
                fragment.onBackPressedListener = {
                    supportFragmentManager.popBackStack()
                }
            }
        }
    }

    fun navigateToProductList(category: Category) {
        val productListFragment = ProductListFragment.newInstance(
            categoryId = category.id,
            categoryName = category.name,
        )
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, productListFragment)
            .addToBackStack("ProductList")
            .commit()
    }
}
