package com.lekha.jokhapro.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
@Entity(tableName = "customers")
data class Customer(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val phoneNumber: String,
    val email: String? = null,
    val address: String? = null,
    val gstNumber: String? = null,
    val panNumber: String? = null,
    val photoUri: String? = null,
    val isFromContacts: Boolean = false,
    val contactId: String? = null,
    val balance: Double = 0.0, // Positive for credit, negative for debit
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
) : Parcelable