package mx.edu.utng.lomitoseguro.data.repository

import mx.edu.utng.lomitoseguro.data.models.Mascota
import mx.edu.utng.lomitoseguro.data.models.UbicacionRequest
import mx.edu.utng.lomitoseguro.data.network.ApiService
import javax.inject.Inject

class MascotaRepository @Inject constructor(
    private val apiService: ApiService
) {
    suspend fun getMascotas(ownerId: Int): Result<List<Mascota>> {
        return try {
            val response = apiService.getMascotas(ownerId)
            if (response.isSuccessful) {
                Result.success(response.body() ?: emptyList())
            } else {
                Result.failure(Exception("Error: ${response.code()} - ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun createMascota(mascota: Mascota): Result<Mascota> {
        return try {
            val response = apiService.createMascota(mascota)
            if (response.isSuccessful) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Error: ${response.code()} - ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updateMascota(id: Int, mascota: Mascota): Result<Mascota> {
        return try {
            val response = apiService.updateMascota(id, mascota)
            if (response.isSuccessful) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Error: ${response.code()} - ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun deleteMascota(id: Int): Result<Unit> {
        return try {
            val response = apiService.deleteMascota(id)
            if (response.isSuccessful) {
                Result.success(Unit)
            } else {
                Result.failure(Exception("Error: ${response.code()} - ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updateUbicacion(id: Int, lat: Double, lng: Double): Result<Mascota> {
        return try {
            val response = apiService.updateUbicacion(id, UbicacionRequest(lat, lng))
            if (response.isSuccessful) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Error: ${response.code()} - ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}