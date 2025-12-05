package com.example.zd2_1_potapov

import androidx.room.*

@Dao
interface StepDao {
    @Query("SELECT * FROM step_entries ORDER BY date DESC")
    suspend fun getAllEntries(): List<StepEntry>

    @Insert
    suspend fun insert(entry: StepEntry)

    @Delete
    suspend fun delete(entry: StepEntry)
}