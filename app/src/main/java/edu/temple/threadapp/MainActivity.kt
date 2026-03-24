package edu.temple.threadapp

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    val textView: TextView by lazy {
        findViewById(R.id.textView)
    }

    val countDownHandler = Handler(Looper.getMainLooper()) {
        true
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        Thread {
            repeat(60) {
                Log.d("Countdown", (60 - it).toString())
                Thread.sleep(1000)

                countDownHandler.sendEmptyMessage(60 - it)
            }
        }.start()
    }
}