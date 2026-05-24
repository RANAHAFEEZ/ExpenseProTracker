package com.example.myapplication.data

import javax.inject.Inject


class ExpenseRepository @Inject constructor(
    private val dao: ExpenseDao) {

    fun getAllExpenses() = dao.getAllExpenses()

    suspend fun insertExpense(expense: ExpenseEntity) {
        dao.insertExpense(expense)
    }
    suspend fun updateExpense(expense: ExpenseEntity) {
        dao.updateExpense(expense)
    }
}