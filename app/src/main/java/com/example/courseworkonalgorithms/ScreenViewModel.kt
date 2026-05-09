package com.example.courseworkonalgorithms

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class ScreenViewModel : ViewModel() {

    var number = mutableStateOf(3)
    val adjacencyMatrix = mutableStateListOf(
        *Array(8) { mutableStateListOf(*IntArray(8).toTypedArray()) } // * оператор развертывания
    )
    var result = mutableStateOf<Int?>(null)

    var kirchhoff = mutableStateOf<Array<IntArray>?>(null)


    fun changeNumber(n: Int) {
        val new = (number.value + n).coerceIn(2, 8)
        if (new != number.value) {
            number.value = new
            // сбрасываем матрицу
            for (row in 0 until 8) {
                for (col in 0 until 8) {
                    adjacencyMatrix[row][col] = 0
                }
            }
            result.value = null
        }
    }

    fun switchCells(row: Int, col: Int) {
        val newValue = if (adjacencyMatrix[row][col] == 1) 0 else 1
        adjacencyMatrix[row][col] = newValue
        adjacencyMatrix[col][row] = newValue
        result.value = null
    }

    fun calculate(){
        val n = number.value
        // берем только нужную часть матрицы n на n
        val matrix = List(n) { row -> List(n) { col -> adjacencyMatrix[row][col] } }
        val K = kirchhoffMatrix(n, matrix)
        kirchhoff.value = K
        result.value = determinant(n, K) // определитель
    }
}