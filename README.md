# Proyek Akhir Pemrograman Mobile
Event Management System

## Struktur Backend
File backend berada pada folder `proyek akhir`, terdiri dari:
- `event-api-php.php` → File API utama
- `event-api-tester.html` → Halaman testing API
- `event-db-schema.sql` → File struktur database

---
## Setup Database (XAMPP)
1. Jalankan **XAMPP**
2. Aktifkan **Apache** dan **MySQL**
3. Buka browser dan akses: **http://localhost/phpmyadmin**

4. Klik menu **Import**
5. Pilih file: event-db-schema.sql

6. Klik **Go**

**Catatan:**  
Nama database akan dibuat **otomatis** sesuai perintah  
`CREATE DATABASE` yang terdapat di dalam file `event-db-schema.sql`.

---
## Setup API
1. Pindahkan folder backend ke: C:\xampp\htdocs\event_api\
2. Pastikan konfigurasi database di file: **event-api-php.php**
   sudah sesuai dengan database yang di-import.

---

## Menjalankan Aplikasi Android
1. Buka project Android di **Android Studio**
2. Pastikan `BASE_URL` pada `RetrofitClient.kt` sesuai dengan lokasi API:
```kotlin
private const val BASE_URL = "http://10.0.2.2/event_api/"

Jalankan aplikasi menggunakan emulator atau device fisik.
