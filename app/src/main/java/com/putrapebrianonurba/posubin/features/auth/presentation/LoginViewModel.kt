package com.putrapebrianonurba.posubin.features.auth.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.putrapebrianonurba.posubin.core.constants.NetworkErrors
import com.putrapebrianonurba.posubin.core.utils.common.Resource
import com.putrapebrianonurba.posubin.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    // UI STATE
    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState = _uiState.asStateFlow()

    // MAIN FUNCTIONALITY
    fun performLogin() {
        val values = uiState.value
        if (!inputCheck(values.username, values.password)) return

        viewModelScope.launch {
            authRepository.login(values.username, values.password).collect { result ->
                    when(result) {
                        is Resource.NoInternet -> {
                            _uiState.update { it.copy(isNoInternet = result.noInternet) }
                        }
                        is Resource.Error -> {
                            _uiState.update {
                                it.copy(errorMessage = result.message)
                            }
                        }
                        is Resource.Loading -> {
                            _uiState.update { it.copy(isLoading = result.isLoading) }
                        }
                        is Resource.Success -> {
                            result.data?.user?.let { user ->
                                _uiState.update {
                                    it.copy(role = user.role)
                                }
                            }
                        }
                    }
            }
        }
    }

    private fun inputCheck(
        username: String,
        password: String
    ): Boolean {
        if (username.isBlank() || password.isBlank()) {
            _uiState.update { it.copy(errorMessage = NetworkErrors.INVALID_USERNAME_OR_PASSWORD.message) }
            return false
        }
        return true
    }

    // FUNCTIONALITY
    fun onUsernameChange(value: String) {
        _uiState.update {
            it.copy(username = value)
        }
    }

    fun onPasswordChange(value: String) {
        _uiState.update {
            it.copy(password = value)
        }
    }

    fun resetErrorMessage() {
        _uiState.update { it.copy(errorMessage = null) }
    }
}