package com.guy.mylogger

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "min_data")
data class MinLog(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val tag: String,

    val message: String,

    @ColumnInfo(name = "ts")
    val time: Long
)