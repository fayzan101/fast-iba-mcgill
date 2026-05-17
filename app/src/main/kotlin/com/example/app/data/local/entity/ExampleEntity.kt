package com.example.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.app.domain.model.Example

@Entity(tableName = "examples")
data class ExampleEntity(
    @PrimaryKey val id: String,
    val title: String,
)

fun ExampleEntity.toDomain(): Example = Example(id = id, title = title)

fun Example.toEntity(): ExampleEntity = ExampleEntity(id = id, title = title)
