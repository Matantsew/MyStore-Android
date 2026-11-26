# Project Plan

Create a small pet project for a store client. Main Activity contains two fragments (or screen fragments/destinations using Jetpack Compose). First screen/fragment shows a list of product categories. After tapping a specific category, the second screen/fragment opens showing a list of products in that category. Built using Jetpack Compose and MVVM architecture. Includes repository interfaces/abstract structures (unimplemented interfaces/stubs for data layer).

## Project Brief

# Project Brief: Store Client App (MVP)

## Features
1. **Product Category List Screen:** Displays a list of available product categories for the store.
2. **Category Products Screen:** Displays products associated with a specific category when the user taps on that category.
3. **Repository Interfaces & Stubs:** Provides abstract repository contracts and mock data stubs to feed product and category data to the ViewModels.
4. **State-Driven Navigation:** Manages seamless transition from category selection to the product list view.

## High-Level Tech Stack
- **Language:** Kotlin
- **UI Framework:** Jetpack Compose
- **Architecture:** MVVM (Model-View-ViewModel) using `ViewModel` and `StateFlow`
- **Navigation & Adaptive Strategy:** Jetpack Navigation 3 (state-driven) and Compose Material Adaptive library
- **Asynchronous Execution:** Kotlin Coroutines

## Implementation Steps
**Total Duration:** 8m 43s

### Task_1_DomainAndRepositorySetup: Define domain models (Category, Product), repository interfaces (CategoryRepository, ProductRepository), and fake/mock data stubs.
- **Status:** COMPLETED
- **Updates:** Domain data models (Category, Product), repository interfaces (CategoryRepository, ProductRepository), and fake implementations (FakeCategoryRepository, FakeProductRepository) were created along with passing unit tests.
- **Acceptance Criteria:**
  - Domain models Category and Product defined
  - Repository interfaces and mock implementations created
- **Duration:** 2m 17s

### Task_2_ViewModelsAndScreensUI: Create ViewModels (CategoryViewModel, ProductViewModel) using StateFlow and build Compose UIs wrapped within CategoryListFragment and ProductListFragment.
- **Status:** COMPLETED
- **Updates:** Implemented CategoryListViewModel and ProductListViewModel using StateFlow. Built CategoryListScreen and ProductListScreen Jetpack Compose UI with previews. Created CategoryListFragment and ProductListFragment to host Compose UI inside standard Fragments. Added unit tests for ViewModels, build and unit tests passed.
- **Acceptance Criteria:**
  - CategoryListViewModel and ProductListViewModel implemented with StateFlow
  - CategoryListScreen and ProductListScreen Compose UIs created
  - CategoryListFragment and ProductListFragment created to host Compose UI
- **Duration:** 6m 26s

### Task_3_NavigationAndIntegration: Implement state-driven navigation between Category List screen and Product List screen, wiring ViewModels and Fragments.
- **Status:** IN_PROGRESS
- **Acceptance Criteria:**
  - State-driven navigation between categories and products implemented
  - User can select a category to view its products
  - App integrates Fragments/Compose seamlessly
- **StartTime:** 2026-11-26 17:28:44 EET

### Task_4_RunAndVerify: Build and run the app. Instruct critic_agent to verify application stability (no crashes), confirm alignment with user requirements, and report critical UI issues.
- **Status:** PENDING
- **Acceptance Criteria:**
  - build pass
  - app does not crash
  - make sure all existing tests pass
  - Verify application stability, confirm alignment with user requirements, and report critical UI issues

