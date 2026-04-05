package org.example.catalog.infra.persistence

import org.example.catalog.app.dto.ArtistResponse
import org.example.catalog.app.dto.AlbumResponse
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.transactions.transaction

class PostgresCatalogRepository {
    fun getAllArtists(): List<ArtistResponse> = transaction {
        ArtistsTable.selectAll().map {
            ArtistResponse(it[ArtistsTable.id], it[ArtistsTable.nombre])
        }
    }

    fun getAlbumsByArtist(artistId: Int): List<AlbumResponse> = transaction {
        AlbumsTable.selectAll()
            .where { AlbumsTable.artistaId eq artistId }
            .map {
                AlbumResponse(it[AlbumsTable.id], it[AlbumsTable.titulo], it[AlbumsTable.artistaId])
            }
    }
}