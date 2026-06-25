package mx.edu.utng.lomitoseguro.data.models

data class Refugio(
    val id: Int,
    val nombre: String,
    val direccion: String?,
    val telefono: String?,
    val horarios: String?,
    val videoUrl: String?,
    val logoUrl: String?
)