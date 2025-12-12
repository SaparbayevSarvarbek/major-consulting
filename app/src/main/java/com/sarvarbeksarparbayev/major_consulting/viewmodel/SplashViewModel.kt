package com.sarvarbeksarparbayev.major_consulting.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SplashViewModel : ViewModel() {

    fun navigateToLogin(onComplete: () -> Unit) {
        viewModelScope.launch {
            delay(2000) // 2 seconds
            onComplete()
        }
    }
}