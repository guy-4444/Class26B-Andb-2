package com.guy.mylogger

import android.database.Cursor
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface MinLogDao {
    @Insert
    suspend fun insert(minLog: MinLog)

    @Insert
    fun insertSync(minLog: MinLog): Long

    @Query("SELECT * FROM min_data ORDER BY id ASC")
    suspend fun getAllLogs(): List<MinLog>

    @Query("SELECT * FROM min_data ORDER BY id ASC")
    fun getAllLogsCursor(): Cursor

    @Query("SELECT * FROM min_data WHERE tag = :tag ORDER BY id ASC")
    suspend fun getLogsByTag(tag: String): List<MinLog>

    @Query("SELECT * FROM min_data WHERE tag = :tag ORDER BY id ASC")
    fun getLogsByTagCursor(tag: String): Cursor

    @Query("DELETE FROM min_data")
    suspend fun deleteAllLogs()

    @Query("DELETE FROM min_data")
    fun deleteAllLogsSync(): Int
}
