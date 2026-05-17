package com.example.app.domain.usecase

import com.example.app.domain.model.Example
import com.example.app.domain.repository.ExampleRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class GetExamplesUseCaseTest {

    @Test
    fun `invoke returns examples from repository`() = runTest {
        val expected = listOf(Example("1", "Test"))
        val repository = object : ExampleRepository {
            override fun observeExamples() = flowOf(expected)
            override suspend fun refreshExamples() = com.example.app.core.common.Result.Success(Unit)
        }
        val useCase = GetExamplesUseCase(repository)

        assertEquals(expected, useCase().first())
    }
}
