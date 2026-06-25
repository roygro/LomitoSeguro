package mx.edu.utng.lomitoseguro.data.network

import mx.edu.utng.lomitoseguro.data.models.*
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    // ============ HEALTH ============
    @GET("api/health")
    suspend fun getHealth(): Response<Map<String, String>>

    // ============ AUTH ============
    @POST("api/auth/login")
    suspend fun login(@Body request: LoginRequest): Response<Usuario>

    @POST("api/auth/register")
    suspend fun register(@Body request: RegisterRequest): Response<Usuario>

    @GET("api/auth/profile/{id}")
    suspend fun getProfile(@Path("id") id: Int): Response<Usuario>

    @PUT("api/auth/profile/{id}")
    suspend fun updateProfile(
        @Path("id") id: Int,
        @Body request: UpdateProfileRequest
    ): Response<Usuario>

    @DELETE("api/auth/profile/{id}")
    suspend fun deleteAccount(@Path("id") id: Int): Response<Unit>

    // ============ MASCOTAS ============
    @GET("api/mascotas")
    suspend fun getMascotas(@Query("ownerId") ownerId: Int): Response<List<Mascota>>

    @GET("api/mascotas/{id}")
    suspend fun getMascotaById(@Path("id") id: Int): Response<Mascota>

    @GET("api/mascotas/estado")
    suspend fun getMascotasByEstado(@Query("estado") estado: String): Response<List<Mascota>>

    @POST("api/mascotas")
    suspend fun createMascota(@Body mascota: Mascota): Response<Mascota>

    @PUT("api/mascotas/{id}")
    suspend fun updateMascota(
        @Path("id") id: Int,
        @Body mascota: Mascota
    ): Response<Mascota>

    @DELETE("api/mascotas/{id}")
    suspend fun deleteMascota(@Path("id") id: Int): Response<Unit>

    @PUT("api/mascotas/{id}/ubicacion")
    suspend fun updateUbicacion(
        @Path("id") id: Int,
        @Body ubicacion: UbicacionRequest
    ): Response<Mascota>

    // ============ REPORTES ============
    @POST("api/reportes")
    suspend fun reportarVista(@Body reporte: ReporteRequest): Response<ReporteVista>

    @GET("api/reportes/mascota/{mascotaId}")
    suspend fun getReportesByMascota(
        @Path("mascotaId") mascotaId: Int
    ): Response<List<ReporteVista>>

    @PUT("api/reportes/{id}/confirmar")
    suspend fun confirmarReporte(@Path("id") id: Int): Response<Unit>

    // ============ ALERTAS ============
    @GET("api/alertas")
    suspend fun getAlertas(@Query("ownerId") ownerId: Int): Response<List<Alerta>>

    @GET("api/alertas/no-leidas")
    suspend fun getAlertasNoLeidas(@Query("ownerId") ownerId: Int): Response<List<Alerta>>

    @PUT("api/alertas/{id}/leida")
    suspend fun marcarAlertaLeida(@Path("id") id: Int): Response<Unit>

    @PUT("api/alertas/leidas/{ownerId}")
    suspend fun marcarTodasLeidas(@Path("ownerId") ownerId: Int): Response<Unit>

    // ============ REFUGIOS ============
    @GET("api/refugios")
    suspend fun getRefugios(): Response<List<Refugio>>

    @GET("api/refugios/{id}")
    suspend fun getRefugioById(@Path("id") id: Int): Response<Refugio>
}