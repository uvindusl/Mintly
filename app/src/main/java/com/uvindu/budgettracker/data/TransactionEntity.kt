package com.uvindu.budgettracker.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.uvindu.budgettracker.model.Transaction
import com.uvindu.budgettracker.model.TransactionType

@Entity(tableName = "transactions")
data class TransactionEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val amount: Double,
    val type: TransactionType,
    val category: String,
    val date: String
)

// database entity -> UI model
fun TransactionEntity.toModel(): Transaction {
    return Transaction(
        id = id,
        title = title,
        amount = amount,
        type = type,
        category = category,
        date = date
    )
}

// UI model -> database enitity
fun Transaction.toEntity(): TransactionEntity {
    return TransactionEntity(
        id = id,
        title = title,
        amount = amount,
        type = type,
        category = category,
        date = date
    )
}
