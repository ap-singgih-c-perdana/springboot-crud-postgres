# Spring Boot CRUD (Java 21) + PostgreSQL 13

Stack:
- Spring Boot 3.5.3
- Java 21
- PostgreSQL 13
- Maven

## Jalankan cepat
1. **Start PostgreSQL 13** via Docker:
   ```bash
   docker compose up -d
   ```
2. **Run app**:
   ```bash
   ./mvnw spring-boot:run
   ```
   atau dengan Maven yang sudah terpasang:
   ```bash
   mvn spring-boot:run
   ```

Aplikasi akan jalan di `http://localhost:8080`.

## Endpoint CRUD (Entity: Book)
- `GET /api/books` — list semua buku
- `GET /api/books/{id}` — detail buku
- `POST /api/books` — buat buku
- `PUT /api/books/{id}` — update buku
- `DELETE /api/books/{id}` — hapus buku

Contoh JSON:
```json
{
  "title": "Clean Architecture",
  "author": "Robert C. Martin",
  "price": 199000
}
```

## Konfigurasi database
Di `src/main/resources/application.yml`:
```yml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/demo_db
    username: demo_user
    password: demo_pass
```

Ubah sesuai kebutuhan environment Anda.
