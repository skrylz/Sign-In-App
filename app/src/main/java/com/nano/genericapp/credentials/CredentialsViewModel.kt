package com.nano.genericapp.credentials

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nano.genericapp.database.UserDao
import com.nano.genericapp.database.UserEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CredentialsViewModel @Inject constructor(
    private val userDao: UserDao
) : ViewModel() {

    fun saveCredentials(username: String, password: String, onDone: () -> Unit) {
        viewModelScope.launch {
            userDao.saveUser(UserEntity(username = username, password = password))
            onDone()
        }
    }
}