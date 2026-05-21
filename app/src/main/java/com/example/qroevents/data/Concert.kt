package com.example.qroevents.data


import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "concerts")
data class Concert(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val artist: String,
    val date: String,
    val venue: String,
    val city: String,
    val time: String = "",
    val description: String = "",
    val imageUrl: String = ""
)
