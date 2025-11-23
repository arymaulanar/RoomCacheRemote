package com.paopeye.remote.interceptor

import android.content.Context
import com.google.gson.Gson
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object Network {
    fun getOkHttpClient(
        networkTimeout: Long = 60L
    ): OkHttpClient {
        return OkHttpClient.Builder().apply {
            hostnameVerifier(hostnameVerifier = { _, _ -> true })
            addInterceptor(getHttpLoggingInterceptor())
            readTimeout(networkTimeout, TimeUnit.SECONDS)
            connectTimeout(networkTimeout, TimeUnit.SECONDS)
        }.build()
    }

    fun getRetrofit(
        baseUrl: String,
        okHttpClient: OkHttpClient
    ): Retrofit {
        return Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    private fun getHttpLoggingInterceptor(): HttpLoggingInterceptor {
        val httpLogInterceptor = HttpLoggingInterceptor()
        httpLogInterceptor.level = HttpLoggingInterceptor.Level.BODY
        return httpLogInterceptor
    }
}
