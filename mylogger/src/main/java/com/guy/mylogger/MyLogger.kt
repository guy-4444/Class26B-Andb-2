package com.guy.mylogger

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

object MyLogger {
    private lateinit var database: AppDatabase

    fun init(context: Context) {
        database = AppDatabase.getDatabase(context)
    }

    suspend fun log(tag: String, message: String) = withContext(Dispatchers.IO) {
        database.minLogDao().insert(MinLog(tag = tag, message = message, time = System.currentTimeMillis()))
    }

    suspend fun getAllLogs(): List<MinLog> = withContext(Dispatchers.IO) {
        database.minLogDao().getAllLogs()
    }

    suspend fun getLogsByTag(tag: String): List<MinLog> = withContext(Dispatchers.IO) {
        database.minLogDao().getLogsByTag(tag)
    }

    suspend fun deleteAllLogs() = withContext(Dispatchers.IO) {
        database.minLogDao().deleteAllLogs()
    }
}
