package com.example.zd2_1_potapov

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.zd2_1_potapov.ui.theme.Zd2_1_potapovTheme

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val sharedPrefsManager = SharedPrefsManager(this)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val user = sharedPrefsManager.getUser()
        binding.tvWelcome.text = "Привет, ${user?.name}!"

        binding.btnEntries.setOnClickListener {
            startActivity(Intent(this, EntriesActivity::class.java))
        }

        binding.btnLogout.setOnClickListener {
            sharedPrefsManager.clearUser()
            finish()
            startActivity(Intent(this, AuthActivity::class.java))
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Zd2_1_potapovTheme {
        Greeting("Android")
    }
}