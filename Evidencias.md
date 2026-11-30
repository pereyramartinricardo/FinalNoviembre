# Evidencias de Pruebas de Endpoints (API REST)

A continuación se detallan las pruebas realizadas sobre los distintos endpoints de la aplicación utilizando Postman, incluyendo las capturas de pantalla y el detalle de las peticiones y respuestas obtenidas.

---

## 1. Registrar un Préstamo (`POST /api/prestamos/prestar`)

* **URL:** `http://localhost:8080/api/prestamos/prestar`
* **Método:** `POST`
* **Estado:** `200 OK`

![Captura POST Prestar](imagen.png)

### Detalle de la Petición (Request Body)
```json
{
  "codigoMaterial": "L001",
  "socioId": 2
}
```

### Detalle de la Respuesta (Response Body)
```json
{
  "mensaje": "Préstamo registrado con éxito",
  "codigoMaterial": "L001",
  "nombreSocio": "Martin Pereyra",
  "multaFinal": 0.0
}
```

---

## 2. Consultar Materiales Disponibles (`GET /api/materiales/disponibles`)

* **URL:** `http://localhost:8080/api/materiales/disponibles`
* **Método:** `GET`
* **Estado:** `200 OK`

![Captura GET Materiales Disponibles](imagen%20(1).png)

### Detalle de la Respuesta (Response Body)
```json
[
  {
    "codigo": "L002",
    "titulo": "Noches blancas",
    "tipo": "Libro",
    "detalleExtra": "Autor: Fiodor Dostoyevski",
    "disponible": true
  },
  {
    "codigo": "R001",
    "titulo": "Batman",
    "tipo": "Revista",
    "detalleExtra": "Edición N°: 245",
    "disponible": true
  }
]
```

---

## 3. Devolver un Préstamo (`POST /api/prestamos/devolver`)

* **URL:** `http://localhost:8080/api/prestamos/devolver`
* **Método:** `POST`
* **Estado:** `200 OK`

![Captura POST Devolver](imagen%20(2).png)

### Detalle de la Petición (Request Body)
```json
{
  "codigoMaterial": "L001",
  "socioId": 2,
  "diasAtraso": 3,
  "tipoEstrategia": "FIN_DE_SEMANA"
}
```

### Detalle de la Respuesta (Response Body)
```json
{
  "mensaje": "Devolución procesada con éxito",
  "codigoMaterial": "L001",
  "nombreSocio": "Martin Pereyra",
  "multaFinal": 250.0
}
```

---

## 4. Depurar Socios Duplicados (`POST /api/socios/depurar-duplicados`)

* **URL:** `http://localhost:8080/api/socios/depurar-duplicados`
* **Método:** `POST`
* **Estado:** `200 OK`

![Captura POST Depurar Duplicados](imagen%20(3).png)

### Detalle de la Petición (Request Body)
```json
[
  { "id": 1, "nombre": "Juan Perez", "dni": "35111222", "premium": false },
  { "id": 2, "nombre": "Martin Pereyra", "dni": "40775431", "premium": true },
  { "id": 3, "nombre": "Juan Duplicado", "dni": "35111222", "premium": false }
]
```

### Detalle de la Respuesta (Response Body)
```json
[
  "35111222",
  "38444555"
]
```