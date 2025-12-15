package com.example.aplicacionpaseador.data

import com.google.gson.annotations.SerializedName
import okhttp3.MultipartBody
import retrofit2.Response
import retrofit2.http.*

interface ApiService {
    // AUTH
    @POST("auth/walkerlogin")
    suspend fun login(@Body loginRequest: LoginRequest): Response<LoginResponse>

    @POST("auth/walkerregister")
    suspend fun register(@Body registerRequest: RegisterRequest): Response<Unit>

    // DISPONIBILIDAD
    @GET("walkers/availability")  // NUEVO: Para OBTENER disponibilidad
    suspend fun getAvailability(@Header("Authorization") token: String): Response<AvailabilityResponse>

    @POST("walkers/availability")
    suspend fun setAvailability(@Header("Authorization") token: String, @Body availability: AvailabilityRequest): Response<Unit>

    @POST("walkers/photo")
    suspend fun uploadWalkerPhoto(@Header("Authorization") token: String, @Body photo: Any): Response<Unit> // TODO multipart

    // PASEO - Pendientes
    @GET("walks/pending")
    suspend fun getPendingWalks(@Header("Authorization") token: String): Response<List<Walk>>

    @GET("walks/accepted")
    suspend fun getAcceptedWalks(@Header("Authorization") token: String): Response<List<Walk>>

    // PASEO - Acciones
    @POST("walks/{id}/accept")
    suspend fun acceptWalk(@Header("Authorization") token: String, @Path("id") id: Int): Response<Unit>

    @POST("walks/{id}/reject")
    suspend fun rejectWalk(@Header("Authorization") token: String, @Path("id") id: Int): Response<Unit>

    @POST("walks/{id}/start")
    suspend fun startWalk(@Header("Authorization") token: String, @Path("id") id: Int): Response<Unit>

    @POST("walks/{id}/end")
    suspend fun endWalk(@Header("Authorization") token: String, @Path("id") id: Int): Response<Unit>

    // FOTOS de Paseos
    @GET("walks/{id}/photos")
    suspend fun getWalkPhotos(@Header("Authorization") token: String, @Path("id") id: Int): Response<List<String>>

    @Multipart
    @POST("walks/{id}/photo")
    suspend fun uploadWalkPhoto(
        @Header("Authorization") token: String,
        @Path("id") id: Int,
        @Part photo: MultipartBody.Part
    ): Response<Unit>

    // INFORMACIÓN PERSONAL
    @GET("me")
    suspend fun getMe(@Header("Authorization") token: String): Response<UserInfo>

    // TODOS LOS PASEOS
    @GET("walks")
    suspend fun getAllWalks(@Header("Authorization") token: String): Response<List<Walk>>

    // RESEÑAS
    @GET("reviews")
    suspend fun getReviews(@Header("Authorization") token: String): Response<List<Review>>

    @GET("reviews/{id}")
    suspend fun getReview(@Header("Authorization") token: String, @Path("id") id: Int): Response<Review>
}

// MODELOS DE DATOS
data class LoginRequest(
    val email: String,
    val password: String
)

data class LoginResponse(
    @SerializedName("token")
    val accessToken: String
)

data class RegisterRequest(
    val name: String,
    val email: String,
    val password: String,
    val price_hour: String
)

data class AvailabilityRequest(
    @SerializedName("is_available") val isAvailable: Boolean
)

// NUEVO: Modelo para la respuesta de disponibilidad
data class AvailabilityResponse(
    @SerializedName("is_available")
    val isAvailable: Boolean
)

data class UserInfo(
    @SerializedName("name") val name: String?,
    @SerializedName("role") val role: String?
)

// Modelo para paseos
data class Walk(
    @SerializedName("id") val id: Int,
    @SerializedName("pet_id") val petId: Int?,
    @SerializedName("walker_id") val walkerId: Int?,
    @SerializedName("scheduled_at") val scheduledAt: String?,
    @SerializedName("duration_minutes") val durationMinutes: Int?,
    @SerializedName("notes") val notes: String?,
    @SerializedName("status") val status: String?
)

data class Review(
    @SerializedName("id") val id: Int,
    @SerializedName("rating") val rating: Int?,
    @SerializedName("text") val text: String?,
    @SerializedName("walk_id") val walkId: Int?,
    @SerializedName("created_at") val createdAt: String?
)