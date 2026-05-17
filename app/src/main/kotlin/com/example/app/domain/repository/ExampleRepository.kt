package com.example.app.domain.repository

import com.example.app.core.common.Result
import com.example.app.domain.model.Example
import kotlinx.coroutines.flow.Flow

interface ExampleRepository {
    fun observeExamples(): Flow<List<Example>>
    suspend fun refreshExamples(): Result<Unit>
}
