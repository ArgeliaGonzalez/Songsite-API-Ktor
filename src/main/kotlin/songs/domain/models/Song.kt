package org.example.songs.domain.models

data class Song(
    val id: Int = 0,
    val titulo: String,
    val usuarioId: Int,
    val artistaId: Int,
    val albumId: Int
)