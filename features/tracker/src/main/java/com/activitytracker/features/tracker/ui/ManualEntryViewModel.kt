package com.activitytracker.features.tracker.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.activitytracker.core.model.SessionType
import com.activitytracker.domain.usecase.StartSessionUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ManualEntryViewModel @Inject constructor(
    private val startSessionUseCase: StartSessionUseCase
) : ViewModel() {

    private val _categoryId = MutableStateFlow("")
    val categoryId = _categoryId.asStateFlow()

    private val _isSaved = MutableStateFlow(false)
    val isSaved = _isSaved.asStateFlow()

    fun onCategoryChanged(id: String) {
        _categoryId.value = id
    }

    fun saveManualEntry(startTs: Long, endTs: Long) {
        viewModelScope.launch {
            startSessionUseCase(
                userId = "test_user",
                categoryId = _categoryId.value,
                type = SessionType.MANUAL,
                metadata = mapOf("manual" to "true")
            ).also { session ->
                // In a real implementation, we'd update the session with endTs immediately
                // or have a specific CreateManualSessionUseCase
                _isSaved.value = true
            }
        }
    }
}
