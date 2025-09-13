package com.dorixona.dorixona.ui

import android.animation.ObjectAnimator
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.SearchView
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.DefaultItemAnimator
import com.dorixona.dorixona.R
import com.dorixona.dorixona.adapter.DoriAdapter
import com.dorixona.dorixona.data.Dori
import com.dorixona.dorixona.databinding.FragmentMainBinding
import com.dorixona.dorixona.utils.DoriLists.doriList
import com.dorixona.dorixona.viewmodel.ViewModel
import java.util.Locale

private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

class Main : Fragment() {
    private var param1: String? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    lateinit var doriAdapter: DoriAdapter
    private var binding: FragmentMainBinding? = null
    lateinit var viewModel: ViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        binding = FragmentMainBinding.inflate(layoutInflater)

        viewModel = ViewModelProvider(requireActivity())[ViewModel::class.java]

        doriAdapter = DoriAdapter(requireContext(), doriList, object : DoriAdapter.onClick{
            override fun clickDori(dori: Dori) {
                val bundle = Bundle()
                bundle.putParcelable("key", dori) // Kalit-qiymat juftligi
                val nextFragment = com.dorixona.dorixona.ui.Dori()
                nextFragment.arguments = bundle
                parentFragmentManager.beginTransaction()
                    .replace(R.id.fragmentContainerView, nextFragment)
                    .addToBackStack(null)
                    .commit()
            }
        }, requireActivity())

        viewModel.getLiveDataDori().observe(requireActivity()) {
            doriAdapter.filter(it)
        }

        binding!!.apply {
            recyclerView.adapter = doriAdapter

            searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
                override fun onQueryTextSubmit(query: String?): Boolean {
                    if (query != null) {
                        doriAdapter.filter(searchView(query))
                    }
                    return false
                }

                override fun onQueryTextChange(newText: String?): Boolean {
                    if (newText != null) {
                        doriAdapter.filter(searchView(newText))
                    }
                    return false
                }
            })

        }

        return binding!!.root
    }

    companion object {
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            Main().apply {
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

    fun searchView(text: String) : MutableList<Dori> {
        var newList = mutableListOf<Dori>()
        for (i in 0 until doriList.size) {
            if (doriList[i].nomi.toLowerCase(Locale.ROOT).contains(text.toLowerCase(Locale.ROOT))) {
                newList.add(doriList[i])
            }
        }
        return newList
    }
}