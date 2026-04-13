package com.example.routes

import com.example.UserRepository
import com.example.models.User
import io.ktor.server.routing.*
import io.ktor.server.response.*
import io.ktor.server.request.*

fun Route.userRoutes(repo: UserRepository) {

    route("/users") {

        get { call.respond(repo.getAll()) }

        get("/{id}") {
            val id = call.parameters["id"]!!.toInt()
            call.respond(repo.getById(id) ?: "Not found")
        }

        post {
            call.respond(repo.create(call.receive<User>()))
        }

        put("/{id}") {
            val id = call.parameters["id"]!!.toInt()
            call.respond(repo.update(id, call.receive<User>()) ?: "Not found")
        }

        delete("/{id}") {
            val id = call.parameters["id"]!!.toInt()
            call.respond(repo.delete(id))
        }
    }
}