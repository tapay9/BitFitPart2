package com.example.bitfitpart1

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private val sleepCycles = mutableListOf<SleepCycle>()
    private lateinit var sleepRecyclerView: RecyclerView
    private lateinit var sleepCycleAdapter: SleepCycleAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        sleepRecyclerView = findViewById(R.id.sleepCycles)
        sleepCycleAdapter = SleepCycleAdapter(sleepCycles)

        sleepRecyclerView.adapter = sleepCycleAdapter
        sleepRecyclerView.layoutManager = LinearLayoutManager(this)

        lifecycleScope.launch {
            (application as SleepApplication).db.sleepCycleDao().getAll().collect {
                sleepCycles.clear()
                sleepCycles.addAll(it)
                sleepCycleAdapter.notifyDataSetChanged()
            }
        }

        val addSleepCycleButton = findViewById<FloatingActionButton>(R.id.addSleepCyclebutton)
        addSleepCycleButton.setOnClickListener {
            val intent = Intent(this, AddSleepCycleActivity::class.java)
            startActivity(intent)
        }
    }
}