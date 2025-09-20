package com.joelkojma.amphibians.data

import com.joelkojma.amphibians.model.Amphibian
import com.joelkojma.amphibians.network.AmphibianApiService

interface AmphibiansRepository {
    suspend fun getAmphibians(): List<Amphibian>
}

class RemoteAmphibiansRepository (
    private val amphibianApiService: AmphibianApiService
) : AmphibiansRepository {

    override suspend fun getAmphibians(): List<Amphibian> {
        return amphibianApiService.getAmphibians()
    }
}