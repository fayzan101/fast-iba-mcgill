package com.example.app.presentation.feature.auth.signup

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.app.core.common.Result
import com.example.app.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SignUpUiState(
    val studentId: String = "",
    val fullName: String = "",
    val email: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val passwordVisible: Boolean = false,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val signUpSuccess: Boolean = false,
)

@HiltViewModel
class SignUpViewModel @Inject constructor(
    private val authRepository: AuthRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(SignUpUiState())
    val uiState: StateFlow<SignUpUiState> = _uiState.asStateFlow()

    fun onStudentIdChange(value: String) = update { copy(studentId = value, errorMessage = null) }
    fun onFullNameChange(value: String) = update { copy(fullName = value, errorMessage = null) }
    fun onEmailChange(value: String) = update { copy(email = value, errorMessage = null) }
    fun onPasswordChange(value: String) = update { copy(password = value, errorMessage = null) }
    fun onConfirmPasswordChange(value: String) = update { copy(confirmPassword = value, errorMessage = null) }
    fun onTogglePasswordVisibility() = update { copy(passwordVisible = !passwordVisible) }

    fun signUp() {
        val state = _uiState.value
        if (state.isLoading) return

        if (state.password != state.confirmPassword) {
            _uiState.update { it.copy(errorMessage = "Passwords do not match") }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            when (
                val result = authRepository.signUp(
                    studentId = state.studentId,
                    email = state.email,
                    fullName = state.fullName,
                    password = state.password,
                )
            ) {
                is Result.Success -> _uiState.update {
                    it.copy(isLoading = false, signUpSuccess = true)
                }
                is Result.Error -> _uiState.update {
                    it.copy(isLoading = false, errorMessage = result.message)
                }
                Result.Loading -> Unit
            }
        }
    }

    fun onSignUpHandled() = update { copy(signUpSuccess = false) }

    private inline fun update(block: SignUpUiState.() -> SignUpUiState) {
        _uiState.update(block)
    }
}
