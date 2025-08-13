package com.lekha.jokhapro.data.dao

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import com.lekha.jokhapro.data.entity.InventoryItem

@Dao
interface InventoryDao {
    
    @Query("SELECT * FROM inventory_items WHERE isActive = 1 ORDER BY name ASC")
    fun getAllActiveItems(): Flow<List<InventoryItem>>
    
    @Query("SELECT * FROM inventory_items ORDER BY name ASC")
    fun getAllItems(): Flow<List<InventoryItem>>
    
    @Query("SELECT * FROM inventory_items WHERE id = :id")
    suspend fun getItemById(id: Long): InventoryItem?
    
    @Query("SELECT * FROM inventory_items WHERE barcode = :barcode")
    suspend fun getItemByBarcode(barcode: String): InventoryItem?
    
    @Query("SELECT * FROM inventory_items WHERE sku = :sku")
    suspend fun getItemBySku(sku: String): InventoryItem?
    
    @Query("SELECT * FROM inventory_items WHERE name LIKE '%' || :searchQuery || '%' OR barcode LIKE '%' || :searchQuery || '%' OR sku LIKE '%' || :searchQuery || '%'")
    fun searchItems(searchQuery: String): Flow<List<InventoryItem>>
    
    @Query("SELECT * FROM inventory_items WHERE category = :category AND isActive = 1 ORDER BY name ASC")
    fun getItemsByCategory(category: String): Flow<List<InventoryItem>>
    
    @Query("SELECT * FROM inventory_items WHERE quantity <= minStockLevel AND isActive = 1 ORDER BY quantity ASC")
    fun getLowStockItems(): Flow<List<InventoryItem>>
    
    @Query("SELECT DISTINCT category FROM inventory_items WHERE category IS NOT NULL AND isActive = 1 ORDER BY category ASC")
    fun getAllCategories(): Flow<List<String>>
    
    @Query("SELECT COUNT(*) FROM inventory_items WHERE isActive = 1")
    suspend fun getActiveItemCount(): Int
    
    @Query("SELECT SUM(quantity * unitPrice) FROM inventory_items WHERE isActive = 1")
    suspend fun getTotalInventoryValue(): Double?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertItem(item: InventoryItem): Long
    
    @Update
    suspend fun updateItem(item: InventoryItem)
    
    @Delete
    suspend fun deleteItem(item: InventoryItem)
    
    @Query("UPDATE inventory_items SET quantity = quantity + :quantity WHERE id = :itemId")
    suspend fun updateItemQuantity(itemId: Long, quantity: Int)
    
    @Query("UPDATE inventory_items SET isActive = 0 WHERE id = :id")
    suspend fun deactivateItem(id: Long)
    
    @Query("DELETE FROM inventory_items WHERE id = :id")
    suspend fun deleteItemById(id: Long)
}