package com.example.routes

import com.example.ProductRepository
import com.example.models.Product
import io.ktor.server.routing.*
import io.ktor.server.response.*
import io.ktor.server.request.*

fun Route.productRoutes(repo: ProductRepository) {

    route("/products") {

        get { call.respond(repo.getAll()) }

        get("/{id}") {
            val id = call.parameters["id"]!!.toInt()
            call.respond(repo.getById(id) ?: "Not found")
        }

        post {
            call.respond(repo.create(call.receive<Product>()))
        }

        put("/{id}") {
            val id = call.parameters["id"]!!.toInt()
            call.respond(repo.update(id, call.receive<Product>()) ?: "Not found")
        }

        delete("/{id}") {
            val id = call.parameters["id"]!!.toInt()
            call.respond(repo.delete(id))
        }
    }
}