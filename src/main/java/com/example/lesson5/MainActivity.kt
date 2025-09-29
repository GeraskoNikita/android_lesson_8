package com.example.lesson5

import android.os.Bundle
//import androidx.activity.EdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.graphics.Insets
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.lesson5.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        EdgeToEdge.enable(this) // раскомментируйте, если используете edge-to-edge

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Если у вас во layout есть View с id="main":
        val mainView = binding.root.findViewById<android.view.View>(R.id.main)
                ViewCompat.setOnApplyWindowInsetsListener(mainView) { v, insets ->
                val systemBars: Insets = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
