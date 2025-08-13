package com.lekha.jokhapro.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey
import androidx.room.Index
import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
@Entity(
    tableName = "bills",
    foreignKeys = [
        ForeignKey(
            entity = Customer::class,
            parentColumns = ["id"],
            childColumns = ["customerId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("customerId"), Index("billNumber")]
)
data class Bill(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val billNumber: String,
    val customerId: Long,
    val date: Long = System.currentTimeMillis(),
    val dueDate: Long? = null,
    val subtotal: Double,
    val totalGst: Double,
    val totalAmount: Double,
    val discount: Double = 0.0,
    val discountPercentage: Double = 0.0,
    val notes: String? = null,
    val status: BillStatus = BillStatus.PENDING,
    val paymentMethod: PaymentMethod = PaymentMethod.CASH,
    val paidAmount: Double = 0.0,
    val isGstBill: Boolean = true,
    val placeOfSupply: String? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
) : Parcelable

@Parcelize
@Entity(
    tableName = "bill_items",
    foreignKeys = [
        ForeignKey(
            entity = Bill::class,
            parentColumns = ["id"],
            childColumns = ["billId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = InventoryItem::class,
            parentColumns = ["id"],
            childColumns = ["itemId"],
            onDelete = ForeignKey.SET_NULL
        )
    ],
    indices = [Index("billId"), Index("itemId")]
)
data class BillItem(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val billId: Long,
    val itemId: Long? = null,
    val itemName: String,
    val quantity: Double,
    val unit: String,
    val unitPrice: Double,
    val discount: Double = 0.0,
    val gstRate: Double,
    val hsnCode: String? = null,
    val amount: Double,
    val gstAmount: Double,
    val totalAmount: Double
) : Parcelable

enum class BillStatus {
    DRAFT,
    PENDING,
    PAID,
    PARTIALLY_PAID,
    OVERDUE,
    CANCELLED
}