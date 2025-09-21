package com.arif.roomdata.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface userDao {
    @Insert
    fun adduser(user: user)
    @Update
    fun edituser(user: user)

    @Delete
    fun deleteuser(user: user)

    @Query("SELECT * FROM user")
    fun getAlluser(): List<user>
}