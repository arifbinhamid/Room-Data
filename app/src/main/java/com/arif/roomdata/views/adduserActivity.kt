package com.arif.roomdata.views

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.room.Room
import com.arif.roomdata.R
import com.arif.roomdata.databinding.ActivityAdduserBinding
import com.arif.roomdata.db.UserDatabase
import com.arif.roomdata.db.user
import com.arif.roomdata.db.userDao

class adduserActivity : AppCompatActivity() {
    companion object{
        const val editkey = "edituser"
        const val update = "update user"
        const val  add = "add user"
        const val  delete = "delete user"
    }
    private lateinit var binding: ActivityAdduserBinding
    private lateinit var dao: userDao
    var userID = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityAdduserBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val db = Room.databaseBuilder(applicationContext, UserDatabase::class.java, "user_db").allowMainThreadQueries().build()
       dao = db.getuserDao()
        if (intent.hasExtra(editkey)){
            binding.btnAddUser.text = update

            var user = intent.getParcelableExtra<user>(editkey)
            user?.let{
                binding.apply {
                    etName.setText(it.name)
                    etAge.setText(it.age.toString())
                    etMobile.setText(it.Mobile)
                    userID = user.id
                }
            }
        }else {
            binding.btnAddUser.text = add
        }

        binding.btnAddUser.setOnClickListener {

           val name = binding.etName.text.toString().trim()
            val age = binding.etAge.text.toString().trim()
            val mobile = binding.etMobile.text.toString().trim()

            if(binding.btnAddUser.text.toString()== add){
                adduser(name,age,mobile)

            }else{
               updateuser(name,age,mobile)
            }


        }
    }

    private fun updateuser(name: String, age: String, mobile: String) {
        Toast.makeText(this,"Update Successfully", Toast.LENGTH_LONG).show()
        val user = user(userID,  name , age.toInt(), mobile)
        dao.edituser(user)
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish()

    }

    private fun adduser(name: String, age: String, mobile: String) {
        val user = user(0,  name , age.toInt(), mobile)
        dao.adduser(user)
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish()

    }

}

