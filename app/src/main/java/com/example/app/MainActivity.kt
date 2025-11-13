package com.example.app
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.test2.R

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView: RecyclerView = findViewById(R.id.recyclerFlights)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val sampleFlights = listOf(
            Flight("Indigo", "DEL → BLR", "04h 15m", "7,319"),
            Flight("vistara", "DEL → BLR", "04h 39m", "7,500"),
            Flight("spicejet", "DEL → BLR", "05h 30m", "7,500"),
            Flight("indigo", "DEL → BLR", "06h 40m", "7,500"),
            Flight("emarat", "DEL → BLR", "03h 30m", "7,500"),
            Flight("indigo", "DEL → BLR", "04h 30m", "7,500")
        )

        recyclerView.adapter = FlightAdapter(sampleFlights)
    }
}
