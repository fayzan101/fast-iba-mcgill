package com.example.app.domain.repository

import com.example.app.core.common.Result
import com.example.app.domain.model.UserSession
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    val session: Flow<UserSession?>
    suspend fun isLoggedIn(): Boolean
    suspend fun signIn(studentId: String, password: String): Result<UserSession>
    suspend fun signUp(
        studentId: String,
        email: String,
        fullName: String,
        password: String,
    ): Result<UserSession>
    suspend fun sendPasswordReset(email: String): Result<Unit>
    suspend fun signOut()
}
