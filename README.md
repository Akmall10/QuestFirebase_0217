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
<img width="1917" height="1078" alt="Screenshot 2026-12-17 205835" src="https://github.com/user-attachments/assets/b776d284-14ca-4608-a78b-debff986a3a2" />

### 2. Dashboard Data (`dashboard_data`)
Halaman utama yang menampilkan daftar data siswa dari Firebase Firestore.
<img width="1917" height="1078" alt="Screenshot 2026-12-17 205841" src="https://github.com/user-attachments/assets/4f1da064-719d-4fa5-801c-313eb41a7071" />

### 3. Detail Siswa (`detail_siswa`)
Halaman detail informasi siswa beserta opsi untuk menghapus atau mengedit data.
<img width="1917" height="1078" alt="Screenshot 2026-12-17 205847" src="https://github.com/user-attachments/assets/3ab60769-793e-4182-b582-8bf60b9853c6" />

### 4. Edit Siswa (`edit_siswa`)
Form untuk mengubah atau memperbarui data siswa yang sudah ada.
<img width="1917" height="1078" alt="Screenshot 2026-12-17 205900" src="https://github.com/user-attachments/assets/9cb89cb3-485e-41f2-9140-3611fd1c8d48" />

### 5. Dashboard Setelah Edit (`dashboard_setelah_edit`)
Tampilan dashboard terbaru setelah data siswa berhasil diperbarui.
<img width="1917" height="1078" alt="Screenshot 2026-12-17 205924" src="https://github.com/user-attachments/assets/3ec50012-fb29-4177-b49b-8cf7925dfa2d" />

### 6. Dashboard Setelah Hapus (`dashboard_setelah_hapus`)
Tampilan dashboard setelah data siswa dihapus dari database.
<img width="1821" height="1068" alt="Screenshot 2026-12-17 205951" src="https://github.com/user-attachments/assets/a5827ff6-be96-47a3-a891-b9dd36257369" />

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
