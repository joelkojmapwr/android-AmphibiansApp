package com.joelkojma.amphibians.network

import com.joelkojma.amphibians.model.Amphibian
import retrofit2.http.GET

interface AmphibianApiService {
    @GET("amphibians")
    suspend fun getAmphibians(): List<Amphibian>
}