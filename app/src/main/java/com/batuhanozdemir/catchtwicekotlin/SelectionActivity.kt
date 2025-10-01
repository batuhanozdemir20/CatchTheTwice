package com.batuhanozdemir.catchtwicekotlin

import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.drawable.BitmapDrawable
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.graphics.drawable.toBitmap
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.batuhanozdemir.catchtwicekotlin.databinding.ActivitySelectionBinding
import java.io.ByteArrayOutputStream

class SelectionActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySelectionBinding
    var difficulty = "normal"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySelectionBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)

        binding.easyBtn.setBackgroundColor(Color.LTGRAY)
        binding.normalBtn.setBackgroundColor(Color.LTGRAY)
        binding.hardBtn.setBackgroundColor(Color.LTGRAY)
    }

    fun select(view: View){
        if (view is ImageView){
            val memberName = view.tag.toString()
            val send = Intent(this@SelectionActivity, GameActivity::class.java)
            send.putExtra("member",memberName)
            send.putExtra("diff", difficulty)
            startActivity(send)
            finish()
        }
    }

    fun setDifficulty(view:View){
        difficulty = view.tag.toString()

        binding.easyBtn.setBackgroundColor(Color.LTGRAY)
        binding.normalBtn.setBackgroundColor(Color.LTGRAY)
        binding.hardBtn.setBackgroundColor(Color.LTGRAY)

        when(difficulty){
            "easy" -> view.setBackgroundColor(Color.rgb(50,168,84))
            "normal" -> view.setBackgroundColor(Color.rgb(168,139,44))
            "hard" -> view.setBackgroundColor(Color.rgb(204,2,2))
        }
    }
}