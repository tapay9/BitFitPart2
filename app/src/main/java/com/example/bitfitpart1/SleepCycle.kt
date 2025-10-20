package com.example.bitfitpart1

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import java.io.Serializable
import java.util.Date

@Entity(tableName = "sleep_cycles")
data class SleepCycle(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    @ColumnInfo(name = "date") val date: Date,
    @ColumnInfo(name = "hours_slept") val hoursSlept: Double,
    @ColumnInfo(name = "notes") val notes: String?,
    @ColumnInfo(name = "image_path") val imagePath: String?
) : Serializable