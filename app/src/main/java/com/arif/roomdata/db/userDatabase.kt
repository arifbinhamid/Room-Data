package com.arif.roomdata.db

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities=[user::class],version=1)
abstract class UserDatabase:RoomDatabase()  {
    abstract fun getuserDao(): userDao
}