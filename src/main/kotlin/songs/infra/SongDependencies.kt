package org.example.songs.infra

import io.ktor.server.application.*
import org.example.songs.app.AddSongToFavorites
import org.example.songs.app.GetUserSongs
import org.example.songs.app.RemoveSongFromFavorites
import org.example.songs.app.UpdateSongTitle
import org.example.songs.infra.persistence.PostgresSongRepository
import org.example.songs.infra.routing.songRoutes

fun Application.initSongsModule() {
    val repository = PostgresSongRepository()
    songRoutes(
        getSongs = GetUserSongs(repository),
        addSong = AddSongToFavorites(repository),
        updateSong = UpdateSongTitle(repository),
        removeSong = RemoveSongFromFavorites(repository)
    )
}