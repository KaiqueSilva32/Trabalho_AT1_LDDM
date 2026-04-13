package com.example

import com.example.models.User

class UserRepository {

    private val users = mutableListOf<User>()
    private var id = 1

    fun getAll() = users

    fun getById(id: Int) = users.find { it.id == id }

    fun create(user: User): User {
        val newUser = user.copy(id = id++)
        users.add(newUser)
        return newUser
    }

    fun update(id: Int, user: User): User? {
        val index = users.indexOfFirst { it.id == id }
        if (index == -1) return null

        val updated = user.copy(id = id)
        users[index] = updated
        return updated
    }

    fun delete(id: Int) = users.removeIf { it.id == id }
}