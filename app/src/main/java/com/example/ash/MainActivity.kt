package com.example.ash

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        /*ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }*/
                val email = findViewById<_root_ide_package_.android.widget.EditText>(R.id.email)
                val phone = findViewById<EditText>(R.id.phone)
                val password = findViewById<EditText>(R.id.password)
                val genderGroup = findViewById<_root_ide_package_.android.widget.RadioGroup>(R.id.genderGroup)
                val signupBtn = findViewById<Button>(R.id.signupBtn)
                val loginBtn = findViewById<Button>(R.id.loginBtn)

        var prefs = getSharedPreferences("UserData", MODE_PRIVATE)

        // If user already exists
               /* if (prefs.contains("email")) {
                    startActivity(Intent(this, LogInActivity::class.java))
                    finish()
                }*/

                signupBtn.setOnClickListener {

                    val emailText = email.text.toString()
                    val phoneText = phone.text.toString()
                    val passwordText = password.text.toString()

                    // Validation
                    if (!Patterns.EMAIL_ADDRESS.matcher(emailText).matches()) {
                        email.error = "Invalid email"
                        return@setOnClickListener
                    }

                    if (phoneText.length < 9) {
                        phone.error = "Phone must be at least 9 digits"
                        return@setOnClickListener
                    }

                    if (passwordText.length < 8) {
                        password.error = "Password must be at least 8 characters"
                        return@setOnClickListener
                    }

                    val genderId = genderGroup.checkedRadioButtonId
                    if (genderId == -1) {
                        Toast.makeText(this, "Select gender", Toast.LENGTH_SHORT).show()
                        return@setOnClickListener
                    }

                    val gender = findViewById<RadioButton>(genderId).text.toString()

                    // Save data
                    val editor = prefs.edit()
                    editor.putString("email", emailText)
                    editor.putString("phone", phoneText)
                    editor.putString("password", passwordText)
                    editor.putString("gender", gender)
                    editor.apply()

                    // Go to home
                    val intent = Intent(this, HomeActivity::class.java)
                    intent.putExtra("email", emailText)
                    intent.putExtra("phone", phoneText)
                    intent.putExtra("gender", gender)
                    startActivity(intent)
                }

                loginBtn.setOnClickListener {
                    startActivity(Intent(this, LogInActivity::class.java))
                }
    }
}