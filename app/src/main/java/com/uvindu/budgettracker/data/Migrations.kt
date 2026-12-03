package com.uvindu.budgettracker.data

import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

val MIGRATION_1_2 = object : Migration(1,2) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL(
            """
                CREATE TABLE IF NOT EXISTS `user` (
                    `email` TEXT NOT NULL,
                    `name` TEXT NOT NULL,
                    `summary` TEXT NOT NULL,
                    `age` INTEGER NOT NULL,
                    `monthlyBudget` REAL NOT NULL,
                    PRIMARY KEY(`email`)
                )
                """.trimIndent()
        )
    }
}