package com.batuhanozdemir.catchtwicekotlin

import android.content.DialogInterface
import android.content.Intent
import android.content.SharedPreferences
import android.graphics.BitmapFactory
import android.os.Bundle
import android.os.CountDownTimer
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.batuhanozdemir.catchtwicekotlin.databinding.ActivityGameBinding
import kotlinx.coroutines.Runnable
import kotlin.random.Random

class GameActivity : AppCompatActivity() {
    private lateinit var binding: ActivityGameBinding
    private lateinit var images: ArrayList<ImageView>
    private lateinit var sharedPref: SharedPreferences
    var score = 0
    var runnable: Runnable = Runnable{}
    var handler: Handler = Handler(Looper.getMainLooper())
    var random: Random = Random
    var difficulty = "normal"
    var delay: Long = 500
    var time: Long = 11000

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGameBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)

        sharedPref = getSharedPreferences("com.batuhanozdemir.catchtwicekotlin", MODE_PRIVATE)
        images = ArrayList()
        score = 0

        val selectedMemberTag = intent.getStringExtra("member")
        var memberImage = R.drawable.twice_logo
        val gameZone = binding.gameZone

        for (i in 0 until gameZone.childCount){
            val view = gameZone.getChildAt(i)
            if (view is ImageView){
                images.add(view)
            }
        }

        when(selectedMemberTag){
            "nayeon"    -> memberImage = R.drawable.nayeon
            "jeongyeon" -> memberImage = R.drawable.jeongyeon
            "momo"      -> memberImage = R.drawable.momo
            "sana"      -> memberImage = R.drawable.sana
            "jihyo"     -> memberImage = R.drawable.jihyo
            "mina"      -> memberImage = R.drawable.mina
            "dahyun"    -> memberImage = R.drawable.dahyun
            "chaeyoung" -> memberImage = R.drawable.chaeyoung
            "tzuyu"     -> memberImage = R.drawable.tzuyu
        }

        images.forEach { it.setImageResource(memberImage) }

        difficulty = intent.getStringExtra("diff")!!
        if (difficulty.equals("easy")){
            //Easy
            delay = 1000
            time = 11000
        }else if (difficulty.equals("normal")){
            //Normal
            delay = 500
            time = 11000
        }else if (difficulty.equals("hard")){
            //Hard
            delay = 400
            time = 16000
        }

        game()
        timer()
    }

    fun increaseScore(view: View){
        score++
        binding.scoreText.text = "Score: $score"
    }

    fun game(){
        hide()
        runnable = object: Runnable{
            override fun run() {
                hide()
                val rnd = random.nextInt(9)
                images[rnd].visibility = View.VISIBLE
                handler.postDelayed(runnable, delay)
            }
        }
        handler.post(runnable)
    }

    fun timer(){
        object: CountDownTimer(time, 1000){
            override fun onTick(p0: Long) {
                binding.timeText.text = "Time: ${p0/1000}"
            }

            override fun onFinish() {
                binding.timeText.text = "Time is Over"

                handler.removeCallbacks(runnable)
                hide()

                val alert = AlertDialog.Builder(this@GameActivity)
                alert.setTitle("Game Over")
                alert.setMessage("Do you want to restart the game?")
                alert.setIcon(R.drawable.twice_logo)
                alert.setPositiveButton("Yes", object: DialogInterface.OnClickListener{
                    override fun onClick(p0: DialogInterface?, p1: Int) {
                        val reset:Intent = intent // Aynı aktiviteyi tekrar çağırır.
                        finish()
                        startActivity(reset)
                        Toast.makeText(this@GameActivity, "Restarted", Toast.LENGTH_LONG).show()
                    }
                })
                alert.setNegativeButton("No", object:DialogInterface.OnClickListener{
                    override fun onClick(p0: DialogInterface?, p1: Int) {
                        val goBack = Intent(this@GameActivity, MainActivity::class.java)
                        startActivity(goBack)
                        finish()
                    }
                })
                alert.show()

                sharedPref.edit().putInt("lastScore", score).apply()
                var highScore = sharedPref.getInt("highScore", 0)
                if (highScore < score){
                    highScore = score
                    sharedPref.edit().putInt("highScore", highScore).apply()
                }
            }
        }.start()
    }

    fun hide(){
        for (i in images){
            i.visibility = View.INVISIBLE
        }
    }
}