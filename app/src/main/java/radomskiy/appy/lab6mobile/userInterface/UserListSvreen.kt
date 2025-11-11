package radomskiy.appy.lab6mobile.userInterface


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import radomskiy.appy.lab6mobile.apiData.User
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserListScreen(viewModel: UserViewModel = viewModel()) {
    val users = viewModel.userList
    val error = viewModel.errorMessage
    val isLoading = viewModel.isLoading

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("User List") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { viewModel.fetchUserList() }) {
                Text("Update")
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentAlignment = Alignment.Center
        ) {
            when {
                isLoading -> CircularProgressIndicator()
                error.isNotEmpty() -> Text(text = error, color = MaterialTheme.colorScheme.error)
                users.isEmpty() -> Text("No data found")
                else -> LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(users) { user -> UserItem(user) }
                }
            }
        }
    }
}

@Composable
fun UserItem(user: User) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = user.name, style = MaterialTheme.typography.titleMedium)
            Text(text = user.username, style = MaterialTheme.typography.bodyMedium)
            Text(text = user.email, style = MaterialTheme.typography.bodySmall)
        }
    }
}