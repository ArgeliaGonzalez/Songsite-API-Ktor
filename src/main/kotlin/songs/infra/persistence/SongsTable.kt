package org.example.songs.infra.persistence

import org.example.users.infra.persistence.UsersTable
import org.example.catalog.infra.persistence.ArtistsTable
import org.example.catalog.infra.persistence.AlbumsTable
import org.jetbrains.exposed.sql.Table

object SongsTable : Table("canciones") {
    val id = integer("id").autoIncrement()
    val titulo = varchar("titulo", 200)
    val usuarioId = integer("usuario_id").references(UsersTable.id)
    val artistaId = integer("artista_id").references(ArtistsTable.id)
    val albumId = integer("album_id").references(AlbumsTable.id)

    override val primaryKey = PrimaryKey(id)
}