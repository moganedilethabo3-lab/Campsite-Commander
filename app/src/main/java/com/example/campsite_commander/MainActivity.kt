package com.example.campsite_commander

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.content.Intent
import android.widget.AutoCompleteTextView
import android.widget.Toast
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen

import kotlin.jvm.java
import android.widget.TextView
class MainActivity : AppCompatActivity() {
    @SuppressLint("WrongViewCast")
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)

        Thread.sleep(3000)

        enableEdgeToEdge()
        setContentView(R.layout.main_screen)



        val clearButton = findViewById<Button>(R.id.clear_button)
        val category = findViewById<AutoCompleteTextView>(R.id.auto_complete)
        val notes = findViewById<AutoCompleteTextView>(R.id.notes)
        val quantity = findViewById<AutoCompleteTextView>(R.id.quantity)
        clearButton.setOnClickListener {
            category.text.clear()
            notes.text.clear()
            quantity.text.clear()
            Toast.makeText(this, "List Cleared", Toast.LENGTH_SHORT).show()
        }

        val btnSave = findViewById<Button>(R.id.add_button)
        btnSave.setOnClickListener {
            val response =
                category.text.toString() + notes.text.toString() + quantity.text.toString()
            val sharedPref = getSharedPreferences("UserData", MODE_PRIVATE)
            sharedPref.edit().putString("response", response)
                .apply()
        }

        val btnView = findViewById<Button>(R.id.view_button)
        btnView.setOnClickListener {
            val intent = Intent(this, Resultscreen::class.java)
            startActivity(intent)
        }
        val btnCalculate = findViewById<Button>(R.id.calculate_button)
        val quantityText = findViewById<TextView>(R.id.quantity_text)
        btnCalculate.setOnClickListener {
            val quantity = quantity.text.toString()
            val total = quantity.toInt() * 2
            quantityText.text = total.toString()
            Toast.makeText(this, "Quantity Calculated", Toast.LENGTH_SHORT).show()

        }




            val intent = Intent(this, Resultscreen::class.java)
            startActivity(intent)
        }




    }
