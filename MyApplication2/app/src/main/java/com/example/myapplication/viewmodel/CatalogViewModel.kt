package com.example.myapplication.viewmodel

import com.example.myapplication.model.CatalogItem
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class CatalogViewModel : ViewModel() {

    private val _catalogItems = MutableStateFlow(generateCatalogItems())
    val catalogItems: StateFlow<List<CatalogItem>> = _catalogItems.asStateFlow()

    private fun generateCatalogItems(): List<CatalogItem> {
        return listOf(
            CatalogItem(1, "Kotlin для начинающих", "Полный курс по основам Kotlin", 4999.0, false),
            CatalogItem(2, "Android разработка", "Создание мобильных приложений", 7999.0, false),
            CatalogItem(3, "Jetpack Compose", "Современный UI для Android", 6499.0, true),
            CatalogItem(4, "Архитектура MVVM", "Паттерны проектирования", 5499.0, false),
            CatalogItem(5, "Работа с API", "REST API и Retrofit", 4499.0, false),
            CatalogItem(6, "Базы данных Room", "Локальное хранение данных", 3999.0, false),
            CatalogItem(7, "Coroutines и Flow", "Асинхронное программирование", 5999.0, true),
            CatalogItem(8, "Тестирование Android", "Unit и UI тесты", 4799.0, false),
            CatalogItem(9, "Material Design 3", "Современный дизайн приложений", 3499.0, false),
            CatalogItem(10, "Clean Architecture", "Чистая архитектура в Android", 6999.0, false),
            CatalogItem(11, "Dagger Hilt", "Dependency Injection", 5299.0, false),
            CatalogItem(12, "Jetpack Navigation", "Навигация между экранами", 4299.0, true)
        )
    }

    fun getItemById(id: Int): CatalogItem? {
        return _catalogItems.value.find { it.id == id }
    }

    fun toggleFavorite(id: Int) {
        _catalogItems.update { items ->
            items.map { item ->
                if (item.id == id) {
                    item.copy(isFavorite = !item.isFavorite)
                } else {
                    item
                }
            }
        }
    }
}
