package com.alex.jetpackcomposelearning

import androidx.compose.runtime.MutableIntState
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class StateInComposeViewModel : ViewModel() {
    private val _count = mutableIntStateOf(0)
    private val _isTrue = mutableStateOf(false)

    fun toggleIsTrue() {
        _isTrue.value = !_isTrue.value
    }

    fun reset() {
        _count.intValue = 0
    }

    val count: MutableIntState = _count
    val isTrue: MutableState<Boolean> = _isTrue
    fun increment() {
        _count.intValue++
    }

    fun decrement() {
        _count.intValue--
    }

}

