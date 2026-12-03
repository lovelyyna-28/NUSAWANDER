# Nusa Wander — Android Native (Kotlin + Jetpack Compose)

Implementasi awal aplikasi **Nusa Wander** (smart travel & budget planner) berdasarkan desain Google Stitch "Modern Tropical Editorial". Proyek ini memakai Kotlin, Jetpack Compose, Navigation Compose, Hilt, dan arsitektur Clean Architecture + MVVM.

> Catatan: tautan Stitch `https://stitch.google.com/projects/202046661380562356` tidak dapat di-fetch langsung (kemungkinan memerlukan login/JS). Analisis layar dilakukan dari export HTML lengkap di folder `stitch_nusa_wander_travel_planner`, terutama `modern_tropical_editorial/DESIGN.md`.

---

## 1. Analisis Halaman Utama Stitch

### Design system ("Modern Tropical Editorial")
- **Karakter:** editorial majalah perjalanan + presisi alat perencana anggaran. Tenang, terkurasi, hangat, bukan tropis neon/kartun.
- **Warna kunci:**
  - `Ocean #00253E` / `OceanDeep #173B57` — anchor merek, navigasi, judul, header tabel.
  - `Teal #278C83` — aksi utama/CTA, state aktif, rute terpilih.
  - `TealDark #006A63`, `Mint #96F3E8` — secondary/container.
  - `Sage #A8BFA3` — badge eco, progres itinerary.
  - `Sand #F4EBDD`, `Surface #FFF8F1`, `Card #FFFEFA` — kanvas hangat dan kartu.
  - `Coral #E98B70` — hanya untuk peringatan anggaran/flash promo.
- **Tipografi:** Playfair Display (headline/editorial) + Plus Jakarta Sans (body/label). Sementara memakai `FontFamily.Serif`/`SansSerif` agar build langsung jalan tanpa aset font.
- **Bentuk & ruang:** radius 12px (input, tombol, chip), 16px (kartu, sheet), pill 999px; gutter mobile 16px, desktop 32px; bayangan ambient bernuansa ocean.
- **Pola umum:** bottom navigation 5 slot dengan FAB tengah "Rencanakan Perjalanan", header dengan logo + judul halaman + notifikasi + profil, kartu putih di atas kanvas sand, sticky action tray di halaman detail.

### Daftar layar yang dianalisis
| Layar Stitch | Fokus UI | Implementasi Compose |
| --- | --- | --- |
| Beranda | Hero foto penuh dengan gradient gelap, pencarian + filter kategori, kartu destinasi horizontal, "Alur Pintar", kartu simulasi anggaran, CTA asisten AI, footer | `feature/home/HomeScreen.kt` |
| Katalog Destinasi | Header editorial, search + tombol filter, kategori dengan jumlah, kartu besar stack, panel pencarian cerdas AI | `feature/destination/DestinationCatalogScreen.kt` |
| Detail Destinasi (Borobudur) | Galeri + thumbnail, badge UNESCO, harga tiket, info jam/waktu ideal, fasilitas, narasi editorial, peta, tray aksi bawah | `feature/detail/DestinationDetailScreen.kt` |
| Rencanakan Perjalanan | Wizard 3 tahap: informasi utama, anggaran (field Rupiah + slider), preferensi (interest cards + prioritas), ringkasan konfigurasi | `feature/planning/TripPlanningScreen.kt` |
| Hasil Itinerary & Anggaran | Ringkasan perjalanan, kartu kalkulasi anggaran dengan progress bar segmen, timeline harian, alternatif AI, aksi simpan/unduh/ubah | `feature/result/ItineraryResultScreen.kt` |
| Itinerary Saya | Header koleksi, tab filter (Semua/Akan Datang/Selesai), kartu perjalanan dengan status, kesehatan anggaran, konfirmasi hapus | `feature/itinerary/MyItineraryScreen.kt` |
| Masuk / Daftar | Hero foto + tab Masuk/Daftar, form dengan validasi visual, ingat saya/syarat, Google login, tautan portal admin | `feature/auth/AuthScreen.kt` |
| Profil / Akun | Kartu identitas, statistik, menu (itinerary, tersimpan, pengaturan, bantuan, admin, keluar) | `feature/profile/ProfileScreen.kt` |
| Admin Portal Pengelola | Ribbon admin, identitas Riana Danuputri, stat 2x2, quick action, filter kategori, pencarian, daftar destinasi + Add/Edit bottom sheet | `feature/admin/AdminPortalScreen.kt` |
| Admin Dashboard (desktop) | Banner selamat datang, 4 metrik, direktori+tabel destinasi, distribusi kategori, log aktivitas, form tambah cepat | `feature/admin/AdminDashboardScreen.kt` |

---

## 2. Struktur Proyek

```
D:\NUSAWANDER
├── gradle/
│   ├── libs.versions.toml        # Version Catalog (AGP, Kotlin, KSP, Hilt, Compose, Coil)
│   └── wrapper/                  # Gradle wrapper 8.7
├── app/src/main/
│   ├── AndroidManifest.xml
│   ├── res/values/               # theme, colors, strings
│   └── java/id/nusawander/app/
│       ├── MainActivity.kt               # @AndroidEntryPoint + setContent
│       ├── NusaWanderApplication.kt      # @HiltAndroidApp
│       ├── core/
│       │   ├── designsystem/             # Color, Type, Theme, Components reusable
│       │   ├── navigation/               # AppDestinations + NusaAppNavigation
│       │   └── util/Format.kt            # formatRupiah / formatNumber
│       ├── domain/
│       │   ├── model/                    # Destination, Trip, Budget, Itinerary
│       │   ├── repository/               # Kontrak repository (tanpa Android)
│       │   └── usecase/                  # Get/Search/Generate/Save/CalculateBudget
│       ├── data/
│       │   ├── local/DummyData.kt        # URL gambar + katalog statis
│       │   └── repository/               # In-memory implementasi repository
│       ├── di/AppModule.kt               # Binds repository ke implementasi
│       └── feature/
│           ├── home/ ├── destination/ ├── detail/
│           ├── planning/ ├── result/ ├── itinerary/
│           ├── auth/ ├── profile/ └── admin/
└── README.md
```

Alur data: **Composable → ViewModel (StateFlow UiState) → UseCase → Repository (interface) → implementasi**. Domain layer tidak bergantung pada Android/Compose, sehingga mudah diuji atau diganti dengan Room/Retrofit later.

---

## 3. Dependensi Utama

Versi terpusat ada di `gradle/libs.versions.toml`:

| Dependensi | Versi | Fungsi |
| --- | --- | --- |
| AndroidX Core KTX | 1.15.0 | Kompatibilitas Activity/Compose/Coil |
| Android Gradle Plugin | 8.6.1 | Build Android |
| Kotlin | 2.0.21 | Bahasa + Compose compiler plugin |
| KSP | 2.0.21-1.0.28 | Pemroses anotasi Hilt |
| Hilt | 2.53 | Dependency injection |
| Hilt Navigation Compose | 1.2.0 | `hiltViewModel()` di Composable |
| Compose BOM | 2024.12.01 | Versi Compose konsisten |
| Navigation Compose | 2.8.5 | Routing antar layar |
| Lifecycle | 2.8.7 | ViewModel + collectAsStateWithLifecycle |
| Coil | 2.7.0 | Memuat gambar dari URL |
| Material Icons Extended | dari BOM | Ikon UI |

`compileSdk`/`targetSdk` = 35, `minSdk` = 24, Java 17.

---

## 4. Cara Menjalankan

1. Buka Android Studio → **Open** → pilih folder `D:\NUSAWANDER`.
2. Biarkan **Gradle Sync** selesai (wrapper Gradle 8.7 akan mengunduh dirinya sendiri jika belum ada).
3. Pastikan Android SDK terpasang. Jika `local.properties` belum ada, Android Studio akan membuatnya otomatis; Alternatif, buat manual:
   ```properties
   sdk.dir=C\:\\Users\\Laptop\\AppData\\Local\\Android\\Sdk
   ```
4. Jalankan via tombol **Run** / `Shift+F10`, atau lewat terminal:
   ```powershell
   .\gradlew.bat :app:assembleDebug
   ```

---

## 5. Status Implementasi & Catatan

- ✅ Seluruh layar utama Stitch sudah punya Composable + ViewModel masing-masing.
- ✅ Navigasi, bottom bar + FAB, design system, dan kalkulasi anggaran sudah tersambung.
- ✅ Admin portal/dashboard sudah bisa **tambah, edit, dan hapus** destinasi lewat repository in-memory (berlaku selama proses aplikasi hidup).
- ⚠️ Repository masih **in-memory** (data hilang saat proses aplikasi mati). Ganti `AppModule.kt` ke Room/API saat backend siap.
- ⚠️ Beberapa aksi masih placeholder (Unduh PDF, Google login, peta, notifikasi, pagination admin, ekspor data) sesuai ruang lingkup UI prototype.
- ⚠️ Font default memakai font sistem. Untuk identik dengan Stitch:
  1. Unduh `.ttf` Playfair Display + Plus Jakarta Sans.
  2. Letakkan di `app/src/main/res/font/`.
  3. Di `core/designsystem/Type.kt`, ganti `NusaFonts.Editorial`/`Functional` dengan `FontFamily(Font(R.font.nama_file))`.
- Gambar memakai URL dari export Stitch (`data/local/DummyData.kt`). Boleh diganti ke drawable lokal dengan mengubah `imageUrl`/`model`.

---

## 6. Arsitektur Singkat

```
UI (Composable)
   │  collectAsStateWithLifecycle(UiState)
   ▼
ViewModel ──事件──▶ UseCase ──▶ Repository interface ──▶ InMemory/Room/API
   ▲
   └── StateFlow<UiState> (single source of truth untuk layar)
```

Setiap layar memiliki `UiState` data class sendiri, event handler di ViewModel, dan Composable tanpa logika bisnis. Ini memudahkan pengujian unit pada `CalculateBudgetUseCase`, repository, dan ViewModel.
