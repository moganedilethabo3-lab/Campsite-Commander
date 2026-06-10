package com.example.campsite_commander

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class Resultscreen : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.result_screen)


        val categoryTxt = findViewById<TextView>(R.id.txtcategory)
        val notesTxt = findViewById<TextView>(R.id.txtNotes)
        val quantityTxt = findViewById<TextView>(R.id.txtQuantity)


        val sharedPref = getSharedPreferences("UserData", MODE_PRIVATE)
        val category = sharedPref.getString("category", "No Category")
        val notes = sharedPref.getString("notes", "No Notes")
        val quantity = sharedPref.getString("quantity", "0")


        categoryTxt.text = "Category: $category"
        notesTxt.text = "Notes: $notes"
        quantityTxt.text = "Quantity: $quantity"


        findViewById<Button>(R.id.add_button).setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }

        findViewById<Button>(R.id.view_button).setOnClickListener {
            finish()
        }
    }
}
