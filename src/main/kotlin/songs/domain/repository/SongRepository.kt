package org.example.songs.domain.repository

import org.example.songs.app.dto.SongResponse
import org.example.songs.domain.models.Song

interface SongRepository {
    fun findByUserId(userId: Int, queryArtist: String?): List<SongResponse>
    fun save(song: Song)
    fun update(songId: Int, userId: Int, nuevoTitulo: String): Boolean
    fun delete(songId: Int, userId: Int): Boolean
}