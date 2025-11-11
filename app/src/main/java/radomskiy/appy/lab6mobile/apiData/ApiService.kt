package radomskiy.appy.lab6mobile.apiData


import io.ktor.client.call.*
import io.ktor.client.request.*
import io.ktor.http.*

suspend fun fetchUsers(): List<User> {
    return client.get("https://jsonplaceholder.typicode.com/users") {
        contentType(ContentType.Application.Json)
    }.body()
}