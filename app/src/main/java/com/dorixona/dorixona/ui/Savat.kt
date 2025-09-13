package com.dorixona.dorixona.ui

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import com.dorixona.dorixona.adapter.DoriAdapter
import com.dorixona.dorixona.adapter.SavatAdapter
import com.dorixona.dorixona.data.Dori
import com.dorixona.dorixona.databinding.FragmentSavatBinding
import com.dorixona.dorixona.utils.DoriLists.doriList
import com.dorixona.dorixona.viewmodel.ViewModel

private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

class Savat : Fragment() {
    private var param1: String? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
        summa = 0
    }
    lateinit var savatAdapter: SavatAdapter
    lateinit var viewModel: ViewModel
    private var summa = 0
    private var doriLists = mutableListOf<Dori>()
    private var binding: FragmentSavatBinding? = null
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        binding = FragmentSavatBinding.inflate(layoutInflater)

        viewModel = ViewModelProvider(requireActivity())[ViewModel::class.java]

        savatAdapter = SavatAdapter(requireContext(), doriList.filter { it.savatdagiSoni >= 1 }, requireActivity(), object : DoriAdapter.onClick{
            override fun clickDori(dori: Dori) {
                summa -= dori.narxi.toInt() * dori.savatdagiSoni
                Toast.makeText(requireContext(), "$summa", Toast.LENGTH_SHORT).show()
                binding!!.tvTotalAmount.text = summa.toString() + " so'm"
            }
        })

        viewModel.getLiveDataDori().observe(requireActivity()) { it ->
            val dori = it.filter { it.savatdagiSoni >= 1 }
            savatAdapter.filter(dori)
            doriLists = it.filter { it.savatdagiSoni >= 1 }.toMutableList()
        }

        binding!!.apply {
            rvCartItems.adapter = savatAdapter
            for (i in 0 until doriLists.size) {
                summa += doriLists[i].narxi.toInt() * doriLists[i].savatdagiSoni
            }
            tvTotalAmount.text = summa.toString() + " so'm"

            btnPlaceOrder.setOnClickListener {
                if (viewModel.liveData!!.value!!.size == 0) {
                    Toast.makeText(requireContext(), "Savat bo'sh", Toast.LENGTH_SHORT).show()
                } else {
                    for (i in 0 until doriList.size) {
                        doriList[i].savatdagiSoni = 0
                    }
                    viewModel.liveData!!.value = mutableListOf<Dori>()
                    tvTotalAmount.text = "0 so'm"
                    Toast.makeText(requireContext(), "Buyurtma qilindi.", Toast.LENGTH_SHORT).show()
                }
            }

        }

        return binding!!.root
    }

    companion object {
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            Savat().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        binding = null
    }
}