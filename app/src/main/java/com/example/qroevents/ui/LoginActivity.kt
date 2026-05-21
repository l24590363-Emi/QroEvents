package com.example.qroevents.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.qroevents.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var b: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(b.root)

        b.btnAdmin.setOnClickListener {
            val user = b.etUser.text.toString().trim()
            val pass = b.etPass.text.toString().trim()
            if (user == "admin" && pass == "admin123") {
                startActivity(Intent(this, AdminActivity::class.java))
            } else {
                Toast.makeText(this, "Credenciales de administrador incorrectas", Toast.LENGTH_SHORT).show()
            }
        }
        b.btnUser.setOnClickListener {
            startActivity(Intent(this, UserActivity::class.java))
        }
    }
}
