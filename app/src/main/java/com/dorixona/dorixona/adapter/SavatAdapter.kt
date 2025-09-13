package com.dorixona.dorixona.adapter

import android.app.Activity
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelStoreOwner
import androidx.recyclerview.widget.RecyclerView
import com.dorixona.dorixona.R
import com.dorixona.dorixona.data.Dori
import com.dorixona.dorixona.utils.DoriLists.doriList
import com.dorixona.dorixona.viewmodel.ViewModel

class SavatAdapter(
    private val context: Context,
    private var cartItemList: List<Dori>,
    private val activity: ViewModelStoreOwner,
    private val listener: DoriAdapter.onClick
) : RecyclerView.Adapter<SavatAdapter.CartViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.savat_rv_item, parent, false)
        return CartViewHolder(view)
    }

    fun filter(dorilarList: List<Dori>) {
        this.cartItemList = dorilarList
        notifyDataSetChanged()
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val cartItem = cartItemList[position]
        holder.bind(cartItem)
    }

    override fun getItemCount(): Int {
        return cartItemList.size
    }

    inner class CartViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val ivCartItemImage: ImageView = itemView.findViewById(R.id.ivCartItemImage)
        private val tvCartItemName: TextView = itemView.findViewById(R.id.tvCartItemName)
        private val tvCartItemQuantity: TextView = itemView.findViewById(R.id.tvCartItemQuantity)
        private val tvCartItemPrice: TextView = itemView.findViewById(R.id.tvCartItemPrice)
        private val btnRemoveItem: ImageButton = itemView.findViewById(R.id.btnRemoveItem)

        fun bind(dori: Dori) {
            ivCartItemImage.setImageResource(dori.image) // Rasmni o‘rnatish
            tvCartItemName.text = dori.nomi
            tvCartItemQuantity.text = "Miqdori: ${dori.savatdagiSoni}"
            tvCartItemPrice.text = "${dori.narxi} so'm"
            btnRemoveItem.setOnClickListener {
                listener.clickDori(dori)
                onRemoveItem(dori, adapterPosition)
            }
        }
    }

    fun onRemoveItem(dori: Dori, pos: Int) {
        val viewModel = ViewModelProvider(activity)[ViewModel::class.java]
        val findDoriIndex = doriList.indexOf(doriList.find { it.nomi == dori.nomi }!!)
        val findDori = doriList.find { it.nomi == dori.nomi }!!
        findDori.savatdagiSoni = 0
        doriList[findDoriIndex] = findDori
        cartItemList = doriList.filter { it.savatdagiSoni >= 1 }.toMutableList()
        notifyItemRemoved(pos)
        viewModel.liveData!!.value = doriList
    }
}
