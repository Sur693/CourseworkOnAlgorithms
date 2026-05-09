package com.example.courseworkonalgorithms
import kotlin.math.roundToInt

/*
Проходим по каждому ребру.
Если ребро есть == 1, в диагонали число увеличивается, а у ребра = -1
 */
fun kirchhoffMatrix(n: Int, adjacencyMatrix: List<List<Int>>): Array<IntArray> {
    val K = Array(n) { IntArray(n) }
    for (u in 0 until n) {
        for (v in 0 until n) {
            if (adjacencyMatrix[u][v] == 1) {
                K[u][u]++
                K[u][v] = -1
            }
        }
    }
    return K
}

fun determinant(n: Int, K: Array<IntArray>): Int {
    val matrix = Array(n-1) { r -> DoubleArray(n-1) { c -> K[r][c].toDouble() } }

    var sign = 1  // отслеживаем знак при перестановках

    for (col in 0 until n-1) {
        // ищем ненулевой ведущий элемент
        val genRow = (col until n-1).firstOrNull { matrix[it][col] != 0.0 }
            ?: return 0 // все элементы нули - граф несвязан

        if (genRow != col) { // если элемент не на диагонали меняем строки местами
            val other = matrix[col]
            matrix[col] = matrix[genRow]
            matrix[genRow] = other
            sign = -sign  // перестановка меняет знак
        }

        val gen = matrix[col][col]
        for (row in col + 1 until n-1) {
            val factor = matrix[row][col] / gen  // во сколько раз больше главного
            for (c in col until n-1) {
                matrix[row][c] -= factor * matrix[col][c]  // вычитаем из всего ряда чтобы привести к 0 элемент под главным
            }
        }
    }

    // перемножаем всю диагональ
    var det = sign.toDouble()
    for (i in 0 until n-1) {
        det *= matrix[i][i]
    }
    return det.roundToInt()
}

