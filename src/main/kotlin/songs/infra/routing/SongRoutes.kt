package org.example.songs.infra.routing

import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.auth.*
import io.ktor.server.auth.jwt.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import org.example.songs.app.AddSongToFavorites
import org.example.songs.app.GetUserSongs
import org.example.songs.app.RemoveSongFromFavorites
import org.example.songs.app.UpdateSongTitle
import org.example.songs.app.dto.CreateSongRequest

fun Application.songRoutes(
    getSongs: GetUserSongs,
    addSong: AddSongToFavorites,
    updateSong: UpdateSongTitle,
    removeSong: RemoveSongFromFavorites
) {
    routing {
        authenticate("auth-jwt") {
            route("/api/v1/songs") {

                get {
                    val userId = call.principal<JWTPrincipal>()!!.payload.getClaim("id").asInt()
                    val artist = call.request.queryParameters["artist"]
                    call.respond(getSongs.execute(userId, artist))
                }

                post {
                    val userId = call.principal<JWTPrincipal>()!!.payload.getClaim("id").asInt()
                    val req = call.receive<CreateSongRequest>()
                    addSong.execute(userId, req.titulo, req.artistaId, req.albumId)
                    call.respond(HttpStatusCode.Created, mapOf("message" to "Canción agregada a favoritos"))
                }

                put("/{id}") {
                    val userId = call.principal<JWTPrincipal>()!!.payload.getClaim("id").asInt()
                    val songId = call.parameters["id"]?.toIntOrNull()

                    if (songId == null) {
                        call.respond(HttpStatusCode.BadRequest, mapOf("error" to "ID inválido"))
                        return@put
                    }

                    val req = call.receive<CreateSongRequest>()
                    val actualizado = updateSong.execute(songId, userId, req.titulo)

                    if (actualizado) {
                        call.respond(HttpStatusCode.OK, mapOf("message" to "Canción actualizada"))
                    } else {
                        call.respond(HttpStatusCode.NotFound, mapOf("error" to "Canción no encontrada o sin permisos"))
                    }
                }

                delete("/{id}") {
                    val userId = call.principal<JWTPrincipal>()!!.payload.getClaim("id").asInt()
                    val songId = call.parameters["id"]?.toIntOrNull()

                    if (songId == null) {
                        call.respond(HttpStatusCode.BadRequest, mapOf("error" to "ID inválido"))
                        return@delete
                    }

                    val eliminado = removeSong.execute(songId, userId)

                    if (eliminado) {
                        call.respond(HttpStatusCode.OK, mapOf("message" to "Canción eliminada"))
                    } else {
                        call.respond(HttpStatusCode.NotFound, mapOf("error" to "Canción no encontrada o sin permisos"))
                    }
                }

            }
        }
    }
}