package com.example.pract_5_1_hojaeva

object SpecialtyRepository {
    val specialties = listOf(
        Specialty(1, "Программист", "484", "Разработчик ПО", "3 года 10 месяцев", "Программист"),
        Specialty(2, "Системный администратор", "405", "ЧИНИТЕЛЬ ЖЕЛЕЗА", "4 года", "Системный администратор"),
        Specialty(3, "Веб-разработчик", "505", "Дизайнер-программист", "2 года 6 месяцев", "Веб-разработчик"),
        Specialty(4, "Робокоп", "6767", "Коп роботов", "6 месяцев", "Робокоп")
    )

    fun getById(id: Int): Specialty? = specialties.find { it.id == id }
}