package com.sarvarbeksarparbayev.major_consulting.viewmodel

import android.util.Log
import android.widget.Toast
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.sarvarbeksarparbayev.major_consulting.data.api.RetrofitInstance
import com.sarvarbeksarparbayev.major_consulting.data.models.LoginRequest
import kotlinx.coroutines.launch

class LoginViewModel : ViewModel() {
    var isLoading by mutableStateOf(false)
    var loginSuccess by mutableStateOf(false)
    var errorMessage by mutableStateOf("")

    fun login(username: String, password: String) {
        viewModelScope.launch {
            try {
                Log.d("Login","Apiga call boldi")
                isLoading = true
                // API ga yuboriladigan model
                val request = LoginRequest(username, password)

                // API chaqirish
                val response = RetrofitInstance.api.login(request)

                if (response.isSuccessful) {
                    // muvaffaqiyatli login
                    loginSuccess = true
                    Log.d("LOGIN", "Success: ${response.body()}")
                } else {
                    errorMessage = response.errorBody().toString()
                    Log.e("LOGIN", "Error: ${response.code()} $errorMessage")
                }

            } catch (e: Exception) {
                Log.e("LOGIN", "Exception: ${e.message}")
//                Toast.makeText(, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
            } finally {
                isLoading = false
            }
        }
    }
}