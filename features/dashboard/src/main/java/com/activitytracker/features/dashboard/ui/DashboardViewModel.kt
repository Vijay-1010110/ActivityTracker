package com.activitytracker.features.dashboard.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.activitytracker.core.model.Session
import com.activitytracker.data.repository.AiRepository
import com.activitytracker.data.repository.SessionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val repository: SessionRepository,
    private val aiRepository: AiRepository
) : ViewModel() {

    val sessions: StateFlow<List<Session>> = repository.observeAll()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    private val _aiSummary = MutableStateFlow<String?>(null)
    val aiSummary = _aiSummary.asStateFlow()

    private val _isGenerating = MutableStateFlow(false)
    val isGenerating = _isGenerating.asStateFlow()

    fun generateSummary() {
        viewModelScope.launch {
            _isGenerating.value = true
            val currentSessions = sessions.value
            _aiSummary.value = aiRepository.generateSummary(currentSessions)
            _isGenerating.value = false
        }
    }
}
