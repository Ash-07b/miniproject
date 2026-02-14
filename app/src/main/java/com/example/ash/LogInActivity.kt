package com.example.ash

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.remote.creation.compose.state.sign
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class LogInActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_log_in)
        /*ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }*/

        val email = findViewById<EditText>(R.id.loginEmail)
        val password = findViewById<EditText>(R.id.loginPassword)
        val loginBtn = findViewById<Button>(/* id = */ R.id.loginBtn)
        val sign = findViewById<Button>(R.id.signupBtn)

        var prefs = getSharedPreferences("UserData", MODE_PRIVATE)

        loginBtn.setOnClickListener {

                    val savedEmail = prefs.getString("email", "")
                    val savedPassword = prefs.getString("password", "")

                    if (email.text.toString() == savedEmail &&
                        password.text.toString() == savedPassword) {

                        val intent = Intent(this, HomeActivity::class.java)
                        intent.putExtra("email", savedEmail)
                        intent.putExtra("phone", prefs.getString("phone", ""))
                        intent.putExtra("gender", prefs.getString("gender", ""))
                        startActivity(intent)

                    } else {
                        Toast.makeText(this, "Invalid login", Toast.LENGTH_SHORT).show()
                    }
                }
        sign.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
        }
    }
}