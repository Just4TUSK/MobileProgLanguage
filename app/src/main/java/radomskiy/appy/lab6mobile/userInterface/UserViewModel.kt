package radomskiy.appy.lab6mobile.userInterface

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import radomskiy.appy.lab6mobile.apiData.User
import radomskiy.appy.lab6mobile.apiData.client
import radomskiy.appy.lab6mobile.apiData.fetchUsers

class UserViewModel : ViewModel() {
    var userList by mutableStateOf<List<User>>(emptyList())
    var errorMessage by mutableStateOf("")
    var isLoading by mutableStateOf(false)

    init {
        fetchUserList()
    }

    fun fetchUserList() {
        viewModelScope.launch {
            isLoading = true
            errorMessage = ""
            try {
                userList = fetchUsers()
            } catch (e: Exception) {
                errorMessage = "Failed to load data: ${e.localizedMessage}"
            } finally {
                isLoading = false
            }
        }
    }
}
