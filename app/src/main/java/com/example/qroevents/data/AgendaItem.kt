package com.example.qroevents.data

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "agenda",
    foreignKeys = [ForeignKey(
        entity = Concert::class,
        parentColumns = ["id"],
        childColumns = ["concertId"],
        onDelete = ForeignKey.CASCADE
    )],
    indices = [Index(value = ["concertId"], unique = true)]
)
data class AgendaItem(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val concertId: Long
)
