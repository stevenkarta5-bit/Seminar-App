package com.example.seminarapp.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface ParticipantDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(participant: Participant): Long

    @Query("SELECT * FROM participants WHERE name = :name AND email = :email LIMIT 1")
    suspend fun findParticipant(name: String, email: String): Participant?

    @Query("SELECT COUNT(*) FROM participants")
    suspend fun countParticipants(): Int

    @Query("SELECT * FROM participants")
    suspend fun getAllParticipants(): List<Participant>
}
