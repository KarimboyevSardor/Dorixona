package com.dorixona.dorixona.ui

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import com.dorixona.dorixona.R
import com.dorixona.dorixona.databinding.FragmentDoriBinding
import com.dorixona.dorixona.utils.DoriLists.doriList
import com.dorixona.dorixona.viewmodel.ViewModel

private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

class Dori : Fragment() {
    private var param1: String? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    private var binding: FragmentDoriBinding? = null
    lateinit var viewModel: ViewModel
    private var savatgaJoylash = 0
    lateinit var dori: com.dorixona.dorixona.data.Dori
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        val binding = FragmentDoriBinding.inflate(layoutInflater)
        viewModel = ViewModelProvider(requireActivity())[ViewModel::class.java]
        dori = arguments?.getParcelable("key")!!
        binding.apply {
            doriNomi.text = dori.nomi
            ishlabChiqaruvchi.text = "Ishlab chiqaruvchi: " + dori.ishlabChiqaruvchi
            qollanilishi.text = dori.qollanilishi
            dozalash.text = dori.dozalash
            yomonTasiri.text = dori.yomon_tasirlari
            ivDrugImage.setImageResource(dori.image)
            btnPlus.setOnClickListener {
                savatgaJoylash++
                soni.text = savatgaJoylash.toString()
            }

            btnMinus.setOnClickListener {
                if (savatgaJoylash >= 1) {
                    savatgaJoylash--
                    soni.text = savatgaJoylash.toString()
                } else if (savatgaJoylash == 0) {

                }
            }

            savatga.setOnClickListener {
                if (savatgaJoylash != 0) {
                    val findDoriIndex = doriList.indexOf(doriList.find { it.nomi == dori.nomi }!!)
                    val findDori = doriList.find { it.nomi == dori.nomi }!!
                    findDori.savatdagiSoni += savatgaJoylash
                    doriList[findDoriIndex] = findDori
                    viewModel.liveData!!.value = doriList
                    Toast.makeText(requireContext(), "Savatga qo'shildi", Toast.LENGTH_SHORT).show()
                }
            }
        }

        return binding.root
    }

    companion object {
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            Dori().apply {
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