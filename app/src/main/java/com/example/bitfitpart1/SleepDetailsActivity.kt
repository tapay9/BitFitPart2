package com.example.bitfitpart1

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import java.io.File
import java.text.SimpleDateFormat
import java.util.*

class SleepDetailsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sleep_details)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val sleepCycle = intent.getSerializableExtra("sleep_cycle") as SleepCycle

        val imageView = findViewById<ImageView>(R.id.detailImageView)
        val dateView = findViewById<TextView>(R.id.detailDateTextView)
        val hoursView = findViewById<TextView>(R.id.detailHoursTextView)
        val notesView = findViewById<TextView>(R.id.detailNotesTextView)

        val sdf = SimpleDateFormat("MMMM dd, yyyy", Locale.getDefault())
        dateView.text = sdf.format(sleepCycle.date)
        hoursView.text = getString(R.string.hours_slept_format, sleepCycle.hoursSlept)
        notesView.text = sleepCycle.notes

        sleepCycle.imagePath?.let {
            Glide.with(this)
                .load(File(it))
                .into(imageView)
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}