package mx.edu.utng.lomitoseguro.data.models

data class Mascota(
    val id: Int = 0,
    val nombre: String,
    val especie: String, // "PERRO" o "GATO"
    val raza: String?,
    val edad: Int,
    val color: String?,
    val peso: Double?,
    val fotoUrl: String?,
    val distanciaAlerta: Int = 50,
    val estado: String = "EN_CASA", // "PERDIDA", "ENCONTRADA", "EN_CASA"
    val activa: Boolean = true,
    val ownerId: Int,
    val ultimaUbicacionLat: Double? = null,
    val ultimaUbicacionLng: Double? = null
)