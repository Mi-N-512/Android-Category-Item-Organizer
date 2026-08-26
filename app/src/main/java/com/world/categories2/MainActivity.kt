package com.world.categories2

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private lateinit var btnItem: Button
    private lateinit var btnCategory: Button
    private lateinit var edtCategory: EditText
    private lateinit var edtItem: EditText
    private lateinit var display: TextView
    private val categories = mutableListOf<Category>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        btnItem = findViewById(R.id.btn_addItem)
        btnCategory = findViewById(R.id.btn_AddCategory)
        edtCategory = findViewById(R.id.edt_categories)
        edtItem = findViewById(R.id.edt_item)
        display = findViewById(R.id.tvDisplay)

        btnCategory.setOnClickListener {
            val categoryName = edtCategory.text.toString()
            if (categoryName.isNotEmpty()) {
                val category = Category(categoryName)
                categories.add(category)
                updateCat()
                edtCategory.text.clear()
            }
        }


        btnItem.setOnClickListener {
            val itemName = edtItem.text.toString()
            val catIndex = categories.size - 1
            if (catIndex >= 0 && itemName.isNotEmpty()) {
                categories[catIndex].items.add(itemName)
                updateCat()
                edtItem.text.clear()

            }
        }

    }

    private fun updateCat() {
        val sb = StringBuilder()
        for (category in categories) {
            sb.append("${category.name}: ${category.items.joinToString(" ")}\n")


        }
        display.text = sb.toString()
    }
}
