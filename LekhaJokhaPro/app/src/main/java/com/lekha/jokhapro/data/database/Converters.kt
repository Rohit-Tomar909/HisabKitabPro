package com.lekha.jokhapro.data.database

import androidx.room.TypeConverter
import com.lekha.jokhapro.data.entity.TransactionType
import com.lekha.jokhapro.data.entity.PaymentMethod
import com.lekha.jokhapro.data.entity.BillStatus

class Converters {
    
    @TypeConverter
    fun fromTransactionType(type: TransactionType): String {
        return type.name
    }
    
    @TypeConverter
    fun toTransactionType(typeString: String): TransactionType {
        return TransactionType.valueOf(typeString)
    }
    
    @TypeConverter
    fun fromPaymentMethod(method: PaymentMethod): String {
        return method.name
    }
    
    @TypeConverter
    fun toPaymentMethod(methodString: String): PaymentMethod {
        return PaymentMethod.valueOf(methodString)
    }
    
    @TypeConverter
    fun fromBillStatus(status: BillStatus): String {
        return status.name
    }
    
    @TypeConverter
    fun toBillStatus(statusString: String): BillStatus {
        return BillStatus.valueOf(statusString)
    }
}