package com.prabirkundu.androidtesting_mvvm

import com.prabirkundu.androidtesting_mvvm.api.ProductAPI
import kotlinx.coroutines.test.runTest
import mockwebserver3.MockResponse
import mockwebserver3.MockWebServer
import org.junit.After
import org.junit.Assert
import org.junit.Before
import org.junit.Test
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create

class ProductAPITest {

    lateinit var mockWebServer: MockWebServer
    lateinit var productAPI: ProductAPI

    @Before
    fun setUp(){
        mockWebServer = MockWebServer()
        mockWebServer.start()
        productAPI = Retrofit.Builder()
            .baseUrl(mockWebServer.url("/").toString())
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ProductAPI::class.java)
    }

    @Test
    fun testGetProducts() = runTest(){
        val mockResponse = MockResponse.Builder().body("[]").build()
        mockWebServer.enqueue(mockResponse)

        val response = productAPI.getProducts()
        mockWebServer.takeRequest()

        Assert.assertEquals(true,response.body()!!.isEmpty())
    }

    @Test
    fun testGetProducts_returnProducts() = runTest(){
        val content = Helper.readFileResource("/response.json")
        val mockResponse = MockResponse.Builder()
            .body(content)
            .code(200)
            .build()
        mockWebServer.enqueue(mockResponse)

        val response = productAPI.getProducts()
        mockWebServer.takeRequest()

        Assert.assertEquals(false,response.body()!!.isEmpty())
        Assert.assertEquals(2,response.body()!!.size)
    }

    @Test
    fun testGetProducts_returnError() = runTest(){
        val content = Helper.readFileResource("/response.json")
        val mockResponse = MockResponse.Builder()
            .body("Something went wrong")
            .code(404)
            .build()
        mockWebServer.enqueue(mockResponse)

        val response = productAPI.getProducts()
        mockWebServer.takeRequest()

        Assert.assertEquals(false,response.isSuccessful)
        Assert.assertEquals(404,response.code())
    }

    @After
    fun tearDown(){
        mockWebServer.close()
    }
}