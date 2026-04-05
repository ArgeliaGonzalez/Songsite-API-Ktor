# Songsite — API REST

> Documentación técnica del backend para la gestión de canciones favoritas.  
> El sistema permite el registro de usuarios, consulta de catálogo precargado y administración de listas personales.

---

## Tabla de Contenidos

- [Información de Conexión](#información-de-conexión)
- [Autenticación](#autenticación)
- [Módulo de Autenticación](#1-módulo-de-autenticación)
- [Módulo de Catálogo](#2-módulo-de-catálogo)
- [Módulo de Canciones](#3-módulo-de-canciones)

---

## Información de Conexión

| Parámetro         | Valor                             |
|-------------------|-----------------------------------|
| URL Base          | `http://localhost:8080/api/v1`    |
| Puerto            | `8080`                            |
| Formato de datos  | `application/json`                |

---

## Autenticación

Los endpoints del módulo de canciones requieren autenticación mediante **JWT**. Incluye el token en cada petición protegida usando la siguiente cabecera HTTP:

```
Authorization: Bearer <tu_token_jwt>
```

---

## 1. Módulo de Autenticación

**Base:** `/users`

---

### Registrar Usuario

```
POST /users/register
```

**Auth requerida:** No

**Body — `application/json`**
```json
{
  "email": "usuario@correo.com",
  "passwordRaw": "password123",
  "username": "NombreUsuario"
}
```

---

### Iniciar Sesión

```
POST /users/login
```

**Auth requerida:** No

**Body — `application/json`**
```json
{
  "email": "usuario@correo.com",
  "passwordRaw": "password123"
}
```

**Respuesta exitosa — `200 OK`**

Devuelve un objeto con los campos `token` y `username`.

---

## 2. Módulo de Catálogo

**Base:** `/catalog`

> Todos los endpoints de este módulo son **públicos** y no requieren token.

---

### Obtener Lista de Artistas

```
GET /catalog/artists
```

**Auth requerida:** No

---

### Obtener Álbumes por Artista

```
GET /catalog/artists/{id}/albums
```

**Auth requerida:** No

| Parámetro | Tipo    | Descripción              |
|-----------|---------|--------------------------|
| `id`      | Integer | ID del artista a consultar |

---

## 3. Módulo de Canciones

**Base:** `/songs`

> Todos los endpoints de este módulo **requieren** la cabecera `Authorization`.

---

### Listar Favoritos

```
GET /songs
```

**Auth requerida:** Sí

**Parámetros de consulta opcionales**

| Parámetro | Tipo   | Descripción                                 |
|-----------|--------|---------------------------------------------|
| `artist`  | String | Filtra resultados por coincidencia parcial  |

**Ejemplo:**
```
GET /songs?artist=Beatles
```

---

### Agregar Canción

```
POST /songs
```

**Auth requerida:** Sí

**Body — `application/json`**
```json
{
  "titulo": "Nombre de la canción",
  "artistaId": 1,
  "albumId": 1
}
```

| Campo       | Tipo    | Descripción              |
|-------------|---------|--------------------------|
| `titulo`    | String  | Nombre de la canción     |
| `artistaId` | Integer | ID del artista           |
| `albumId`   | Integer | ID del álbum             |

---

### Editar Título de Canción

```
PUT /songs/{id}
```

**Auth requerida:** Sí

**Body — `application/json`**
```json
{
  "titulo": "Nuevo título",
  "artistaId": 1,
  "albumId": 1
}
```

> **Nota:** Los campos `artistaId` y `albumId` son requeridos por el DTO, pero la operación únicamente actualiza el valor de `titulo`.

---

### Eliminar de Favoritos

```
DELETE /songs/{id}
```

**Auth requerida:** Sí

| Parámetro | Tipo    | Descripción                        |
|-----------|---------|------------------------------------|
| `id`      | Integer | ID de la canción a eliminar        |

---

<div align="center">

**Songsite** · Backend · v1.0

</div>