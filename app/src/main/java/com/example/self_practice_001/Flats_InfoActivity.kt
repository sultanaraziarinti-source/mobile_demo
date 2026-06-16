package com.example.self_practice_001

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class Flats_InfoActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        // Read the values that MainActivity sent
        val holding = intent.getStringExtra("HOLDING_KEY") ?: ""
        val flat = intent.getStringExtra("FLAT_KEY") ?: ""
        val floor = intent.getStringExtra("FLOOR_KEY") ?: ""

        // Turn the typed text into numbers (0 if empty / not a number)
        val flatsPerFloor = flat.toIntOrNull() ?: 0
        val floors = floor.toIntOrNull() ?: 0

        // Build the list
        val items = mutableListOf<GridItem>()

        // Holding number shown as the FIRST header inside the grid
        if (holding.isNotBlank()) {
            items.add(GridItem.Header("Holding No: $holding"))
        }

        // Then each floor + its flats
        for (currentFloor in 1..floors) {
            items.add(GridItem.Header("Floor $currentFloor"))
            for (flatNo in 1..flatsPerFloor) {
                items.add(GridItem.Flat(flatNo))
            }
        }

        // Columns = flats per floor (at least 1, or GridLayoutManager crashes)
        val columns = if (flatsPerFloor > 0) flatsPerFloor else 1

        // Create the grid manager
        val manager = GridLayoutManager(this, columns)

        // Headers take the FULL width; flat cells take 1 column each
        manager.spanSizeLookup = object : GridLayoutManager.SpanSizeLookup() {
            override fun getSpanSize(position: Int): Int {
                return if (items[position] is GridItem.Header) columns else 1
            }
        }

        val grid = findViewById<RecyclerView>(R.id.flatGrid)
        grid.layoutManager = manager
        grid.adapter = FlatAdapter(items)

    }
}

