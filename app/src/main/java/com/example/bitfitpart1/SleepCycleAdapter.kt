package com.example.bitfitpart1

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import java.io.File
import java.text.SimpleDateFormat
import java.util.*

class SleepCycleAdapter(private val sleepCycles: List<SleepCycle>) : RecyclerView.Adapter<SleepCycleAdapter.ViewHolder>() {

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView), View.OnClickListener {
        val dateTextView: TextView = itemView.findViewById(R.id.sleepDate)
        val hoursTextView: TextView = itemView.findViewById(R.id.hoursSlept)
        val notesTextView: TextView = itemView.findViewById(R.id.sleepNotes)
        val sleepImageView: ImageView = itemView.findViewById(R.id.sleepImage)

        init {
            itemView.setOnClickListener(this)
        }

        override fun onClick(v: View?) {
            val position = adapterPosition
            if (position != RecyclerView.NO_POSITION) {
                val sleepCycle = sleepCycles[position]
                val intent = Intent(itemView.context, SleepDetailsActivity::class.java)
                intent.putExtra("sleep_cycle", sleepCycle)
                itemView.context.startActivity(intent)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val context = parent.context
        val inflater = LayoutInflater.from(context)
        val sleepCycleView = inflater.inflate(R.layout.sleep_cycle_item, parent, false)
        return ViewHolder(sleepCycleView)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val sleepCycle = sleepCycles[position]

        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        holder.dateTextView.text = sdf.format(sleepCycle.date)
        holder.hoursTextView.text = holder.itemView.context.getString(R.string.hours_slept_format, sleepCycle.hoursSlept)
        holder.notesTextView.text = sleepCycle.notes

        sleepCycle.imagePath?.let {
            Glide.with(holder.itemView)
                .load(File(it))
                .centerCrop()
                .into(holder.sleepImageView)
        }
    }

    override fun getItemCount(): Int {
        return sleepCycles.size
    }
}