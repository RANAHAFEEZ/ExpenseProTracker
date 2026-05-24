package com.example.myapplication.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "expenses")
data class ExpenseEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val amount: Double,
    val category: String,
    val type: String, // "INCOME" or "EXPENSE"
    val paymentMethod: String, // "CASH" or "BANK"
    val date: Long = System.currentTimeMillis()
)
