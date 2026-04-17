# Tugas Mobile Computing - LoL Legends App

Aplikasi Android berbasis Jetpack Compose yang menampilkan daftar Champion dari League of Legends menggunakan REST API (Data Dragon Riot Games). Aplikasi ini dirancang dengan tema futuristik dan minimalis khas game MOBA.

## Identitas Mahasiswa
- **Nama:** Ilhan Miptah Fauzi
- **NIM:** 2241008
- **Mata Kuliah:** Mobile Computing

## Fitur Utama
- **REST API Integration:** Mengambil data champion secara real-time dari API Riot Games.
- **Futuristic UI/UX:** Desain antarmuka gelap (Dark Mode) dengan aksen emas dan biru Hextech.
- **Champion Detail:** Informasi mendalam mengenai setiap champion, termasuk statistik dasar (Attack, Defense, Magic, Difficulty) dan biografi singkat.
- **Background Music:** Musik tema League of Legends yang berputar secara otomatis (looping) untuk meningkatkan user experience.
- **Dynamic Image Loading:** Menggunakan library Coil untuk memuat gambar splash art champion berkualitas tinggi secara efisien.

## Teknologi yang Digunakan
- **Bahasa:** Kotlin
- **UI Framework:** Jetpack Compose (Modern Android UI)
- **Networking:** Retrofit & Gson
- **Image Loading:** Coil
- **Navigation:** Jetpack Navigation Compose
- **Concurrency:** Kotlin Coroutines & Flow

## Screenshot Aplikasi
Berikut adalah tampilan dari aplikasi yang telah dijalankan:

| List Champion | Detail Champion |
|---------------|-----------------|
| ![List](Screenshot/Screenshot_20260418_025800.png) | ![Detail](Screenshot/Screenshot_20260418_025825.png) |

## Cara Menjalankan
1. Clone atau download repository ini.
2. Pastikan file `lol_theme.mp3` sudah ada di folder `app/src/main/res/raw/`.
3. Buka di Android Studio (Koala atau versi terbaru).
4. Klik **Sync Project with Gradle Files**.
5. Jalankan aplikasi di Emulator atau Perangkat Android (Minimal API 26).

---
© 2024 Ilhan Miptah Fauzi - 2241008
