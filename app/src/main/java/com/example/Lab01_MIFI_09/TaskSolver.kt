package com.example.Lab01_MIFI_09

import kotlin.random.Random

class TaskSolver {

    // Генерация списка случайных целых чисел
    fun generateList(size: Int = 15): List<Int> =
        List(size) {
            Random.nextInt(-5, 6)
        }

    // Получение массива индексов нулевых элементов
    fun findZeroIndices(numbers: List<Int>): IntArray =
        numbers.mapIndexedNotNull { index, value ->
            index.takeIf { value == 0 }
        }.toIntArray()
}
