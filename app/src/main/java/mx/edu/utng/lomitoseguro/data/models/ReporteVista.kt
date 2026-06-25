package mx.edu.utng.lomitoseguro.data.models

data class ReporteVista(
    val id: Int,
    val mascotaId: Int,
    val reportadoPorId: Int?,
    val latitud: Double,
    val longitud: Double,
    val direccion: String?,
    val timestamp: String,
    val confirmado: Boolean = false,
    val reportadoPorNombre: String? = null
)