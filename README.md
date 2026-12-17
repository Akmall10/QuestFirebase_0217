# Aplikasi Data Siswa Firebase (QuestFirebase_0217)

Aplikasi Android berbasis **Jetpack Compose** dan **Material 3** yang terintegrasi dengan **Firebase Firestore** untuk manajemen data siswa (CRUD: Create, Read, Update, Delete) dengan menerapkan arsitektur **MVVM (Model-View-ViewModel)**.

---

## 📱 Fitur Utama
1. **Tambah Data Siswa**: Menambahkan data siswa baru (Nama, Alamat, Telepon) ke database Firebase Firestore.
2. **Dashboard Data**: Menampilkan daftar seluruh siswa yang tersimpan secara *real-time*.
3. **Detail Siswa**: Melihat informasi lengkap data siswa yang dipilih.
4. **Edit Siswa**: Memperbarui informasi data siswa yang sudah ada.
5. **Hapus Data**: Menghapus data siswa dari database Firestore.

---

## 🛠️ Tech Stack & Dependencies
- **Jetpack Compose** (Deklaratif UI & Material 3)
- **Jetpack Navigation 3 / Compose Navigation** (Pengelolaan navigasi antar halaman)
- **ViewModel & StateFlow** (Manajemen state dan siklus hidup UI)
- **Firebase Firestore** (NoSQL Cloud Database)
- **Coroutines & Play Services Tasks** (Operasi asynchronous & `.await()`)

---

## 📸 Tampilan Antarmuka (Screenshots)

### 1. Form Tambah Data (`tambah_data`)
Form untuk memasukkan data siswa baru ke dalam sistem.
![Tambah Data](assets/tambah_data.png)

### 2. Dashboard Data (`dashboard_data`)
Halaman utama yang menampilkan daftar data siswa dari Firebase Firestore.
![Dashboard Data](assets/dashboard_data.png)

### 3. Detail Siswa (`detail_siswa`)
Halaman detail informasi siswa beserta opsi untuk menghapus atau mengedit data.
![Detail Siswa](assets/detail_siswa.png)

### 4. Edit Siswa (`edit_siswa`)
Form untuk mengubah atau memperbarui data siswa yang sudah ada.
![Edit Siswa](assets/edit_siswa.png)

### 5. Dashboard Setelah Edit (`dashboard_setelah_edit`)
Tampilan dashboard terbaru setelah data siswa berhasil diperbarui.
![Dashboard Setelah Edit](assets/dashboard_setelah_edit.png)

### 6. Dashboard Setelah Hapus (`dashboard_setelah_hapus`)
Tampilan dashboard setelah data siswa dihapus dari database.
![Dashboard Setelah Hapus](assets/dashboard_setelah_hapus.png)

---

## 🏗️ Struktur Proyek
```text
com.example.pam14/
├── modeldata/        # Data class (Siswa, DetailSiswa, UIStateSiswa)
├── repositori/       # Repository interface & Firebase implementation
├── ui/theme/         # Tema Material 3 (Color, Theme, Type)
├── view/             # Composable UI screens (Home, Entry, Detail, Edit, TopBar)
│   ├── controllNavigasi/ # Peta Navigasi & NavHost
│   └── route/        # Objek destinasi navigasi
└── viewmodel/        # ViewModel classes & PenyediaViewModel Factory
```

---

## 🚀 Cara Menjalankan
1. Clone repository ini ke komputer Anda.
2. Buka proyek menggunakan **Android Studio**.
3. Pastikan file konfigurasi `google-services.json` sudah berada di dalam folder `app/`.
4. Sinkronkan Gradle (`Sync Project with Gradle Files`).
5. Jalankan aplikasi pada Emulator atau Perangkat Android fisik.
