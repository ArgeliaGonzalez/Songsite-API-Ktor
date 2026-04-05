package org.example.songs.app.dto

import kotlinx.serialization.Serializable

@Serializable
data class CreateSongRequest(val titulo: String, val artistaId: Int, val albumId: Int)

@Serializable
data class SongResponse(
    val id: Int,
    val titulo: String,
    val artistaId: Int,
    val artistaNombre: String,
    val albumId: Int,
    val albumNombre: String
)