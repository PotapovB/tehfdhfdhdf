package com.example.zd2_1_potapov

import android.content.Context
import androidx.room.*
import androidx.room.Room
import androidx.room.RoomDatabase

@Entity(tableName = "step_entries")
data class StepEntry(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val date: String, // формат: "dd.MM.yyyy"
    val steps: Int
)