package org.example.songs.app

import org.example.songs.domain.repository.SongRepository

class UpdateSongTitle(private val repository: SongRepository) {
    fun execute(songId: Int, userId: Int, nuevoTitulo: String): Boolean {
        return repository.update(songId, userId, nuevoTitulo)
    }
}