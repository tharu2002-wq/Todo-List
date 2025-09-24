package com.example.todolist

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Menu : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_menu)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val crdhome = findViewById<CardView>(R.id.crdhome)
        crdhome.setOnClickListener {
            val Intent = Intent(this, Home::class.java)
            startActivity(Intent)
        }
        val crdnotifications = findViewById<CardView>(R.id.crdnotifications)
        crdnotifications.setOnClickListener {
            val Intent = Intent(this, Notification::class.java)
            startActivity(Intent)
        }
        val crdlogout = findViewById<CardView>(R.id.crdlogout)
        crdlogout.setOnClickListener {
            val Intent = Intent(this, LogoutConfirmation::class.java)
            startActivity(Intent)
        }
    }
}