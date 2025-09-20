package com.joelkojma.amphibians

import com.joelkojma.amphibians.network.AmphibianApiService
import kotlinx.coroutines.test.runTest
import org.junit.Test

class AmphibianRemoteTests {

    @Test
    fun retrofitApiServiceTest_getAmphibians_verifyAmphibiansList() = runTest {
        val amphibianApiService: AmphibianApiService = TestAppContainer.retrofit.create(AmphibianApiService::class.java)
        val amphibians = amphibianApiService.getAmphibians()
        assert(amphibians.isNotEmpty())
        assert(amphibians.size > 5)
        println("Amphibians: $amphibians")

    }
}