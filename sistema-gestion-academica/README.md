# Sistema de Gestion Academica

API REST con Spring Boot y PostgreSQL para administrar aprendices y programas de formacion.

## Arquitectura

La aplicacion utiliza una arquitectura por capas:

- `controller`: expone los endpoints REST y maneja las solicitudes HTTP.
- `service`: contiene las reglas de negocio.
- `repository`: acceso a datos con Spring Data JPA.
- `model`: entidades JPA de Aprendiz y Programa.
- `dto`: datos de entrada validados con Bean Validation.
- `exception`: manejo centralizado de errores HTTP.
- `config`: configuracion CORS.

La auditoria inicial no encontro `front-end/`, `db.json`, HTML, CSS ni JavaScript dentro del proyecto. Por esta razon se creo una interfaz institucional integrada en `src/main/resources/static/`, sin inventar datos ni reemplazar una interfaz previa.

## Requisitos

- Java 25 o una version compatible con la configuracion del proyecto.
- Maven 3.9 o superior.
- Docker Desktop 29 o superior.
- Docker Compose v2.
- PowerShell 5.1 o PowerShell 7.

## Configuracion

Copiar el archivo de ejemplo:

PowerShell:

```powershell
Copy-Item .env.example .env
```

Linux/macOS:

```bash
cp .env.example .env
```

El archivo `.env` no se debe subir al repositorio. Puede cambiar los valores de usuario y contraseña antes de iniciar.

## Iniciar PostgreSQL

Desde la raiz del proyecto:

```powershell
docker compose up -d
docker compose ps
docker compose logs postgres
```

El volumen nombrado `sistema_academico_postgres_data` conserva los datos. Las variables `DB_*` se usan tanto por Spring Boot como por Docker Compose.

## Ejecutar Spring Boot

Windows PowerShell:

```powershell
$env:DB_NAME="sistema_academico"
$env:DB_USER="postgres"
$env:DB_PASSWORD="change_me"
$env:DB_HOST="localhost"
$env:DB_PORT="5432"
.\mvnw.cmd spring-boot:run
```

Linux/macOS:

```bash
export DB_NAME=sistema_academico
export DB_USER=postgres
export DB_PASSWORD=change_me
export DB_HOST=localhost
export DB_PORT=5432
./mvnw spring-boot:run
```

La API queda en `http://localhost:8080`.

## Verificar el backend

```text
GET http://localhost:8080/health
```

PowerShell:

```powershell
Invoke-RestMethod http://localhost:8080/health
```

## Endpoints

### Salud

- `GET /health`

### Aprendices

- `GET /api/aprendices`
- `GET /api/aprendices/{id}`
- `POST /api/aprendices`
- `PUT /api/aprendices/{id}`
- `DELETE /api/aprendices/{id}`
- `GET /api/aprendices/buscar?texto={texto}`

Ejemplo de creación:

```json
{
  "documento": "1001234567",
  "nombres": "Ana Maria",
  "apellidos": "Ruiz Perez",
  "correo": "ana@example.com",
  "telefono": "3001234567",
  "fechaNacimiento": "2004-05-10",
  "ciudad": "Bogota",
  "estado": "activo"
}
```

### Programas

- `GET /api/programas`
- `GET /api/programas/{id}`
- `POST /api/programas`
- `PUT /api/programas/{id}`
- `DELETE /api/programas/{id}`

Ejemplo de creación:

```json
{
  "nombre": "Analisis y Desarrollo de Software",
  "codigo": "ADSO",
  "nivel": "Tecnólogo",
  "duracion": 24,
  "estado": "activo"
}
```

Los niveles validos son `Técnico` y `Tecnólogo`. Los estados validos son `activo` e `inactivo`.

## Pruebas

Las pruebas usan H2 en memoria, por lo que no requieren PostgreSQL ni modifican bases de datos externas.

Windows:

```powershell
.\mvnw.cmd test
.\mvnw.cmd package
```

Linux/macOS:

```bash
./mvnw test
./mvnw package
```

## Abrir el frontend

Con el backend iniciado, abrir:

```text
http://localhost:8080
```

La interfaz utiliza archivos estáticos servidos por Spring Boot y consume los endpoints REST directamente desde el mismo origen. No utiliza `json-server` ni datos ficticios.

La carpeta visual centralizada es:

- `src/main/resources/static/index.html`
- `src/main/resources/static/css/styles.css`
- `src/main/resources/static/js/api.js`
- `src/main/resources/static/js/app.js`

## Solucion de problemas

### PostgreSQL no inicia

- Confirmar que Docker Desktop esta ejecutandose.
- Revisar `docker compose ps` y `docker compose logs postgres`.
- Comprobar que el puerto configurado en `DB_PORT` este disponible.
- No modificar ni borrar el volumen salvo que se quiera perder la información y se tenga autorización; el proyecto no incluye comandos destructivos.

### Spring Boot no conecta

- Iniciar primero PostgreSQL.
- Verificar que `DB_HOST`, `DB_PORT`, `DB_NAME`, `DB_USER` y `DB_PASSWORD` coincidan con Docker Compose.
- `DB_HOST=localhost` se usa cuando Spring Boot corre fuera de Docker.

### Error CORS

El backend permite únicamente los origenes de desarrollo:

- `http://localhost:5500`
- `http://127.0.0.1:5500`

Para otro puerto o dominio se debe actualizar `CorsConfig.java` de forma explicita.
