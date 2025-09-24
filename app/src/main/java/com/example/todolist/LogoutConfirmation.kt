package com.example.todolist

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class LogoutConfirmation : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_logout_confirmation)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val btnyes = findViewById<Button>(R.id.btnyes)
        btnyes.setOnClickListener {
            val Intent = Intent(this, login::class.java)
            startActivity(Intent)
        }
        val btnno = findViewById<Button>(R.id.btnno)
        btnno.setOnClickListener {
            val Intent = Intent(this, Menu::class.java)
            startActivity(Intent)
        }
    }
}