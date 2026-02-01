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
            CatalogItem(1, "Услуги переводчика", "Профессиональный перевод документов и текстов", 12000.0, false),
            CatalogItem(2, "Репетитор по английскому", "Индивидуальные занятия онлайн", 15000.0, false),
            CatalogItem(3, "Фотосессия", "Портретная и семейная фотосъемка", 25000.0, true),
            CatalogItem(4, "Ремонт техники", "Диагностика и ремонт смартфонов и ноутбуков", 8000.0, false),
            CatalogItem(5, "Доставка еды", "Быстрая доставка из ресторанов", 2000.0, false),
            CatalogItem(6, "Уборка квартиры", "Генеральная и поддерживающая уборка", 7000.0, false),
            CatalogItem(7, "Такси", "Поездки по городу и за его пределы", 1500.0, true),
            CatalogItem(8, "Дизайн интерьера", "Создание проектов для квартир и домов", 30000.0, false),
            CatalogItem(9, "Парикмахерские услуги", "Стрижки, окрашивание и уход за волосами", 5000.0, false),
            CatalogItem(10, "Юридическая консультация", "Советы по правовым вопросам", 10000.0, false),
            CatalogItem(11, "Фитнес-тренер", "Персональные тренировки и программы питания", 12000.0, false),
            CatalogItem(12, "Веб-разработка", "Создание сайтов и приложений", 40000.0, true)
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
