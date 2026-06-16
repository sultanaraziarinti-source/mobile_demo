package com.example.self_practice_001

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import android.widget.Button
import android.widget.EditText
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // finding the button
        val showButton = findViewById<Button>(R.id.showInput)

        // finding the edit text
        val holdingText = findViewById<EditText>(R.id.holdingText)
        val flatText = findViewById<EditText>(R.id.flatText)
        val floorText = findViewById<EditText>(R.id.floorText)

        // Setting On Click Listener
        showButton.setOnClickListener {

            // Getting the user input as text
            val holding = holdingText.text.toString()
            val flat = flatText.text.toString()
            val floor = floorText.text.toString()

            // Build an Intent that opens the next page
            val intent = Intent(this, Flats_InfoActivity::class.java)

            // Attach ALL THREE values to the Intent
            intent.putExtra("HOLDING_KEY", holding)
            intent.putExtra("FLAT_KEY", flat)
            intent.putExtra("FLOOR_KEY", floor)

            startActivity(intent)
        }
    }
}