package com.example.app.di

import com.example.app.data.repository.AuthRepositoryImpl
import com.example.app.data.repository.ExampleRepositoryImpl
import com.example.app.domain.repository.AuthRepository
import com.example.app.domain.repository.ExampleRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindExampleRepository(impl: ExampleRepositoryImpl): ExampleRepository

    @Binds
    @Singleton
    abstract fun bindAuthRepository(impl: AuthRepositoryImpl): AuthRepository
}
