package com.example.ash

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class HomeActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)
        /*ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }*/

                val emailText = findViewById<TextView>(R.id.emailText)
                val phoneText = findViewById<TextView>(R.id.phoneText)
                val genderText = findViewById<TextView>(R.id.genderText)
                val logoutBtn = findViewById<Button>(R.id.logoutBtn)

                val email = intent.getStringExtra("email")
                val phone = intent.getStringExtra("phone")
                val gender = intent.getStringExtra("gender")

                emailText.text = "Email: $email"
                phoneText.text = "Phone: $phone"
                genderText.text = "Gender: $gender"

                logoutBtn.setOnClickListener {
                    finish()
                }

    }
}