package org.example.catalog.infra.routing

import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import org.example.catalog.infra.persistence.PostgresCatalogRepository

fun Application.catalogRoutes(repository: PostgresCatalogRepository) {
    routing {
        route("/api/v1/catalog") {
            // Obtener todos los artistas
            get("/artists") {
                val artists = repository.getAllArtists()
                call.respond(artists)
            }

            // Obtener álbumes de un artista específico
            get("/artists/{id}/albums") {
                val artistId = call.parameters["id"]?.toIntOrNull()
                if (artistId == null) {
                    call.respond(io.ktor.http.HttpStatusCode.BadRequest, "ID de artista inválido")
                    return@get
                }
                val albums = repository.getAlbumsByArtist(artistId)
                call.respond(albums)
            }
        }
    }
}