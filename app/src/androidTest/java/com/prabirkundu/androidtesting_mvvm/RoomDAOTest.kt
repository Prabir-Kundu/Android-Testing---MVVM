package com.prabirkundu.androidtesting_mvvm

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.prabirkundu.androidtesting_mvvm.models.ProductsListItems
import com.prabirkundu.androidtestingbasic.RoomDB.ProductDao
import com.prabirkundu.androidtestingbasic.RoomDB.ProductDatabase
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import kotlinx.coroutines.test.runTest
import org.junit.Assert
import javax.inject.Inject

@HiltAndroidTest
class RoomDAOTest {
    @get:Rule
    val instantExecuterRule = InstantTaskExecutorRule()

    @get:Rule
    val hiltAndroidRule = HiltAndroidRule(this)
    @Inject
    lateinit var productDatabase: ProductDatabase
    lateinit var productDao: ProductDao
    @Before
    fun setUp(){
        /*productDatabase = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            ProductDatabase::class.java
        ).allowMainThreadQueries().build()*/
        hiltAndroidRule.inject()
        productDao = productDatabase.productDao()
    }

    @Test
    fun insertProduct_returnsSingleProduct() = runTest {
        val productsListItems = ProductsListItems(1,"Test Product",12.33,"","","",null)
        productDao.addProducts(productsListItems)
        val result = productDao.getProducts()
        Assert.assertEquals(1,result.size)
    }

    @After
    fun tearDown(){
        productDatabase.close()
    }
}