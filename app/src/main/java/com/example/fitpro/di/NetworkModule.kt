package com.example.fitpro.di


import com.example.fitpro.data.network.ApiService
import com.example.fitpro.data.network.AuthAuthenticator
import com.example.fitpro.data.network.AuthInterceptor
import com.example.fitpro.data.network.CatalogApiService
import com.example.fitpro.data.network.RefreshApiService
import com.example.fitpro.data.network.SupplementsApiService
import com.example.fitpro.utils.Constants
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Named
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    /* ---------------- LOGGING ---------------- */

    @Provides
    @Singleton
    fun provideLoggingInterceptor(): HttpLoggingInterceptor =
        HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

    /* ----------- REFRESH CLIENT (NO AUTH) ----------- */

    @Provides
    @Singleton
    @Named("refreshClient")
    fun provideRefreshOkHttp(
        logging: HttpLoggingInterceptor
    ): OkHttpClient =
        OkHttpClient.Builder()
            .addInterceptor(logging)
            .build()

    @Provides
    @Singleton
    @Named("refreshRetrofit")
    fun provideRefreshRetrofit(
        @Named("refreshClient") client: OkHttpClient
    ): Retrofit =
        Retrofit.Builder()
            .baseUrl(Constants.BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

    @Provides
    @Singleton
    fun provideRefreshApiService(
        @Named("refreshRetrofit") retrofit: Retrofit
    ): RefreshApiService =
        retrofit.create(RefreshApiService::class.java)

    /* ----------- MAIN CLIENT (WITH AUTH) ----------- */

    @Provides
    @Singleton
    fun provideMainOkHttp(
        authInterceptor: AuthInterceptor,
        authAuthenticator: AuthAuthenticator,
        logging: HttpLoggingInterceptor
    ): OkHttpClient =
        OkHttpClient.Builder()
            .addInterceptor(authInterceptor)
            .authenticator(authAuthenticator)
            .addInterceptor(logging)
            .build()

    @Provides
    @Singleton
    fun provideRetrofit(
        okHttpClient: OkHttpClient
    ): Retrofit =
        Retrofit.Builder()
            .baseUrl(Constants.BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

    @Provides
    @Singleton
    fun provideApiService(retrofit: Retrofit): ApiService =
        retrofit.create(ApiService::class.java)

    @Provides
    @Singleton
    fun provideCatalogApi(retrofit: Retrofit): CatalogApiService =
        retrofit.create(CatalogApiService::class.java)

    @Provides
    @Singleton
    fun provideSupplementsApi(retrofit: Retrofit): SupplementsApiService =
        retrofit.create(SupplementsApiService::class.java)


}
