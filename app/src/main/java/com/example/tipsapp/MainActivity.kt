package com.example.tipsapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: TipAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)

        // ВЕРТИКАЛЬНЫЙ скролл (раскомментируйте нужное)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // ГОРИЗОНТАЛЬНЫЙ скролл (закомментировано)
        // recyclerView.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)

        // СЕТКА (закомментировано)
        // recyclerView.layoutManager = GridLayoutManager(this, 2)

        // Получаем список советов
        val tips = TipDataGenerator.generateTips()

        // Создаем адаптер с обработчиком кликов
        adapter = TipAdapter(tips) { tip ->
            val intent = Intent(this, DetailActivity::class.java).apply {
                putExtra("tip_id", tip.id)
                putExtra("tip_day", tip.dayNumber)
                putExtra("tip_title", tip.title)
                putExtra("tip_long_description", tip.longDescription)
                putExtra("tip_image", tip.imageResId)
                tip.additionalImageResId?.let {
                    putExtra("tip_additional_image", it)
                }
            }
            startActivity(intent)
        }

        recyclerView.adapter = adapter
    }
}