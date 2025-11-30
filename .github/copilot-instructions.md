# AI Coding Agent Instructions for demo-api# AI Coding Agent Instructions for demo-api



## Project Overview## Project Overview

Spring Boot 3.5.3 Pure REST API Backend. Dirancang untuk dipisahkan dari frontend (separated backend-frontend architecture). Menggunakan MySQL, JPA, dan token-based authentication dengan BCrypt.Spring Boot 3.5.3 Pure REST API Backend. Dirancang untuk dipisahkan dari frontend (separated backend-frontend architecture). Menggunakan MySQL, JPA, dan token-based authentication dengan BCrypt.



## Architecture Patterns## Architecture Patterns



### REST API Only### REST API Only

- Semua controllers menangani `/api/*` endpoints dan return `WebResponse<T>` JSON- Semua controllers menangani `/api/*` endpoints dan return `WebResponse<T>` JSON

- Tidak ada server-side rendering atau session management- Tidak ada server-side rendering atau session management

- Frontend terpisah akan mengkonsumsi API ini- Frontend terpisah akan mengkonsumsi API ini



### Authentication Strategy### Authentication Strategy

Token-based authentication only:Token-based authentication only:

- Client mengirim credentials → `/api/auth/login` → return token- Client mengirim credentials → `/api/auth/login` → return token

- Setiap request API authenticated menggunakan `X-API-TOKEN` header- Setiap request API authenticated menggunakan `X-API-TOKEN` header

- `UserArgumentResolver` otomatis validates token & expiry → inject `User` object ke controller methods- `UserArgumentResolver` otomatis validates token & expiry → inject `User` object ke controller methods

- Token valid 30 hari, disimpan di database dengan `tokenExpiredAt`- Token valid 30 hari, disimpan di database dengan `tokenExpiredAt`



### Custom Argument Resolution### Custom Argument Resolution

`User` parameters in REST controllers auto-resolve via `UserArgumentResolver`:`User` parameters in REST controllers auto-resolve via `UserArgumentResolver`:

- Extracts `X-API-TOKEN` from request header- Extracts `X-API-TOKEN` from request header

- Validates token exists and hasn't expired (`tokenExpiredAt < System.currentTimeMillis()`)- Validates token exists and hasn't expired (`tokenExpiredAt < System.currentTimeMillis()`)

- Throws `ResponseStatusException(UNAUTHORIZED)` if invalid- Throws `ResponseStatusException(UNAUTHORIZED)` if invalid

- Contoh: `public WebResponse<UserResponse> get(User user)` - tidak perlu `@RequestHeader`- Contoh: `public WebResponse<UserResponse> get(User user)` - tidak perlu `@RequestHeader`



### Response Wrapper Pattern### Response Wrapper Pattern

Semua API responses menggunakan `WebResponse<T>` dengan struktur:Semua API responses menggunakan `WebResponse<T>` dengan struktur:

- `data`: Success payload- `data`: Success payload

- `errors`: Error message string- `errors`: Error message string

- `paging`: Optional `PagingResponse` untuk paginated results- `paging`: Optional `PagingResponse` untuk paginated results



### Error Handling### Error Handling

`ErrorController` (@RestControllerAdvice) menangkap:`ErrorController` (@RestControllerAdvice) menangkap:

- `ConstraintViolationException` → 400 dengan validation errors- `ConstraintViolationException` → 400 dengan validation errors

- `ResponseStatusException` → status code + reason sebagai error message- `ResponseStatusException` → status code + reason sebagai error message



### CORS Configuration### CORS Configuration

CORS sudah dikonfigurasi di `WebConfiguration` untuk:CORS sudah dikonfigurasi di `WebConfiguration` untuk:

- Allowed origins: `localhost:3000`, `localhost:5173` (React/Vite default)- Allowed origins: `localhost:3000`, `localhost:5173` (React/Vite default)

- Allowed methods: GET, POST, PUT, PATCH, DELETE, OPTIONS- Allowed methods: GET, POST, PUT, PATCH, DELETE, OPTIONS

- Exposed headers: `X-API-TOKEN` untuk akses token dari frontend- Exposed headers: `X-API-TOKEN` untuk akses token dari frontend

- **Update `allowedOrigins` sesuai domain frontend production Anda**- **Update `allowedOrigins` sesuai domain frontend production Anda**



## Database Schema## Database Schema

MySQL database: `belajar_spring_restful_api`MySQL database: `belajar_spring_restful_api`

- `users` (username PK, token UNIQUE, token_expired_at)- `users` (username PK, token UNIQUE, token_expired_at)

- `contacts` (id PK, username FK → users)- `contacts` (id PK, username FK → users)

- `addresses` (id PK, contact_id FK → contacts) - note: table name is "adresses" in SQL but entity is "addresses"- `addresses` (id PK, contact_id FK → contacts) - note: table name is "adresses" in SQL but entity is "addresses"



## Development Workflows## Development Workflows



### Running the Application### Running the Application

```powershell```powershell

# Start MySQL dan pastikan database sudah dibuat (lihat database.sql)# Start MySQL dan pastikan database sudah dibuat (lihat database.sql)

./mvnw spring-boot:run./mvnw spring-boot:run

# Atau gunakan Maven wrapper: mvnw.cmd spring-boot:run# Atau gunakan Maven wrapper: mvnw.cmd spring-boot:run

``````



### Testing### Testing

- Tests menggunakan `@SpringBootTest` + `@AutoConfigureMockMvc` dengan `MockMvc`- Tests menggunakan `@SpringBootTest` + `@AutoConfigureMockMvc` dengan `MockMvc`

- `@BeforeEach` membersihkan database via repositories (`userRepository.deleteAll()`)- `@BeforeEach` membersihkan database via repositories (`userRepository.deleteAll()`)

- Test API endpoints dengan file `.http` di project root (VS Code REST Client)- Test API endpoints dengan file `.http` di project root (VS Code REST Client)

- Contoh token di `test.http`: `X-API-TOKEN: d1c8a245-f8e0-4608-a65d-f2701e4c20cb`- Contoh token di `test.http`: `X-API-TOKEN: d1c8a245-f8e0-4608-a65d-f2701e4c20cb`



### Frontend Development### Frontend Development

Backend ini **tidak memiliki UI/frontend**. Untuk development:Backend ini **tidak memiliki UI/frontend**. Untuk development:

1. Jalankan backend di port 8080 (default)1. Jalankan backend di port 8080 (default)

2. Buat frontend terpisah (React, Vue, Angular, dll) di port berbeda2. Buat frontend terpisah (React, Vue, Angular, dll) di port berbeda

3. Frontend mengakses API melalui `http://localhost:8080/api/*`3. Frontend mengakses API melalui `http://localhost:8080/api/*`

4. Kirim `X-API-TOKEN` header untuk authenticated requests4. Kirim `X-API-TOKEN` header untuk authenticated requests



## Code Conventions## Code Conventions



### Password Handling### Password Handling

Gunakan library `jBCrypt` untuk hashing password:Gunakan library `jBCrypt` untuk hashing password:

```java```java

import org.mindrot.jbcrypt.BCrypt;import org.mindrot.jbcrypt.BCrypt;



// Hash password// Hash password

user.setPassword(BCrypt.hashpw(request.getPassword(), BCrypt.gensalt()));user.setPassword(BCrypt.hashpw(request.getPassword(), BCrypt.gensalt()));



// Verify password// Verify password

BCrypt.checkpw(request.getPassword(), user.getPassword())BCrypt.checkpw(request.getPassword(), user.getPassword())

``````



### Validation### Validation

Inject `ValidationService` and call `validate(request)` first in service methods:Inject `ValidationService` and call `validate(request)` first in service methods:

```java```java

validationService.validate(request);  // Throws ConstraintViolationExceptionvalidationService.validate(request);  // Throws ConstraintViolationException

``````



### Entity Relationships### Entity Relationships

- JPA entities use Lombok `@Getter/@Setter/@AllArgsConstructor/@NoArgsConstructor`- JPA entities use Lombok `@Getter/@Setter/@AllArgsConstructor/@NoArgsConstructor`

- Bidirectional mappings: `@OneToMany(mappedBy="...")` + `@ManyToOne/@JoinColumn`- Bidirectional mappings: `@OneToMany(mappedBy="...")` + `@ManyToOne/@JoinColumn`

- Example: `User` ←→ `Contact` ←→ `Address`- Example: `User` ←→ `Contact` ←→ `Address`



### API Endpoint Patterns### API Endpoint Patterns

```java```java

@PostMapping(path = "/api/resource", consumes = APPLICATION_JSON, produces = APPLICATION_JSON)@PostMapping(path = "/api/resource", consumes = APPLICATION_JSON, produces = APPLICATION_JSON)

public WebResponse<T> create(User user, @RequestBody Request request) { ... }public WebResponse<T> create(User user, @RequestBody Request request) { ... }



@GetMapping(path = "/api/resource/{id}", produces = APPLICATION_JSON)@GetMapping(path = "/api/resource/{id}", produces = APPLICATION_JSON)

public WebResponse<T> get(User user, @PathVariable("id") String id) { ... }public WebResponse<T> get(User user, @PathVariable("id") String id) { ... }

``````



### Pagination### Pagination

Search endpoints use Spring's `Page<T>`:Search endpoints use Spring's `Page<T>`:

```java```java

Page<ContactResponse> results = contactService.search(user, request);Page<ContactResponse> results = contactService.search(user, request);

return WebResponse.<List<...>>builder()return WebResponse.<List<...>>builder()

    .data(results.getContent())    .data(results.getContent())

    .paging(PagingResponse.builder()    .paging(PagingResponse.builder()

        .currentPage(results.getNumber())        .currentPage(results.getNumber())

        .totalPage(results.getTotalPages())        .totalPage(results.getTotalPages())

        .size(results.getSize())        .size(results.getSize())

        .build())        .build())

    .build();    .build();

``````



## Key Files## Key Files

- `WebConfiguration.java`: Registers custom argument resolvers + CORS configuration- `WebConfiguration.java`: Registers custom argument resolvers + CORS configuration

- `UserArgumentResolver.java`: Token authentication logic untuk API- `UserArgumentResolver.java`: Token authentication logic untuk API

- `docs/`: API specifications (user.md, contact.md, address.md)- `docs/`: API specifications (user.md, contact.md, address.md)

- `database.sql`: Schema definition- `database.sql`: Schema definition



## Security Notes## Security Notes

- Semua routes menggunakan token-based authentication via `X-API-TOKEN` header- Semua routes menggunakan token-based authentication via `X-API-TOKEN` header

- Token expiration checked dalam milliseconds (epoch time)- Token expiration checked dalam milliseconds (epoch time)

- Tidak ada session management atau cookies- Tidak ada session management atau cookies



## Common Pitfalls## Common Pitfalls

- Jangan manually check `X-API-TOKEN` di controllers - biarkan resolver yang handle- Jangan manually check `X-API-TOKEN` di controllers - biarkan resolver yang handle

- Table name mismatch: SQL memiliki "adresses", tapi entity menggunakan "addresses"- Table name mismatch: SQL memiliki "adresses", tapi entity menggunakan "addresses"

- CORS harus dikonfigurasi untuk mengizinkan frontend domain tertentu- CORS harus dikonfigurasi untuk mengizinkan frontend domain tertentu

