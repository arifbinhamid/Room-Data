package com.arif.roomdata.views

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.room.Room
import com.arif.roomdata.databinding.ActivityMainBinding
import com.arif.roomdata.db.UserDatabase
import com.arif.roomdata.db.user
import com.arif.roomdata.db.userDao
import kotlin.jvm.java
import kotlin.math.log
import kotlin.reflect.KClass



class MainActivity : AppCompatActivity(), userAdapter.handleuserclick {
    private lateinit var binding: ActivityMainBinding
    private lateinit var dao: userDao
    val love = "love"
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val db = Room.databaseBuilder(applicationContext, UserDatabase::class.java, "user_db").allowMainThreadQueries().build()
        dao = db.getuserDao()
        setuserdata()

        dao.getAlluser()



        binding.addUserBtn.setOnClickListener {
            val intent = Intent(this@MainActivity, adduserActivity::class.java)
            startActivity(intent)
        }
    }

    private fun setuserdata() {
        dao.getAlluser().apply {
            val userAdapter = userAdapter(this@MainActivity,this)
            binding.rvUser.adapter = userAdapter
        }

    }

    override fun oneditclick(user: user) {
        val editintent = Intent(this@MainActivity, adduserActivity::class.java)
        editintent.putExtra(adduserActivity.editkey,user)
        startActivity(editintent)
    }

    override fun onelongdelete(user: user) {
        dao.deleteuser(user)
        Toast.makeText(this,"Delete Successfully", Toast.LENGTH_LONG).show()
        setuserdata()
    }
}