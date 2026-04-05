package org.example.catalog.infra

import io.ktor.server.application.*
import org.example.catalog.infra.persistence.PostgresCatalogRepository
import org.example.catalog.infra.routing.catalogRoutes

fun Application.initCatalogModule() {
    val repository = PostgresCatalogRepository()
    catalogRoutes(repository)
}