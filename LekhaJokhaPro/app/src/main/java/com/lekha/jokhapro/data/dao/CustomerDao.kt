package com.lekha.jokhapro.data.dao

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import com.lekha.jokhapro.data.entity.Customer

@Dao
interface CustomerDao {
    
    @Query("SELECT * FROM customers ORDER BY name ASC")
    fun getAllCustomers(): Flow<List<Customer>>
    
    @Query("SELECT * FROM customers WHERE id = :id")
    suspend fun getCustomerById(id: Long): Customer?
    
    @Query("SELECT * FROM customers WHERE phoneNumber = :phoneNumber")
    suspend fun getCustomerByPhone(phoneNumber: String): Customer?
    
    @Query("SELECT * FROM customers WHERE name LIKE '%' || :searchQuery || '%' OR phoneNumber LIKE '%' || :searchQuery || '%'")
    fun searchCustomers(searchQuery: String): Flow<List<Customer>>
    
    @Query("SELECT * FROM customers WHERE balance > 0 ORDER BY balance DESC")
    fun getCustomersWithCredit(): Flow<List<Customer>>
    
    @Query("SELECT * FROM customers WHERE balance < 0 ORDER BY balance ASC")
    fun getCustomersWithDebit(): Flow<List<Customer>>
    
    @Query("SELECT SUM(balance) FROM customers WHERE balance > 0")
    suspend fun getTotalCredit(): Double?
    
    @Query("SELECT SUM(ABS(balance)) FROM customers WHERE balance < 0")
    suspend fun getTotalDebit(): Double?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCustomer(customer: Customer): Long
    
    @Update
    suspend fun updateCustomer(customer: Customer)
    
    @Delete
    suspend fun deleteCustomer(customer: Customer)
    
    @Query("UPDATE customers SET balance = balance + :amount WHERE id = :customerId")
    suspend fun updateCustomerBalance(customerId: Long, amount: Double)
    
    @Query("DELETE FROM customers WHERE id = :id")
    suspend fun deleteCustomerById(id: Long)
}