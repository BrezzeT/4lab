package com.example.lab4mobiki.data.repository

import com.example.lab4mobiki.data.api.ApiClient
import com.example.lab4mobiki.data.database.ShipDao
import com.example.lab4mobiki.data.model.Ship
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first

class ShipRepository(private val shipDao: ShipDao) {
    
    fun getAllShips(): Flow<List<Ship>> = shipDao.getAllShips()
    
    suspend fun getShipById(shipId: String): Ship? = shipDao.getShipById(shipId)
    
    suspend fun refreshShips(): Result<Unit> {
        return try {
            val response = ApiClient.apiService.getShips()
            if (response.isSuccessful && response.body() != null) {
                val remoteShips = response.body()!!
                val localCount = shipDao.getShipCount()
                
                // Check if data has changed by comparing counts or content
                if (localCount == 0 || hasDataChanged(remoteShips)) {
                    shipDao.deleteAllShips()
                    shipDao.insertShips(remoteShips)
                }
                Result.success(Unit)
            } else {
                Result.failure(Exception("Failed to fetch ships: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    private suspend fun hasDataChanged(remoteShips: List<Ship>): Boolean {
        val localShips = shipDao.getAllShips().first()
        
        if (localShips.size != remoteShips.size) {
            return true
        }
        
        // Compare by ship_id and some key fields
        val localMap = localShips.associateBy { it.ship_id }
        remoteShips.forEach { remoteShip ->
            val localShip = localMap[remoteShip.ship_id]
            if (localShip == null || localShip != remoteShip) {
                return true
            }
        }
        
        return false
    }
}

