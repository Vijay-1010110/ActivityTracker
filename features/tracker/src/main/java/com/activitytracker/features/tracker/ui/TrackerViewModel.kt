package com.activitytracker.features.tracker.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.activitytracker.core.model.Session
import com.activitytracker.data.repository.AiRepository
import com.activitytracker.domain.usecase.StartSessionUseCase
import com.activitytracker.domain.usecase.StopSessionUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TrackerViewModel @Inject constructor(
    private val startSessionUseCase: StartSessionUseCase,
    private val stopSessionUseCase: StopSessionUseCase,
    private val aiRepository: AiRepository
) : ViewModel() {

    private val _suggestedCategory = MutableStateFlow<String?>(null)
    val suggestedCategory = _suggestedCategory.asStateFlow()

    init {
        viewModelScope.launch {
            _suggestedCategory.value = aiRepository.suggestCategory(System.currentTimeMillis())
        }
    }

    private val _activeSession = MutableStateFlow<Session?>(null)
    val activeSession = _activeSession.asStateFlow()

    fun startTracking(categoryId: String) {
        viewModelScope.launch {
            val session = startSessionUseCase(
                userId = "test_user", // Placeholder
                categoryId = categoryId
            )
            _activeSession.value = session
        }
    }

    fun stopTracking() {
        viewModelScope.launch {
            val current = _activeSession.value ?: return@launch
            stopSessionUseCase(current.id)
            _activeSession.value = null
        }
    }
}
