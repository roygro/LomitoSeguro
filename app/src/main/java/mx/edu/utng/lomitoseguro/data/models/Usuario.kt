package mx.edu.utng.lomitoseguro.data.models

data class Usuario(
    val id: Int,
    val nombre: String,
    val correo: String,
    val telefono: String?,
    val avatarUrl: String?,
    val temaOscuro: Boolean = false,
    val notificacionesPush: Boolean = true
)