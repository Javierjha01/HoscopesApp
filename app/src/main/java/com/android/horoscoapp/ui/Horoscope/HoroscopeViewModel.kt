package com.android.horoscoapp.ui.Horoscope

import androidx.lifecycle.ViewModel
import com.android.horoscoapp.domain.model.HoroscopeInfo
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class HoroscopeViewModel @Inject constructor() : ViewModel() {
    fun getHoroscopes(){
        listOf(
            HoroscopeInfo.Aries,

        )
    }
}