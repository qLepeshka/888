package com.example.a8

import android.graphics.Color
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    private lateinit var textView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        textView = findViewById(R.id.textView)
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_settings -> {
                textView.text = "Вы выбрали: Настройки"
                true
            }
            R.id.action_help -> {
                textView.text = "Вы выбрали: Помощь"
                true
            }
            R.id.action_about -> {
                textView.text = "Вы выбрали: О программе"
                true
            }
            R.id.action_exit -> {
                finish()
                true
            }
            R.id.action_red -> {
                window.decorView.setBackgroundColor(Color.RED)
                textView.text = "Фон изменен на красный"
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}