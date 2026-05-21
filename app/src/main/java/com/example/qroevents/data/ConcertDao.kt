package com.example.qroevents.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update

@Dao
interface ConcertDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(concert: Concert): Long

    @Update
    suspend fun update(concert: Concert)

    @Delete
    suspend fun delete(concert: Concert)

    @Query("SELECT * FROM concerts ORDER BY date ASC")
    suspend fun getAll(): List<Concert>

    @Query("SELECT * FROM concerts WHERE id = :id")
    suspend fun getById(id: Long): Concert?

    @Query("""
        SELECT * FROM concerts
        WHERE artist LIKE '%' || :q || '%'
           OR venue  LIKE '%' || :q || '%'
           OR city   LIKE '%' || :q || '%'
           OR date   LIKE '%' || :q || '%'
        ORDER BY date ASC
    """)
    suspend fun search(q: String): List<Concert>

    @Query("SELECT COUNT(*) FROM concerts")
    suspend fun count(): Int

    // Agenda
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addToAgenda(item: AgendaItem): Long

    @Query("DELETE FROM agenda WHERE concertId = :concertId")
    suspend fun removeFromAgenda(concertId: Long)

    @Query("SELECT EXISTS(SELECT 1 FROM agenda WHERE concertId = :concertId)")
    suspend fun isInAgenda(concertId: Long): Boolean

    @Query("""
        SELECT c.* FROM concerts c
        INNER JOIN agenda a ON a.concertId = c.id
        ORDER BY c.date ASC
    """)
    suspend fun getAgenda(): List<Concert>
}
