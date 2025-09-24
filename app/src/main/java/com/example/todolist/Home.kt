package com.example.todolist

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.FrameLayout
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Home : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val imgmenu = findViewById<ImageView>(R.id.imgmenu)
        imgmenu.setOnClickListener {
            val Intent = Intent(this, Menu::class.java)
            startActivity(Intent)
        }
        val imgadd = findViewById<ImageView>(R.id.imgadd)
        imgadd.setOnClickListener {
            val Intent = Intent(this, AddTask::class.java)
            startActivity(Intent)
        }
        val imgnotification = findViewById<ImageView>(R.id.imgnotification)
        imgnotification.setOnClickListener {
            val Intent = Intent(this, Notification::class.java)
            startActivity(Intent)
        }
        val frameLayout2 = findViewById<FrameLayout>(R.id.frameLayout2)
        frameLayout2.setOnClickListener {
            val Intent = Intent(this, TaskView1::class.java)
            startActivity(Intent)
        }
        val frameLayout3 = findViewById<FrameLayout>(R.id.frameLayout3)
        frameLayout3.setOnClickListener {
            val Intent = Intent(this, TaskView2::class.java)
            startActivity(Intent)
        }
        val frameLayout4 = findViewById<FrameLayout>(R.id.frameLayout4)
        frameLayout4.setOnClickListener {
            val Intent = Intent(this, TaskView3::class.java)
            startActivity(Intent)
        }
        val frameLayout5 = findViewById<FrameLayout>(R.id.frameLayout5)
        frameLayout5.setOnClickListener {
            val Intent = Intent(this, TaskView4::class.java)
            startActivity(Intent)
        }
        val imgback1 = findViewById<ImageView>(R.id.imgback1)
        imgback1.setOnClickListener {
            val Intent = Intent(this, TaskView1::class.java)
            startActivity(Intent)
        }
        val imgback2 = findViewById<ImageView>(R.id.imgback2)
        imgback2.setOnClickListener {
            val Intent = Intent(this, TaskView2::class.java)
            startActivity(Intent)
        }
        val imgback3 = findViewById<ImageView>(R.id.imgback3)
        imgback3.setOnClickListener {
            val Intent = Intent(this, TaskView3::class.java)
            startActivity(Intent)
        }
        val imgback4 = findViewById<ImageView>(R.id.imgback4)
        imgback4.setOnClickListener {
            val Intent = Intent(this, TaskView4::class.java)
            startActivity(Intent)
        }
    }
}