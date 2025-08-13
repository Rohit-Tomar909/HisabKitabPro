package com.lekha.jokhapro.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
@Entity(tableName = "inventory_items")
data class InventoryItem(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val barcode: String? = null,
    val sku: String? = null,
    val description: String? = null,
    val category: String? = null,
    val brand: String? = null,
    val unitPrice: Double,
    val costPrice: Double? = null,
    val quantity: Int = 0,
    val minStockLevel: Int = 0,
    val unit: String = "Piece", // Piece, Kg, Liter, etc.
    val gstRate: Double = 0.0, // GST rate in percentage
    val hsnCode: String? = null,
    val imageUri: String? = null,
    val isActive: Boolean = true,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
) : Parcelable