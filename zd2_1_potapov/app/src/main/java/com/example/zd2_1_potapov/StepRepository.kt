package com.example.zd2_1_potapov

class StepRepository(private val stepDao: StepDao) {
    suspend fun getAllEntries() = stepDao.getAllEntries()
    suspend fun insert(entry: StepEntry) = stepDao.insert(entry)
    suspend fun delete(entry: StepEntry) = stepDao.delete(entry)
}