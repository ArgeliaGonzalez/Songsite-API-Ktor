package org.example.songs.app

import org.example.songs.domain.models.Song
import org.example.songs.domain.repository.SongRepository

class AddSongToFavorites(private val repository: SongRepository) {
    fun execute(userId: Int, titulo: String, artistaId: Int, albumId: Int) {
        val song = Song(titulo = titulo, usuarioId = userId, artistaId = artistaId, albumId = albumId)
        repository.save(song)
    }
}