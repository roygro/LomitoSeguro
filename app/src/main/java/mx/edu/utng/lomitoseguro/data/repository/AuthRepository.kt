package mx.edu.utng.lomitoseguro.data.repository

import mx.edu.utng.lomitoseguro.data.models.LoginRequest
import mx.edu.utng.lomitoseguro.data.models.RegisterRequest
import mx.edu.utng.lomitoseguro.data.models.Usuario
import mx.edu.utng.lomitoseguro.data.network.ApiService
import javax.inject.Inject

class AuthRepository @Inject constructor(
    private val apiService: ApiService
) {
    suspend fun login(correo: String, contrasena: String): Result<Usuario> {
        return try {
            val response = apiService.login(LoginRequest(correo, contrasena))
            if (response.isSuccessful) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Error: ${response.code()} - ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun register(
        nombre: String,
        correo: String,
        telefono: String,
        contrasena: String
    ): Result<Usuario> {
        return try {
            val response = apiService.register(
                RegisterRequest(nombre, correo, telefono, contrasena)
            )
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