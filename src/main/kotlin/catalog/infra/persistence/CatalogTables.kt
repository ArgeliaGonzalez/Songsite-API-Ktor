package org.example.catalog.infra.persistence

import org.jetbrains.exposed.sql.Table

object ArtistsTable : Table("artistas") {
    val id = integer("id").autoIncrement()
    val nombre = varchar("nombre", 150)
    override val primaryKey = PrimaryKey(id)
}

object AlbumsTable : Table("albumes") {
    val id = integer("id").autoIncrement()
    val titulo = varchar("titulo", 150)
    val artistaId = integer("artista_id").references(ArtistsTable.id)
    override val primaryKey = PrimaryKey(id)
}