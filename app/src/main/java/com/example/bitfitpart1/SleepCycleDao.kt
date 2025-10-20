package com.example.bitfitpart1

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface SleepCycleDao {
    @Query("SELECT * FROM sleep_cycles ORDER BY date DESC")
    fun getAll(): Flow<List<SleepCycle>>

    @Insert
    suspend fun insert(sleepCycle: SleepCycle)

    @Query("DELETE FROM sleep_cycles")
    suspend fun deleteAll()
}