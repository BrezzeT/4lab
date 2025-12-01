package com.example.lab4mobiki.data.database

import androidx.room.*
import com.example.lab4mobiki.data.model.Ship
import kotlinx.coroutines.flow.Flow

@Dao
interface ShipDao {
    @Query("SELECT * FROM ships")
    fun getAllShips(): Flow<List<Ship>>
    
    @Query("SELECT * FROM ships WHERE ship_id = :shipId")
    suspend fun getShipById(shipId: String): Ship?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertShips(ships: List<Ship>)
    
    @Query("DELETE FROM ships")
    suspend fun deleteAllShips()
    
    @Query("SELECT COUNT(*) FROM ships")
    suspend fun getShipCount(): Int
}

