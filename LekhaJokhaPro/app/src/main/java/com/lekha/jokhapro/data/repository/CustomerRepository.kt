package com.lekha.jokhapro.data.repository

import kotlinx.coroutines.flow.Flow
import com.lekha.jokhapro.data.dao.CustomerDao
import com.lekha.jokhapro.data.entity.Customer

class CustomerRepository(
    private val customerDao: CustomerDao
) {
    
    fun getAllCustomers(): Flow<List<Customer>> = customerDao.getAllCustomers()
    
    suspend fun getCustomerById(id: Long): Customer? = customerDao.getCustomerById(id)
    
    suspend fun getCustomerByPhone(phoneNumber: String): Customer? = 
        customerDao.getCustomerByPhone(phoneNumber)
    
    fun searchCustomers(searchQuery: String): Flow<List<Customer>> = 
        customerDao.searchCustomers(searchQuery)
    
    fun getCustomersWithCredit(): Flow<List<Customer>> = customerDao.getCustomersWithCredit()
    
    fun getCustomersWithDebit(): Flow<List<Customer>> = customerDao.getCustomersWithDebit()
    
    suspend fun getTotalCredit(): Double = customerDao.getTotalCredit() ?: 0.0
    
    suspend fun getTotalDebit(): Double = customerDao.getTotalDebit() ?: 0.0
    
    suspend fun insertCustomer(customer: Customer): Long {
        return customerDao.insertCustomer(customer.copy(updatedAt = System.currentTimeMillis()))
    }
    
    suspend fun updateCustomer(customer: Customer) {
        customerDao.updateCustomer(customer.copy(updatedAt = System.currentTimeMillis()))
    }
    
    suspend fun deleteCustomer(customer: Customer) {
        customerDao.deleteCustomer(customer)
    }
    
    suspend fun updateCustomerBalance(customerId: Long, amount: Double) {
        customerDao.updateCustomerBalance(customerId, amount)
    }
    
    suspend fun deleteCustomerById(id: Long) {
        customerDao.deleteCustomerById(id)
    }
    
    // Business logic methods
    suspend fun createOrUpdateCustomerFromContact(
        name: String,
        phoneNumber: String,
        email: String? = null,
        contactId: String
    ): Long {
        val existingCustomer = getCustomerByPhone(phoneNumber)
        
        return if (existingCustomer != null) {
            // Update existing customer
            val updatedCustomer = existingCustomer.copy(
                name = name,
                email = email ?: existingCustomer.email,
                isFromContacts = true,
                contactId = contactId,
                updatedAt = System.currentTimeMillis()
            )
            updateCustomer(updatedCustomer)
            existingCustomer.id
        } else {
            // Create new customer
            val newCustomer = Customer(
                name = name,
                phoneNumber = phoneNumber,
                email = email,
                isFromContacts = true,
                contactId = contactId
            )
            insertCustomer(newCustomer)
        }
    }
}