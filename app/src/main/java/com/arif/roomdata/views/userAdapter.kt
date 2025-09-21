package com.arif.roomdata.views

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.arif.roomdata.databinding.ItemUserBinding
import com.arif.roomdata.db.user

class userAdapter(val listener : handleuserclick,val list: List<user>): RecyclerView.Adapter<userAdapter.uservh>() {
    interface handleuserclick{
        fun oneditclick(user: user)
        fun onelongdelete(user: user)
    }
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): uservh {
        return uservh(ItemUserBinding.inflate(LayoutInflater.from(parent.context),parent,false))

    }

    override fun onBindViewHolder(
        holder: uservh,
        position: Int
    ) {
        list[position].let { user ->

            holder.binding.apply {
                tvUserName.text = "user name : ${user.name}"
                tvUserAge.text = "user age : ${user.age}"
                tvUserMobile.text = "user mobile : ${user.Mobile}"

                btnEdit.setOnClickListener {
                    listener.oneditclick(user)
                }
                root.setOnLongClickListener {
                    listener.onelongdelete(user)
                    true

                }


            }
        }

    }

    override fun getItemCount(): Int = list.size

    class uservh(val binding: ItemUserBinding): RecyclerView.ViewHolder(binding.root)




}