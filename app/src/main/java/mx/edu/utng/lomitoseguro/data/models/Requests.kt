package mx.edu.utng.lomitoseguro.data.models

data class LoginRequest(
    val correo: String,
    val contrasena: String
)

data class RegisterRequest(
    val nombre: String,
    val correo: String,
    val telefono: String,
    val contrasena: String
)

data class UpdateProfileRequest(
    val nombre: String?,
    val telefono: String?,
    val avatarUrl: String?,
    val temaOscuro: Boolean?,
    val notificacionesPush: Boolean?
)

data class UbicacionRequest(
    val lat: Double,
    val lng: Double
)

data class ReporteRequest(
    val mascota_id: Int,
    val reportado_por_id: Int?,
    val latitud: Double,
    val longitud: Double,
    val direccion: String?
)