package com.lekha.jokhapro.data.dao

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import com.lekha.jokhapro.data.entity.Bill
import com.lekha.jokhapro.data.entity.BillItem
import com.lekha.jokhapro.data.entity.BillStatus

@Dao
interface BillDao {
    
    @Query("SELECT * FROM bills ORDER BY date DESC")
    fun getAllBills(): Flow<List<Bill>>
    
    @Query("SELECT * FROM bills WHERE customerId = :customerId ORDER BY date DESC")
    fun getBillsByCustomer(customerId: Long): Flow<List<Bill>>
    
    @Query("SELECT * FROM bills WHERE id = :id")
    suspend fun getBillById(id: Long): Bill?
    
    @Query("SELECT * FROM bills WHERE billNumber = :billNumber")
    suspend fun getBillByNumber(billNumber: String): Bill?
    
    @Query("SELECT * FROM bills WHERE status = :status ORDER BY date DESC")
    fun getBillsByStatus(status: BillStatus): Flow<List<Bill>>
    
    @Query("SELECT * FROM bills WHERE date BETWEEN :startDate AND :endDate ORDER BY date DESC")
    fun getBillsByDateRange(startDate: Long, endDate: Long): Flow<List<Bill>>
    
    @Query("SELECT * FROM bills WHERE dueDate < :currentDate AND status NOT IN ('PAID', 'CANCELLED') ORDER BY dueDate ASC")
    fun getOverdueBills(currentDate: Long): Flow<List<Bill>>
    
    @Query("SELECT SUM(totalGst) FROM bills WHERE date BETWEEN :startDate AND :endDate AND status != 'CANCELLED'")
    suspend fun getTotalGstCollected(startDate: Long, endDate: Long): Double?
    
    @Query("SELECT SUM(totalAmount) FROM bills WHERE date BETWEEN :startDate AND :endDate AND status != 'CANCELLED'")
    suspend fun getTotalSales(startDate: Long, endDate: Long): Double?
    
    @Query("SELECT SUM(paidAmount) FROM bills WHERE date BETWEEN :startDate AND :endDate")
    suspend fun getTotalPaymentsReceived(startDate: Long, endDate: Long): Double?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBill(bill: Bill): Long
    
    @Update
    suspend fun updateBill(bill: Bill)
    
    @Delete
    suspend fun deleteBill(bill: Bill)
    
    @Query("UPDATE bills SET status = :status, paidAmount = :paidAmount, updatedAt = :updatedAt WHERE id = :billId")
    suspend fun updateBillPayment(billId: Long, status: BillStatus, paidAmount: Double, updatedAt: Long)
    
    @Query("DELETE FROM bills WHERE id = :id")
    suspend fun deleteBillById(id: Long)
}

@Dao
interface BillItemDao {
    
    @Query("SELECT * FROM bill_items WHERE billId = :billId")
    suspend fun getBillItems(billId: Long): List<BillItem>
    
    @Query("SELECT * FROM bill_items WHERE id = :id")
    suspend fun getBillItemById(id: Long): BillItem?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBillItem(billItem: BillItem): Long
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBillItems(billItems: List<BillItem>)
    
    @Update
    suspend fun updateBillItem(billItem: BillItem)
    
    @Delete
    suspend fun deleteBillItem(billItem: BillItem)
    
    @Query("DELETE FROM bill_items WHERE billId = :billId")
    suspend fun deleteBillItemsByBill(billId: Long)
    
    @Query("DELETE FROM bill_items WHERE id = :id")
    suspend fun deleteBillItemById(id: Long)
}