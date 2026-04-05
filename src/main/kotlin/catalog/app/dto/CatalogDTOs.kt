package org.example.catalog.app.dto

import kotlinx.serialization.Serializable

@Serializable
data class ArtistResponse(val id: Int, val nombre: String)

@Serializable
data class AlbumResponse(val id: Int, val titulo: String, val artistaId: Int)