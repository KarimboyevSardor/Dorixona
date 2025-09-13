package com.dorixona.dorixona.adapter

import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelStoreOwner
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.RecyclerView
import com.dorixona.dorixona.R
import com.dorixona.dorixona.data.Dori
import com.dorixona.dorixona.utils.DoriLists
import com.dorixona.dorixona.utils.DoriLists.doriList
import com.dorixona.dorixona.viewmodel.ViewModel

class DoriAdapter(
    private val context: Context,
    private var dorilarList: List<Dori>,
    private val listener: onClick,
    private val activity: ViewModelStoreOwner,
    ) : RecyclerView.Adapter<DoriAdapter.DoriViewHolder>() {

    // CardView uchun ViewHolder
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DoriViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.dori_item, parent, false)
        return DoriViewHolder(view)
    }

    fun filter(dorilarList: List<Dori>) {
        this.dorilarList = dorilarList
        notifyDataSetChanged()
    }

    // ViewHolder'ga ma'lumotlarni bind qilish
    override fun onBindViewHolder(holder: DoriViewHolder, position: Int) {
        val dorilar = dorilarList[position]
        holder.bind(dorilar)
        holder.itemView.setOnClickListener {
            listener.clickDori(dorilar)
        }
    }

    // Itemlar soni
    override fun getItemCount(): Int = dorilarList.size

    // ViewHolder sinfi
    inner class DoriViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val drugImage: ImageView = itemView.findViewById(R.id.drugImage)
        private val drugName: TextView = itemView.findViewById(R.id.drugName)
        private val drugDescription: TextView = itemView.findViewById(R.id.drugDescription)
        private val drugPrice: TextView = itemView.findViewById(R.id.drugPrice)
        private val addToCartButton: Button = itemView.findViewById(R.id.addToCartButton)

        fun bind(dori: Dori) {
            val viewModel = ViewModelProvider(activity)[ViewModel::class.java]
            drugImage.setImageResource(dori.image) // Rasmni qo‘shish
            drugName.text = dori.nomi // Dori nomi
            drugDescription.text = dori.doriTuri // Dori tavsifi
            drugPrice.text = dori.narxi + " so'm"// Dori narxi

            // Savatga qo'shish tugmasi uchun listener
            addToCartButton.setOnClickListener {
                val findDoriIndex = doriList.indexOf(doriList.find { it.nomi == dori.nomi }!!)
                val findDori = doriList.find { it.nomi == dori.nomi }!!
                findDori.savatdagiSoni += 1
                doriList[findDoriIndex] = findDori
                viewModel.liveData!!.value = doriList
                Toast.makeText(context, "Savatga qo'shildi", Toast.LENGTH_SHORT).show()
                
            }
        }
    }

    interface onClick{
        fun clickDori(dori: Dori)
    }
}