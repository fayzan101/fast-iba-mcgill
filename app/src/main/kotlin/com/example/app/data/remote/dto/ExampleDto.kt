package com.example.app.data.remote.dto

import com.example.app.domain.model.Example

data class ExampleDto(
    val id: String,
    val title: String,
)

fun ExampleDto.toDomain(): Example = Example(id = id, title = title)
