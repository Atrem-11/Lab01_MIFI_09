package com.example.Lab01_MIFI_09

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.enableEdgeToEdge
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private val taskSolver = TaskSolver()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById(R.id.main)
        ) { view, insets ->
            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )

            val padding =
                (24 * resources.displayMetrics.density).toInt()

            view.setPadding(
                systemBars.left + padding,
                systemBars.top + padding,
                systemBars.right + padding,
                systemBars.bottom + padding
            )

            insets
        }

        val inputList = findViewById<EditText>(R.id.inputList)
        val solveButton = findViewById<Button>(R.id.solveButton)
        val resultText = findViewById<TextView>(R.id.resultText)

        // Генерация и отображение исходного списка
        val numbers = taskSolver.generateList()
        inputList.setText(numbers.joinToString(", "))

        // Обработка нажатия кнопки
        solveButton.setOnClickListener {

            val values = inputList.text.toString()
                .split(",")
                .map { it.trim().toIntOrNull() }

            if (values.any { it == null }) {
                resultText.text =
                    "Ошибка: введите целые числа через запятую."
            } else {
                val indices = taskSolver.findZeroIndices(
                    values.filterNotNull()
                )

                resultText.text = if (indices.isEmpty()) {
                    "Нулевые элементы не найдены."
                } else {
                    "Индексы нулевых элементов: " +
                            indices.joinToString(", ", "[", "]")
                }
            }
        }
    }
}
