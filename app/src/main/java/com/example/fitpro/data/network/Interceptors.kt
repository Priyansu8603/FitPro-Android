package com.example.fitpro.data.network

import com.example.fitpro.data.local.DataStoreManager
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject

//class TraceIdInterceptor : Interceptor {
//    override fun intercept(chain: Interceptor.Chain): Response {
//        val request = chain.request().newBuilder()
//            .addHeader("X-Trace-ID", UUID.randomUUID().toString())
//            .build()
//        return chain.proceed(request)
//    }
//}
//
//class AuthInterceptor(private val tokenProvider: () -> String?) : Interceptor {
//    override fun intercept(chain: Interceptor.Chain): Response {
//        val token = tokenProvider()
//        val request = if (token != null) {
//            chain.request().newBuilder()
//                .addHeader("Authorization", "Bearer $token")
//                .build()
//        } else {
//            chain.request()
//        }
//        return chain.proceed(request)
//    }
//}


class AuthInterceptor @Inject constructor(
    private val dataStoreManager: DataStoreManager
) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val token = runBlocking {
            dataStoreManager.getAccessToken()
        }

        val request = if (token.isNotEmpty()) {
            chain.request()
                .newBuilder()
                .header("Authorization", "Bearer $token")
                .build()
        } else {
            chain.request()
        }

        return chain.proceed(request)
    }
}

