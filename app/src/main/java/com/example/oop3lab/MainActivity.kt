package com.example.oop3lab

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
// Цей імпорт фіксує помилку "Unresolved reference 'R'"
import com.example.oop3lab.R

class MainActivity : AppCompatActivity() {
    private val TAG = "MainActivity"
    private var px = 1
    private var py = 1

    // Приклад простого лабіринту (можете замінити на свій)
    private val maze = arrayOf(
        "##########",
        "#P......##",
        "#.######.#",
        "#......#.#",
        "##########"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        Log.i(TAG, "Гра розпочата")

        updateDisplay()

        // Налаштування кнопок відповідно до вашого XML
        findViewById<Button>(R.id.btnUp).setOnClickListener { move(-1, 0) }
        findViewById<Button>(R.id.btnDown).setOnClickListener { move(1, 0) }
        findViewById<Button>(R.id.btnLeft).setOnClickListener { move(0, -1) }
        findViewById<Button>(R.id.btnRight).setOnClickListener { move(0, 1) }
    }

    private fun updateDisplay() {
        val textView = findViewById<TextView>(R.id.mazeTextView)
        val sb = StringBuilder()
        for (i in maze.indices) {
            for (j in maze[i].indices) {
                if (i == px && j == py) sb.append("P")
                else sb.append(maze[i][j])
            }
            sb.append("\n")
        }
        textView.text = sb.toString()
    }

    private fun move(dx: Int, dy: Int) {
        val newX = px + dx
        val newY = py + dy

        // Проста перевірка зіткнення зі стіною '#'
        if (newX in maze.indices && newY in maze[0].indices && maze[newX][newY] != '#') {
            px = newX
            py = newY
            updateDisplay()
        }
    }
}