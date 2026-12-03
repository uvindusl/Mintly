package com.uvindu.budgettracker.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
    @Query(value = "SELECT * FROM user")
    fun getUserDetails(): Flow<UserEntity?>

    @Insert
    suspend fun insert(user: UserEntity)
}