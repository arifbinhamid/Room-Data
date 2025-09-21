package com.arif.roomdata.db

import android.os.Parcelable
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.parcelize.Parcelize

@Entity
@Parcelize
data class user(
    @PrimaryKey(autoGenerate = true)
    val id : Int,

    val name : String,
    val age : Int,
    val Mobile : String,
):Parcelable