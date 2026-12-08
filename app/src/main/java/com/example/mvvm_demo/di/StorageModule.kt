package com.example.mvvm_demo.di

import com.example.mvvm_demo.data.repository.SecureStorageRepositoryImpl
import com.example.mvvm_demo.domain.repository.SecureStorageRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class StorageModule {

    @Binds
    abstract fun bindSecureStorageRepository(
        impl: SecureStorageRepositoryImpl
    ): SecureStorageRepository
}