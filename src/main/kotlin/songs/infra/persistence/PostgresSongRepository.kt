package org.example.songs.infra.persistence

import org.example.catalog.infra.persistence.AlbumsTable
import org.example.catalog.infra.persistence.ArtistsTable
import org.example.songs.app.dto.SongResponse
import org.example.songs.domain.models.Song
import org.example.songs.domain.repository.SongRepository
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.transactions.transaction

class PostgresSongRepository : SongRepository {

    override fun findByUserId(userId: Int, queryArtist: String?): List<SongResponse> = transaction {
        val baseQuery = SongsTable
            .innerJoin(ArtistsTable, onColumn = { SongsTable.artistaId }, otherColumn = { ArtistsTable.id })
            .innerJoin(AlbumsTable, onColumn = { SongsTable.albumId }, otherColumn = { AlbumsTable.id })
            .selectAll()
            .where { SongsTable.usuarioId eq userId }

        if (!queryArtist.isNullOrBlank()) {
            baseQuery.andWhere { ArtistsTable.nombre.lowerCase() like "%${queryArtist.lowercase()}%" }
        }

        baseQuery.map {
            SongResponse(
                id = it[SongsTable.id],
                titulo = it[SongsTable.titulo],
                artistaId = it[ArtistsTable.id],
                artistaNombre = it[ArtistsTable.nombre],
                albumId = it[AlbumsTable.id],
                albumNombre = it[AlbumsTable.titulo]
            )
        }
    }

    override fun save(song: Song) {
        transaction {
            SongsTable.insert {
                it[this.usuarioId] = song.usuarioId
                it[this.titulo] = song.titulo
                it[this.artistaId] = song.artistaId
                it[this.albumId] = song.albumId
            }
        }
    }

    override fun update(songId: Int, userId: Int, nuevoTitulo: String): Boolean = transaction {
        SongsTable.update({ (SongsTable.id eq songId) and (SongsTable.usuarioId eq userId) }) {
            it[this.titulo] = nuevoTitulo
        } > 0
    }

    override fun delete(songId: Int, userId: Int): Boolean = transaction {
        SongsTable.deleteWhere { (id eq songId) and (usuarioId eq userId) } > 0
    }
}