package com.example.courseworkonalgorithms

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.courseworkonalgorithms.ui.theme.CourseworkOnAlgorithmsTheme

@Composable
fun Screen(
    modifier: Modifier = Modifier,
    viewModel: ScreenViewModel
){
    val result = viewModel.result.value
    val kirchhoff = viewModel.kirchhoff.value

    LazyColumn(modifier = modifier
        .fillMaxSize()
        .background(MaterialTheme.colorScheme.background)
    ) {

        item{
            // Заголовок
            AppHeader()

            // Выбор количества вершин
            NumberOfVertices(viewModel)

            Spacer(modifier = Modifier.padding(8.dp))

            // Интерактивная матрица смежности через кнопки
            AdjacencyMatrix(viewModel)

            Spacer(modifier = Modifier.padding(8.dp))

            // Кнопка вычислить
            Button(viewModel)

            Spacer(modifier = Modifier.padding(8.dp))

            if (result != null){
                // Вывод результата
                Result(viewModel)

                if (viewModel.result.value != 0){
                    // Матрица Кирхгофа
                    kirchhoff?.let { KirchhoffMatrix(it) }
                }
            }
        }
    }
}

@Composable
fun AppHeader() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface)
    ) {
        Text(
            modifier = Modifier.padding(16.dp),
            text = "Остовные деревья",
            color = MaterialTheme.colorScheme.primary,
            style = MaterialTheme.typography.titleLarge
        )
    }
}

@Composable
fun NumberOfVertices(
    viewModel: ScreenViewModel
){
    val number = viewModel.number.value

    Row(
        modifier = Modifier.padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Число вершин:",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.weight(1f))

        // −
        IconButton(
            onClick = { if (number > 2) viewModel.changeNumber(-1) },
            modifier = Modifier
                .background(
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    shape = RoundedCornerShape(8.dp)
                )
                .size(36.dp)
        ) {
            Text(
                text = "−",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Text(
            text = "$number",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.widthIn(min = 24.dp),
            textAlign = TextAlign.Center
        )

        //  +
        IconButton(
            onClick = { if (number < 8) viewModel.changeNumber(+1) },
            modifier = Modifier
                .background(
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    shape = RoundedCornerShape(8.dp)
                )
                .size(36.dp)
        ) {
            Text(
                text = "+",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun AdjacencyMatrix(viewModel: ScreenViewModel) {
    val n = viewModel.number.value
    val matrix = viewModel.adjacencyMatrix

    Column(
        verticalArrangement = Arrangement.spacedBy(4.dp),
        modifier = Modifier.padding(start = 8.dp)
    ){
        Text(
            text = "Матрица смежности:",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 8.dp)
        )

        Spacer(modifier = Modifier.padding(4.dp))

        // Шапка — номера столбцов
        Row(
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Spacer(Modifier.size(36.dp))
            repeat(n) { col ->
                Text(
                    text = "${col + 1}",
                    modifier = Modifier
                        .size(36.dp)
                        .padding(top = 8.dp),
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Строки
        repeat(n) { row ->
            Row(
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${row + 1}",
                    modifier = Modifier
                        .size(36.dp)
                        .padding(top = 8.dp),
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                repeat(n) { col ->
                    val isDiagonal = row == col
                    val isActive = matrix[row][col] == 1

                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(36.dp)
                            .background(
                                color = if (isActive) MaterialTheme.colorScheme.primary
                                else MaterialTheme.colorScheme.surfaceVariant,
                                shape = RoundedCornerShape(6.dp)
                            )
                            .clickable(enabled = !isDiagonal) {
                                viewModel.switchCells(row, col)
                            }
                    ) {
                        Text(
                            text = when {
                                isDiagonal -> "✕"
                                isActive   -> "✓"
                                else       -> ""
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = if (isActive) MaterialTheme.colorScheme.onPrimary
                            else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.4f)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun Button(
    viewModel: ScreenViewModel
){
    TextButton(onClick = {viewModel.calculate()},
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = MaterialTheme.colorScheme.primary
            )
            .size(36.dp)
    ) {
        Text(
            text = "Вычислить",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onPrimary
        )
    }
}

@Composable
fun Result(
    viewModel: ScreenViewModel
){
    val result = viewModel.result.value
    if (result == 0) {
        Text(
            text = "Граф несвязный",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.error,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        Text(
            text = "Остовное дерево должно покрывать все вершины, но не все вершины соединены",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        )
    } else {
        Text(
            modifier = Modifier.padding(16.dp),
            text = "Количество оставных деревьев: $result",
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            style = MaterialTheme.typography.titleMedium
        )
    }
}

@Composable
fun KirchhoffMatrix(kirchhoff: Array<IntArray>) {
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            text = "Матрица Кирхгофа:",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 4.dp)
        )

        Spacer(Modifier.padding(4.dp))

        for (row in kirchhoff) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                for (value in row) {
                    Text(
                        text = value.toString(),
                        style = MaterialTheme.typography.bodyLarge,
                        color = if (value < 0) MaterialTheme.colorScheme.error
                        else MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.widthIn(min = 32.dp),
                        textAlign = TextAlign.End
                    )
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun ScreenPreview() {
    CourseworkOnAlgorithmsTheme {
        Screen(viewModel = ScreenViewModel())
    }
}