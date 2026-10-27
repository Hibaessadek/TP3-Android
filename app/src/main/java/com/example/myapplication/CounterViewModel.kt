

package com.example.myapplication

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class CounterViewModel : ViewModel() {

    val compteur = MutableLiveData<Int>(0)

    fun incrementer() {
        compteur.value = (compteur.value ?: 0) + 1
    }

    fun decrementer() {
        compteur.value = (compteur.value ?: 0) - 1
    }
}
