package com.example.app.data.repository

import com.example.app.core.common.Result
import com.example.app.domain.model.Example
import com.example.app.domain.repository.ExampleRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ExampleRepositoryImpl @Inject constructor() : ExampleRepository {
    override fun observeExamples(): Flow<List<Example>> = flowOf(emptyList())

    override suspend fun refreshExamples(): Result<Unit> = Result.Success(Unit)
}
