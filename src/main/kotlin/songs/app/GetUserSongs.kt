package org.example.songs.app

import org.example.songs.app.dto.SongResponse
import org.example.songs.domain.repository.SongRepository

class GetUserSongs(private val repository: SongRepository) {
    fun execute(userId: Int, queryArtist: String?): List<SongResponse> {
        return repository.findByUserId(userId, queryArtist)
    }
}