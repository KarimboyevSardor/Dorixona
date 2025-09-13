package com.dorixona.dorixona.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.dorixona.dorixona.data.Dori

class ViewModel : ViewModel() {
    var liveData: MutableLiveData<MutableList<Dori>>? = null

    init {
        liveData = MutableLiveData()
    }

    fun getLiveDataDori() : MutableLiveData<MutableList<Dori>> {
        return liveData!!
    }
}