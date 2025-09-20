package com.joelkojma.amphibians

import com.joelkojma.amphibians.data.AmphibiansRepository
import com.joelkojma.amphibians.data.AppContainer
import com.joelkojma.amphibians.data.RemoteAmphibiansRepository
import com.joelkojma.amphibians.network.AmphibianApiService
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

object TestAppContainer {

    private val baseUrl =
        "https://android-kotlin-fun-mars-server.appspot.com/"

    /**
     * Use the Retrofit builder to build a retrofit object using a kotlinx.serialization converter
     */
    val retrofit = Retrofit.Builder()
        .addConverterFactory(Json.asConverterFactory("application/json".toMediaType()))
        .baseUrl(baseUrl)
        .build()

//    private val retrofitAmphibianService: AmphibianApiService by lazy {
//        retrofit.create(AmphibianApiService::class.java)
//    }

}