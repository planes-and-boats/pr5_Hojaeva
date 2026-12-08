package com.dignerdranch.anroid.pract_5_2_hojaeva

object ProductRepository {
    val products = listOf(
        Product(1, "Молоко 'Простоквашино'", "ART-001", "Пастеризованное молоко 3.2%", 89.90, "930 мл"),
        Product(2, "Хлеб Бородинский", "ART-002", "Классический ржаной хлеб с кориандром", 45.00, "400 г"),
        Product(3, "Сыр 'Российский'", "ART-003", "Полутвердый сыр, нарезка", 250.50, "200 г"),
        Product(4, "Яблоки Голден", "ART-004", "Свежие яблоки из Краснодарского края", 120.00, "1 кг"),
        Product(5, "Куриное яйцо С1", "ART-005", "Яйцо куриное столовое, 10 шт.", 95.00, "10 шт.")
    )

    fun getById(id: Int): Product? = products.find { it.id == id }
}