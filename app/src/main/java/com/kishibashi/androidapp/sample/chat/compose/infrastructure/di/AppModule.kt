package com.kishibashi.androidapp.sample.chat.compose.infrastructure.di

import com.kishibashi.androidapp.sample.chat.compose.data.auth.LoginRepository
import com.kishibashi.androidapp.sample.chat.compose.data.auth.LoginRepositoryImpl
import com.kishibashi.androidapp.sample.chat.compose.data.auth.local.LocalLoginDataSource
import com.kishibashi.androidapp.sample.chat.compose.data.auth.local.LocalLoginDataSourceImpl
import com.kishibashi.androidapp.sample.chat.compose.data.auth.remote.RemoteAuthDataSource
import com.kishibashi.androidapp.sample.chat.compose.data.auth.remote.RemoteAuthDataSourceImpl
import com.kishibashi.androidapp.sample.chat.compose.data.auth.remote.RemoteUserDataSource
import com.kishibashi.androidapp.sample.chat.compose.data.auth.remote.RemoteUserDataSourceImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
interface AppModule {

    @Binds
    @Singleton
    fun bindRemoteAuthDataSource(impl: RemoteAuthDataSourceImpl): RemoteAuthDataSource

    @Binds
    @Singleton
    fun bindRemoteUserDataSource(impl: RemoteUserDataSourceImpl): RemoteUserDataSource

    @Binds
    @Singleton
    fun bindLocalLoginDataSource(impl: LocalLoginDataSourceImpl): LocalLoginDataSource

    @Binds
    @Singleton
    fun bindLoginRepository(impl: LoginRepositoryImpl): LoginRepository
}
