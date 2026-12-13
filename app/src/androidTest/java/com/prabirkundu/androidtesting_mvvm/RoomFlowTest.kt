package com.prabirkundu.androidtesting_mvvm

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import app.cash.turbine.test
import com.prabirkundu.androidtesting_mvvm.models.ProductsListItems
import com.prabirkundu.androidtestingbasic.RoomDB.ProductDao
import com.prabirkundu.androidtestingbasic.RoomDB.ProductDatabase
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.launch
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import kotlinx.coroutines.test.runTest
import org.junit.Assert

import javax.inject.Inject

@HiltAndroidTest
class RoomFlowTest {
    @get:Rule
    val instantExecuterRule = InstantTaskExecutorRule()

    lateinit var productDatabase: ProductDatabase
    lateinit var productDao: ProductDao
    @Before
    fun setUp(){
        productDatabase = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            ProductDatabase::class.java
        ).allowMainThreadQueries().build()
        productDao = productDatabase.productDao()
    }

    @Test
    fun insertProduct_returnsSingleProduct() = runTest {
        val productsListItems = ProductsListItems(1,"Test Product",12.33,"","","",null)
        productDao.addProducts(productsListItems)
        val result = productDao.getProductsFlow().first()
        Assert.assertEquals(1,result.size)
        Assert.assertEquals("Test Product",result[0].title)
    }

    @Test
    fun insertProduct_returnsListOfData() = runTest {
        val productsListItems = ProductsListItems(1,"Test Product",12.33,"","","",null)
        productDao.addProducts(productsListItems)
        val result = productDao.getProductsFlow().toList()
        Assert.assertEquals(1,result.size)
        //Assert.assertEquals("Test Product",result[0].title)
    }

    @Test
    fun insertProduct_turbineLibrary() = runTest {
        val productsListItems = ProductsListItems(1,"Test Product",12.33,"","","",null)
        val productsListItems1 = ProductsListItems(2,"Test Product1",12.33,"","","",null)
        productDao.addProducts(productsListItems)
        launch {
            delay(500)
            productDao.addProducts(productsListItems1)
        }
        val result = productDao.getProductsFlow().test{
            val productsList = awaitItem()
            Assert.assertEquals(1,productsList.size)
            val productsList1 = awaitItem()
            Assert.assertEquals(2,productsList1.size)
            cancel()
        }

        //Assert.assertEquals("Test Product",result[0].title)
    }

    @After
    fun tearDown(){
        productDatabase.close()
    }
}