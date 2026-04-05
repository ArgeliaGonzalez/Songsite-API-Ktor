package org.example.songs.app

import org.example.songs.domain.repository.SongRepository

class RemoveSongFromFavorites(private val repository: SongRepository) {
    fun execute(songId: Int, userId: Int): Boolean {
        return repository.delete(songId, userId)
    }
}