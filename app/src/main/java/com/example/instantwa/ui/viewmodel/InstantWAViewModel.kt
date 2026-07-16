package com.example.instantwa.ui.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class InstantWAViewModel : ViewModel() {
    private val _phoneNumber = MutableStateFlow("")
    val phoneNumber: StateFlow<String> = _phoneNumber.asStateFlow()

    private val _message = MutableStateFlow("")
    val message: StateFlow<String> = _message.asStateFlow()

    private val _templates = MutableStateFlow(listOf<String>())
    val templates: StateFlow<List<String>> = _templates.asStateFlow()

    fun updatePhoneNumber(number: String) {
        _phoneNumber.value = number
    }

    fun updateMessage(message: String) {
        _message.value = message
    }

    fun addTemplate(template: String) {
        if (template.isNotBlank() && !_templates.value.contains(template)) {
            _templates.value = _templates.value + template
        }
    }
}
