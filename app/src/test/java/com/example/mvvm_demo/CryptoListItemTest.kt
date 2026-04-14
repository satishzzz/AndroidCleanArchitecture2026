package com.example.mvvm_demo

import com.example.mvvm_demo.data.remote.CoinPaprikaApi
import kotlinx.coroutines.runBlocking
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import okio.buffer
import okio.source
import org.junit.After
import org.junit.Assert
import org.junit.Before
import org.junit.Test
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class CryptoListItemTest {
    private lateinit var mockWebServer: MockWebServer
    private lateinit var apiService: CoinPaprikaApi

    @Before
    fun setUp() {
        mockWebServer = MockWebServer()
        apiService = Retrofit.Builder()
            .baseUrl(mockWebServer.url("/"))//We will use MockWebServers url
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(CoinPaprikaApi::class.java)
    }

    @Test
    fun `Get Location List Success`() {
        runBlocking {
            enqueueMockResponse("bitcoin_list.json", 200)
            val dataList = apiService.getCoins()
            Assert.assertNotNull(dataList)
//            assert(dataList.isEmpty())
        }
    }

    @After
    fun tearDown() {
        mockWebServer.shutdown()
    }

    /* helper function*/
    private fun enqueueMockResponse(fileName: String, resCode: Int) {
        javaClass.classLoader?.let {
            val inputStream = it.getResourceAsStream(fileName)
            val source = inputStream.source().buffer()
            val mockResponse = MockResponse()
            mockResponse.setBody(source.readString(Charsets.UTF_8))
            mockResponse.setResponseCode(resCode)
            mockWebServer.enqueue(mockResponse)
        }
    }

}