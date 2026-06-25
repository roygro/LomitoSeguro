package mx.edu.utng.lomitoseguro.data.models

data class Alerta(
    val id: Int,
    val mascotaId: Int,
    val ownerId: Int,
    val tipo: String,
    val mensaje: String,
    val distancia: Int?,
    val leida: Boolean,
    val timestamp: String,
    val mascotaNombre: String? = null
)