# Quote of the Day

Aplikasi Android untuk Technical Test Android Developer.

Menampilkan quote harian dari [FavQs API](https://favqs.com/api#QOTD), dengan fitur menyimpan dan mengelola quote favorit secara lokal.

Imanuel Agung Praja Romuty

---

## Fitur

- **Home:** menampilkan quote dan author, refresh quote, tambah ke favorit, navigasi ke halaman favorit
- **Favorite:** daftar quote favorit (RecyclerView), hapus per item
- **Loading & error** di halaman Home

## Demo UI States

Di bagian bawah halaman Home dan Favorite terdapat panel **Demo UI States** untuk menampilkan state loading dan error saat demo atau presentasi, tanpa perlu mematikan koneksi internet. Tombol Loading, Error, dan Normal hanya untuk preview UI.

## Tech Stack

- Kotlin, XML Layout, ViewBinding
- Retrofit — `https://favqs.com/api/qotd`
- Room Database
- ViewModel + LiveData
- Koin (Dependency Injection)
- Navigation Component

## Cara Menjalankan

1. Clone repository
2. Buka project di Android Studio
3. Sync Gradle
4. Jalankan di emulator atau device (minSdk 26)

Build dari terminal (opsional):

```bash
./gradlew assembleDebug
```

## Struktur Project
Alur data sederhana: **Fragment → ViewModel → Repository → API / Room**

## Catatan

- Panel demo UI ssaya tampilkan untuk keperluanpresentasi
- SAya menambahkan untuk mengatasi duplikat data favorite

## Kontak

**Imanuel Agung Praja Romuty**  
Email: romuty16@gmail.com  
