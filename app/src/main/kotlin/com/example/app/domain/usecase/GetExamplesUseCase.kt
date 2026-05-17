package com.example.app.domain.usecase

import com.example.app.domain.model.Example
import com.example.app.domain.repository.ExampleRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetExamplesUseCase @Inject constructor(
    private val repository: ExampleRepository,
) {
    operator fun invoke(): Flow<List<Example>> = repository.observeExamples()
}
