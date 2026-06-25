package mx.edu.utng.lomitoseguro.data.repository

import mx.edu.utng.lomitoseguro.data.models.Alerta
import mx.edu.utng.lomitoseguro.data.network.ApiService
import javax.inject.Inject

class AlertaRepository @Inject constructor(
    private val apiService: ApiService
) {
    suspend fun getAlertas(ownerId: Int): Result<List<Alerta>> {
        return try {
            val response = apiService.getAlertas(ownerId)
            if (response.isSuccessful) {
                Result.success(response.body() ?: emptyList())
            } else {
                Result.failure(Exception("Error: ${response.code()} - ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getAlertasNoLeidas(ownerId: Int): Result<List<Alerta>> {
        return try {
            val response = apiService.getAlertasNoLeidas(ownerId)
            if (response.isSuccessful) {
                Result.success(response.body() ?: emptyList())
            } else {
                Result.failure(Exception("Error: ${response.code()} - ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun marcarLeida(id: Int): Result<Unit> {
        return try {
            val response = apiService.marcarAlertaLeida(id)
            if (response.isSuccessful) {
                Result.success(Unit)
            } else {
                Result.failure(Exception("Error: ${response.code()} - ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}