package com.batuhanozdemir.catchtwicekotlin

import android.annotation.SuppressLint
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.batuhanozdemir.catchtwicekotlin.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var scores: SharedPreferences

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)

        scores = getSharedPreferences("com.batuhanozdemir.catchtwicekotlin", MODE_PRIVATE)

        val lastScore = scores.getInt("lastScore", 0)
        val highScore = scores.getInt("highScore", 0)
        binding.lastScoreText.text = "Last Score: $lastScore"
        binding.highScoreText.text = "High Score: $highScore"
    }

    fun play(view:View){
        val intent = Intent(this, SelectionActivity::class.java)
        startActivity(intent)
        finish()
    }
}