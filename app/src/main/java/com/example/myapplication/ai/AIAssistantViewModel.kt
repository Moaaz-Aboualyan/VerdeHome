package com.example.myapplication.ai

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.BuildConfig
import android.util.Log
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class ChatMessage(
    val text: String,
    val isUser: Boolean,
    val timestamp: Long = System.currentTimeMillis()
)

class AIAssistantViewModel : ViewModel() {
    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages: StateFlow<List<ChatMessage>> = _messages.asStateFlow()
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    
    private val systemContext = """
        You are VerdeHome's AI assistant, helping users manage their smart home energy consumption.
        
        Current Home Data:
        - Energy Saving: +35% (23.5 kWh saved)
        - Energy Goal Progress: 62%
        - Water Goal Progress: 59%
        - Today's Energy Usage: 200 kWh (Cost: $1.67)
        - Today's Water Usage: 850 L (Cost: $3.40)
        - Today's Gas Usage: 2.6 m³ (Cost: $4.05)
        - Solar Generation: 2.1 kWh
        - Peak Usage Time: 6PM-9PM
        
        Active Devices:
        - Living Room: 6 devices (35 kWh) - Lighting (On), Samsung Smart TV (Off), LG Air Conditioner (On), HK Studio (Off), Fan (On)
        - Bedroom 1: 4 devices (10 kWh)
        - Bathroom: 1 device (2 kWh)
        - Bedroom 2: 3 devices (15 kWh)
        - Dining Room: 2 devices (20 kWh)
        - Study Room: 4 devices (17 kWh)
        - Bathroom 2: 1 device (3 kWh)
        
        Recent AI Actions:
        - Reduced AC usage during low occupancy
        - Shifted laundry to low-tariff hour (2AM)
        - Dimmed unused rooms automatically
        
        Active Alerts:
        - Possible leak in Bathroom (unusually high water usage in last 24 hours)
        - Peak Pricing 6PM - 9PM
        
        Provide helpful, concise advice about energy savings, device control, and sustainability. Be friendly and actionable.
    """.trimIndent()
    
    init {
        // Add initial welcome message
        _messages.value = listOf(
            ChatMessage(
                text = "Hi! I'm your VerdeHome AI assistant. I can help you optimize energy usage, control devices, and provide insights about your home's sustainability. What would you like to know?",
                isUser = false
            )
        )
    }
    
    fun sendMessage(userMessage: String) {
        if (userMessage.isBlank()) return
        if (BuildConfig.GOOGLE_CLOUD_API_KEY.isBlank()) {
            _messages.value = _messages.value + ChatMessage(
                "API key is missing. Please add GOOGLE_CLOUD_API_KEY in api_keys.properties and rebuild.",
                isUser = false
            )
            return
        }
        
        // Add user message
        _messages.value = _messages.value + ChatMessage(userMessage, isUser = true)
        
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = GeminiClient.service.generateContent(
                    model = GeminiClient.DEFAULT_MODEL,
                    apiKey = BuildConfig.GOOGLE_CLOUD_API_KEY,
                    request = GeminiRequest(
                        systemInstruction = Content(parts = listOf(Part(systemContext)), role = "system"),
                        contents = listOf(
                            Content(parts = listOf(Part(userMessage)), role = "user")
                        )
                    )
                )
                
                if (response.isSuccessful) {
                    val body = response.body()
                    val aiResponse = body?.candidates?.orEmpty()?.firstOrNull()
                        ?.content?.parts?.firstOrNull()?.text
                        ?: "I'm having trouble responding right now. Please try again."
                    if (body?.promptFeedback != null) {
                        Log.w("AIAssistant", "Prompt feedback: ${body.promptFeedback}")
                    }
                    
                    _messages.value = _messages.value + ChatMessage(aiResponse, isUser = false)
                } else {
                    val errorBody = response.errorBody()?.string()
                    Log.e("AIAssistant", "Gemini error ${response.code()} for model ${GeminiClient.DEFAULT_MODEL}: $errorBody")
                    _messages.value = _messages.value + ChatMessage(
                        "Sorry, I encountered an error (${response.code()}). Please check your API key is enabled for Gemini API and try again.",
                        isUser = false
                    )
                }
            } catch (e: Exception) {
                Log.e("AIAssistant", "Gemini request failed", e)
                _messages.value = _messages.value + ChatMessage(
                    "Sorry, I couldn't connect. Please check your internet connection and API key.",
                    isUser = false
                )
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun clearChat() {
        _messages.value = listOf(
            ChatMessage(
                text = "Chat cleared. How can I help you today?",
                isUser = false
            )
        )
    }
}
