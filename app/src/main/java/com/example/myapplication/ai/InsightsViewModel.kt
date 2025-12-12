package com.example.myapplication.ai

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.BuildConfig
import android.util.Log
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class InsightsViewModel : ViewModel() {
    private val _insight = MutableStateFlow<String?>(null)
    val insight: StateFlow<String?> = _insight.asStateFlow()
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    
    private val insightPrompt = """
        You are VerdeHome's AI insights generator. Based on the current home energy data, provide ONE brief, actionable insight in 15 words or less.
        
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
        
        Give a single, concise insight that helps save energy or money. No greetings, no punctuation at the end.
    """.trimIndent()
    
    init {
        fetchInsight()
    }
    
    fun fetchInsight() {
        if (BuildConfig.GOOGLE_CLOUD_API_KEY.isBlank()) {
            _insight.value = "API key missing. Configure api_keys.properties"
            return
        }
        
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = GeminiClient.service.generateContent(
                    model = GeminiClient.DEFAULT_MODEL,
                    apiKey = BuildConfig.GOOGLE_CLOUD_API_KEY,
                    request = GeminiRequest(
                        systemInstruction = Content(parts = listOf(Part(insightPrompt)), role = "system"),
                        contents = listOf(
                            Content(parts = listOf(Part("Generate one energy insight now")), role = "user")
                        )
                    )
                )
                
                if (response.isSuccessful) {
                    val body = response.body()
                    val generatedInsight = body?.candidates?.orEmpty()?.firstOrNull()
                        ?.content?.parts?.firstOrNull()?.text
                        ?.trim()
                        ?: "Peak usage at 6PM-9PM. Shift laundry after 10PM"
                    
                    _insight.value = generatedInsight
                } else {
                    val errorBody = response.errorBody()?.string()
                    Log.e("InsightsViewModel", "Gemini error ${response.code()}: $errorBody")
                    _insight.value = "Peak usage at 6PM-9PM. Shift laundry after 10PM"
                }
            } catch (e: Exception) {
                Log.e("InsightsViewModel", "Insight fetch failed", e)
                _insight.value = "Peak usage at 6PM-9PM. Shift laundry after 10PM"
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun refreshInsight() {
        fetchInsight()
    }
}
