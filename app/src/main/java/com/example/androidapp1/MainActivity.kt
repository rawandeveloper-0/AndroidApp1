package com.example.androidapp1

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // Stores the time when the button is pressed.
    private var startTime: Long = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Connect the Kotlin code to the button in activity_main.xml.
        val timeButton = findViewById<Button>(R.id.timeButton)

        // Run this code whenever the button is pressed.
        timeButton.setOnClickListener {

            if (startTime == 0L) {
                // First press starts the timer.
                startTime = System.currentTimeMillis()
                timeButton.text = "Stop"

                Toast.makeText(
                    this,
                    "Timer started",
                    Toast.LENGTH_SHORT
                ).show()

            } else {
                // Second press stops the timer.
                val endTime = System.currentTimeMillis()
                val elapsedTime = (endTime - startTime) / 1000

                timeButton.text = "Start"
                startTime = 0

                Toast.makeText(
                    this,
                    "Time: $elapsedTime seconds",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }
}