package com.prabirkundu.androidtestingbasic.RoomDB

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.prabirkundu.androidtesting_mvvm.models.ProductsListItems
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductDao {
    @Insert
    suspend fun addProducts(product: ProductsListItems)

    @Update
    suspend fun updateQuote(quote: ProductsListItems)

    @Query("DELETE FROM Product")
    suspend fun delete()

    @Query( "SELECT * FROM Product")
    fun getProducts(): List<ProductsListItems>

    @Query( "SELECT * FROM Product")
    fun getProductsFlow(): Flow<List<ProductsListItems>>
    //fun getProducts(): LiveData<List<ProductsListItems>>

    /*@Query("SELECT * FROM quote where id = :quoteId")
    suspend fun getQuoteById(quoteId: Int): QuoteEntity*/
}