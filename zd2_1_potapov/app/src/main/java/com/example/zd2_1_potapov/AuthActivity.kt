package com.example.zd2_1_potapov

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AuthActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAuthBinding
    private val sharedPrefsManager = SharedPrefsManager(this)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAuthBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (sharedPrefsManager.isUserLoggedIn()) {
            navigateToMain()
        }

        binding.btnLogin.setOnClickListener {
            val name = binding.etName.text.toString().trim()
            val goal = binding.etGoal.text.toString().trim()

            if (name.isEmpty() || goal.isEmpty()) {
                Toast.makeText(this, "Заполните все поля", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val user = User(name = name, dailyGoal = goal.toIntOrNull() ?: 10000)
            sharedPrefsManager.saveUser(user)
            navigateToMain()
        }
    }

    private fun navigateToMain() {
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish()
    }
}