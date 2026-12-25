# Pertemuan 13 & 14 - MyFirebase (Cloud Firestore CRUD)

Aplikasi Android untuk manajemen data siswa yang terhubung dengan Firebase Cloud Firestore menggunakan Jetpack Compose, ViewModel, dan Navigation Compose.

## Fitur & Operasi CRUD
- **Read (Home):** Menampilkan daftar data siswa dari koleksi `siswa` di Cloud Firestore (`HomeScreen`, `HomeViewModel`)
- **Create (Entry):** Menambahkan data siswa baru dengan validasi form (`EntrySiswaScreen`, `EntryViewModel`)
- **Detail:** Menampilkan detail data satu siswa berdasarkan ID (`DetailSiswaScreen`, `DetailViewModel`)
- **Update (Edit):** Mengubah data siswa yang dipilih dan menyimpannya ke Cloud Firestore (`EditSiswaScreen`, `EditViewModel`)
- **Delete (Hapus):** Menghapus data siswa dengan dialog konfirmasi (`DeleteConfirmationDialog`, `hapusSatuSiswa`)

## Tangkapan Layar Hasil Running & Operasi (Full Screen)

### 1. Halaman Utama (Home Screen)
![Home Screen](screenshot_home.png)

### 2. Halaman Tambah Siswa (Entry Screen - Form Kosong)
![Entry Screen](screenshot_entry.png)

### 3. Operasi Pengisian Form & Validasi Tambah Siswa
![Entry Filled](screenshot_entry_filled.png)
