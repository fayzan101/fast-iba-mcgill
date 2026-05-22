package com.example.app.data.repository

import com.example.app.core.common.Result
import com.example.app.data.local.SessionDataStore
import com.example.app.domain.model.UserSession
import com.example.app.domain.repository.AuthRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepositoryImpl @Inject constructor(
    private val sessionDataStore: SessionDataStore,
) : AuthRepository {

    override val session: Flow<UserSession?> = sessionDataStore.session

    override suspend fun isLoggedIn(): Boolean = session.first() != null

    override suspend fun signIn(studentId: String, password: String): Result<UserSession> {
        delay(800)
        return when {
            studentId.isBlank() || password.isBlank() ->
                Result.Error("Please fill in all required fields")
            studentId == DEMO_STUDENT_ID && password == DEMO_PASSWORD -> {
                val user = UserSession(
                    studentId = studentId.trim(),
                    email = "$studentId@university.edu",
                    fullName = "Demo Student",
                )
                sessionDataStore.save(user)
                Result.Success(user)
            }
            else -> Result.Error("Invalid student ID or password")
        }
    }

    override suspend fun signUp(
        studentId: String,
        email: String,
        fullName: String,
        password: String,
    ): Result<UserSession> {
        delay(800)
        if (studentId.isBlank() || email.isBlank() || fullName.isBlank() || password.isBlank()) {
            return Result.Error("Please fill in all required fields")
        }
        if (!email.contains("@")) {
            return Result.Error("Enter a valid university email")
        }
        if (password.length < 8) {
            return Result.Error("Password must be at least 8 characters")
        }
        val user = UserSession(
            studentId = studentId.trim(),
            email = email.trim(),
            fullName = fullName.trim(),
        )
        sessionDataStore.save(user)
        return Result.Success(user)
    }

    override suspend fun sendPasswordReset(email: String): Result<Unit> {
        delay(600)
        return if (email.isBlank() || !email.contains("@")) {
            Result.Error("Enter a valid university email")
        } else {
            Result.Success(Unit)
        }
    }

    override suspend fun signOut() {
        sessionDataStore.clear()
    }

    companion object {
        const val DEMO_STUDENT_ID = "STU001"
        const val DEMO_PASSWORD = "password"
    }
}
