package com.example.myapplication.ai

import com.google.gson.annotations.SerializedName
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

data class GeminiRequest(
    val contents: List<Content>,
    @SerializedName("system_instruction") val systemInstruction: Content? = null
)

data class Content(
    val parts: List<Part>,
    val role: String = "user"
)

data class Part(
    val text: String
)

data class GeminiResponse(
    val candidates: List<Candidate>?,
    val promptFeedback: PromptFeedback? = null
)

data class Candidate(
    val content: Content,
    @SerializedName("finishReason") val finishReason: String?,
    val safetyRatings: List<SafetyRating>? = null
)

data class SafetyRating(
    val category: String?,
    val probability: String?
)

data class PromptFeedback(
    val safetyRatings: List<SafetyRating>? = null
)

interface GeminiApiService {
    @POST("v1beta/models/{model}:generateContent")
    suspend fun generateContent(
        @Path("model") model: String,
        @Query("key") apiKey: String,
        @Body request: GeminiRequest
    ): Response<GeminiResponse>
}

object GeminiClient {
    private const val BASE_URL = "https://generativelanguage.googleapis.com/"
    // Default to latest available flash model for v1beta. If your project lists a different name in ListModels, update here.
    const val DEFAULT_MODEL = "gemini-2.5-flash-lite"
    
    val service: GeminiApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(GeminiApiService::class.java)
    }
}
