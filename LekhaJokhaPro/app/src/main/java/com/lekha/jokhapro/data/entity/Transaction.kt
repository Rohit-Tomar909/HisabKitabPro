package com.lekha.jokhapro.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey
import androidx.room.Index
import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
@Entity(
    tableName = "transactions",
    foreignKeys = [
        ForeignKey(
            entity = Customer::class,
            parentColumns = ["id"],
            childColumns = ["customerId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("customerId")]
)
data class Transaction(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val customerId: Long,
    val type: TransactionType,
    val amount: Double,
    val description: String,
    val date: Long = System.currentTimeMillis(),
    val isFromSms: Boolean = false,
    val smsContent: String? = null,
    val billNumber: String? = null,
    val paymentMethod: PaymentMethod = PaymentMethod.CASH,
    val notes: String? = null,
    val attachmentUri: String? = null,
    val createdAt: Long = System.currentTimeMillis()
) : Parcelable

enum class TransactionType {
    CREDIT, // Customer gave money
    DEBIT   // Customer owes money
}

enum class PaymentMethod {
    CASH,
    UPI,
    BANK_TRANSFER,
    CARD,
    CHEQUE,
    OTHER
}