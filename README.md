# Backend API - Game Scoring System

Sistem backend REST API untuk mengelola skor pemain dalam game. Aplikasi ini dibangun menggunakan **Spring Boot** dan **H2 Database** untuk menyimpan dan mengelola data skor pemain.

## 📋 Daftar Isi

- [Fitur Utama](#fitur-utama)
- [Teknologi](#teknologi)
- [Struktur Proyek](#struktur-proyek)
- [Instalasi](#instalasi)
- [Cara Menjalankan](#cara-menjalankan)
- [API Endpoints](#api-endpoints)
- [Database](#database)
- [Struktur Data](#struktur-data)
- [Kontribusi](#kontribusi)

## 🎮 Fitur Utama

- **Manajemen Skor Pemain**: Simpan dan kelola skor pemain
- **Leaderboard**: Tampilkan 10 pemain dengan skor tertinggi
- **Submit Score**: API endpoint untuk submit skor baru
- **Game State Tracking**: Melacak status permainan pemain (health, posisi, dll)
- **H2 Console**: Akses database melalui browser untuk debugging

## 🛠️ Teknologi

| Komponen | Versi |
|----------|-------|
| **Java** | 26 |
| **Spring Boot** | 4.0.6 |
| **Spring Data JPA** | Latest |
| **H2 Database** | Latest |
| **Lombok** | Latest |
| **Maven** | 3.8+ |

## 📁 Struktur Proyek

```
PROJECT_PBO/
├── src/
│   ├── main/
│   │   ├── java/com/dishawo/backend_api/
│   │   │   ├── BackendApiApplication.java       # Entry point aplikasi
│   │   │   ├── controller/
│   │   │   │   └── ScoreController.java         # REST API endpoints
│   │   │   ├── service/
│   │   │   │   └── ScoreService.java            # Business logic layer
│   │   │   ├── repository/
│   │   │   │   └── ScoreRepository.java         # Data access layer
│   │   │   ├── model/
│   │   │   │   ├── PlayerScore.java             # Entity untuk skor pemain
│   │   │   │   └── GameState.java               # Model status game
│   │   │   └── engine/                          # Package untuk game logic
│   │   └── resources/
│   │       ├── application.properties           # Konfigurasi aplikasi
│   │       └── static/                          # Asset statis
│   └── test/
├── pom.xml                                      # Maven configuration
├── mvnw                                         # Maven wrapper (Linux/Mac)
├── mvnw.cmd                                     # Maven wrapper (Windows)
└── README.md

```

### Penjelasan Struktur

| Folder | Deskripsi |
|--------|-----------|
| **controller/** | REST API endpoints untuk menerima request HTTP |
| **service/** | Business logic dan proses bisnis aplikasi |
| **repository/** | Data Access Object untuk komunikasi dengan database |
| **model/** | Entity dan model data (PlayerScore, GameState) |
| **engine/** | Game engine logic (untuk pengembangan lebih lanjut) |
| **resources/** | Konfigurasi dan file statis |

## 🚀 Instalasi

### Prasyarat

- **Java 26** atau lebih baru
- **Maven 3.8** atau lebih baru
- **Git** (opsional)

### Langkah Instalasi

1. **Clone Repository**
   ```bash
   git clone https://github.com/budaquezeus/PROJECT_PBO.git
   cd PROJECT_PBO
   ```

2. **Build Proyek**
   ```bash
   ./mvnw clean install
   ```
   Atau di Windows:
   ```cmd
   mvnw.cmd clean install
   ```

## ▶️ Cara Menjalankan

### Menjalankan Aplikasi

```bash
./mvnw spring-boot:run
```

Atau di Windows:
```cmd
mvnw.cmd spring-boot:run
```

Aplikasi akan berjalan di **http://localhost:8080**

### Akses H2 Console

Buka browser dan akses:
```
http://localhost:8080/h2-console
```

**Konfigurasi H2 Console:**
- **JDBC URL**: `jdbc:h2:mem:testdb`
- **User Name**: `sa`
- **Password**: (kosong)

## 📡 API Endpoints

### 1. Get Leaderboard
Dapatkan 10 pemain dengan skor tertinggi

```http
GET /api/scores/leaderboard
```

**Response Example:**
```json
[
  {
    "id": 1,
    "username": "Elano_Ali",
    "score": 9500
  },
  {
    "id": 2,
    "username": "Ersha_Inspiration",
    "score": 8800
  }
]
```

### 2. Submit Score
Simpan skor pemain baru

```http
POST /api/scores/submit
Content-Type: application/json

{
  "username": "PlayerName",
  "score": 5000
}
```

**Response Example:**
```json
{
  "id": 3,
  "username": "PlayerName",
  "score": 5000
}
```

## 💾 Database

Aplikasi menggunakan **H2 Database** - database embedded yang tidak memerlukan instalasi terpisah.

### Konfigurasi Database (application.properties)

```properties
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.h2.console.enabled=true
```

### Tabel PlayerScore

| Kolom | Tipe | Keterangan |
|-------|------|-----------|
| `id` | BIGINT | Primary Key (auto-increment) |
| `username` | VARCHAR | Nama pemain |
| `score` | INT | Skor pemain |

## 📊 Struktur Data

### PlayerScore Entity

```java
@Entity
public class PlayerScore {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    private Integer score;
}
```

### GameState Model

```java
public class GameState {
    private String username;
    private int health;
    private int currentScore;
    private boolean isGameOver;
    private int x;  // Posisi X
    private int y;  // Posisi Y
}
```

## 🔄 Alur Aplikasi

1. **Request masuk** ke `ScoreController`
2. **Controller** memanggil method di `ScoreService`
3. **Service** melakukan validasi dan business logic
4. **Service** memanggil `ScoreRepository` untuk akses database
5. **Repository** berinteraksi dengan H2 Database
6. **Response** dikembalikan ke client dalam format JSON

## 📝 Contoh Penggunaan

### Menggunakan cURL

**Get Leaderboard:**
```bash
curl http://localhost:8080/api/scores/leaderboard
```

**Submit Score:**
```bash
curl -X POST http://localhost:8080/api/scores/submit \
  -H "Content-Type: application/json" \
  -d '{"username":"TestPlayer","score":7500}'
```

### Menggunakan Postman

1. Buat request baru
2. Pilih method **GET** atau **POST**
3. Masukkan URL: `http://localhost:8080/api/scores/[endpoint]`
4. Untuk POST, tambahkan JSON body
5. Klik Send

## 🔧 Konfigurasi

Konfigurasi dapat diubah di file `src/main/resources/application.properties`:

```properties
# Application name
spring.application.name=backend-api

# Database configuration
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

# JPA/Hibernate configuration
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect

# H2 Console (untuk debugging)
spring.h2.console.enabled=true
```

## 📦 Dependencies

Project menggunakan dependencies berikut (defined di `pom.xml`):

- **spring-boot-starter-web-mvc**: Web framework
- **spring-boot-starter-data-jpa**: ORM dan database abstraction
- **h2database**: In-memory database
- **lombok**: Code generation untuk getter/setter
- **spring-boot-starter-test**: Testing framework

## 🧪 Testing

Jalankan unit tests:
```bash
./mvnw test
```

## 🐛 Troubleshooting

### Port 8080 sudah digunakan
Ubah port di `application.properties`:
```properties
server.port=8081
```

### Error koneksi database
Pastikan H2 database dependency sudah terinstall dan konfigurasi benar di `application.properties`

### Build gagal
Pastikan Java version 26+ sudah terinstall:
```bash
java -version
```

## 📚 Resources

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [H2 Database](https://www.h2database.com/)
- [Lombok Documentation](https://projectlombok.org/)

## 📄 Lisensi

Project ini bersifat open source. Silakan gunakan dan modifikasi sesuai kebutuhan.

## ✨ Kontribusi

Untuk berkontribusi:

1. Fork repository ini
2. Buat branch fitur (`git checkout -b feature/AmazingFeature`)
3. Commit changes (`git commit -m 'Add some AmazingFeature'`)
4. Push ke branch (`git push origin feature/AmazingFeature`)
5. Buat Pull Request

## 👤 Author

**budaquezeus**
- GitHub: [@budaquezeus](https://github.com/budaquezeus)

---

**Last Updated**: July 2026
