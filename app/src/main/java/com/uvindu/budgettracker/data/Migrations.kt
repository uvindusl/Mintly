package com.uvindu.budgettracker.data

import androidx.room.migration.Migration
import androidx.sqlite.SQLiteConnection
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

val MIGRATION_2_3 = object : Migration(2, 3) {
    override fun migrate(db: SupportSQLiteDatabase) {
        // 1. Update `user` table (drop `age`, add `currency`)
        db.execSQL(
            """
                CREATE TABLE IF NOT EXISTS `user_new` (
                    `email` TEXT NOT NULL,
                    `name` TEXT NOT NULL,
                    `summary` TEXT NOT NULL,
                    `monthlyBudget` REAL NOT NULL,
                    `currency` TEXT NOT NULL,
                    PRIMARY KEY(`email`)
                )
                """.trimIndent()
        )
        db.execSQL(
            """
                INSERT INTO `user_new` (`email`, `name`, `summary`, `monthlyBudget`, `currency`)
                SELECT `email`, `name`, `summary`, `monthlyBudget`, 'USD' FROM `user`
                """.trimIndent()
        )
        db.execSQL("DROP TABLE `user`")
        db.execSQL("ALTER TABLE `user_new` RENAME TO `user`")

        // 2. Update `transactions` table (rename `category` -> `note`)
        db.execSQL(
            """
                CREATE TABLE IF NOT EXISTS `transactions_new` (
                    `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                    `title` TEXT NOT NULL,
                    `amount` REAL NOT NULL,
                    `type` TEXT NOT NULL,
                    `note` TEXT NOT NULL,
                    `date` TEXT NOT NULL
                )
                """.trimIndent()
        )
        db.execSQL(
            """
                INSERT INTO `transactions_new` (`id`, `title`, `amount`, `type`, `note`, `date`)
                SELECT `id`, `title`, `amount`, `type`, `category`, `date` FROM `transactions`
                """.trimIndent()
        )
        db.execSQL("DROP TABLE `transactions`")
        db.execSQL("ALTER TABLE `transactions_new` RENAME TO `transactions`")
    }
}

val MIGRATION_3_4 = object : Migration(3, 4) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL(
            """
                CREATE TABLE IF NOT EXISTS `user_new` (
                    `id` INTEGER NOT NULL,
                    `email` TEXT NOT NULL,
                    `name` TEXT NOT NULL,
                    `summary` TEXT NOT NULL,
                    `monthlyBudget` REAL NOT NULL,
                    `currency` TEXT NOT NULL,
                    PRIMARY KEY(`id`)
                )
                """.trimIndent()
        )
        db.execSQL(
            """
                INSERT INTO `user_new` (`id`, `email`, `name`, `summary`, `monthlyBudget`, `currency`)
                SELECT 1, `email`, `name`, `summary`, `monthlyBudget`, `currency` FROM `user` LIMIT 1
                """.trimIndent()
        )
        db.execSQL("DROP TABLE `user`")
        db.execSQL("ALTER TABLE `user_new` RENAME TO `user`")
    }
}