package com.example.moolasphereapp.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface EnvelopeDao {
    @Insert
    suspend fun insertEnvelope(envelope: Envelope)

    @Query("SELECT * FROM envelopes")
    suspend fun getAllEnvelopes(): List<Envelope>
}




