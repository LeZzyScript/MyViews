package com.example.myviews.ui.user

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class UserViewModel : ViewModel() {

    private val _username = MutableLiveData<String>()
    val username: LiveData<String> = _username

    private val _email = MutableLiveData<String>()
    val email: LiveData<String> = _email

    private val _isLoggedIn = MutableLiveData<Boolean>()
    val isLoggedIn: LiveData<Boolean> = _isLoggedIn

    fun setUserData(username: String) {
        _username.value = username
        _isLoggedIn.value = true
    }

    fun updateUserData(username: String) {
        _username.value = username
    }

    fun clearUserData() {
        _username.value = ""
        _email.value = ""
        _isLoggedIn.value = false
    }
}