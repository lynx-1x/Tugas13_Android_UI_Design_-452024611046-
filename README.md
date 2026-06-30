# Tugas 13 — App UI Design 
1. Identitas
Nama: Andika Kurniawan Yulianto
NIM: 452024611046


2. Deskripsi Aplikasi
Aplikasi Create Your Profile sebuah form sederhana yang dirancang khusus untuk
mendemonstrasikan penerapan Material Design: tema terang/gelap, tipografi adaptif (sp),
beberapa komponen interaktif dari Material Components Library, dan lokalisasi
multi-bahasa (Inggris sebagai bahasa default, Bahasa Indonesia sebagai bahasa alternatif).

3. Implementasi Sesuai Ketentuan

a. Styling & Themes
- Palet warna dasar (`colorPrimary`, `colorPrimaryVariant`, `colorSecondary`,
  `colorSecondaryVariant`, `colorSurface`, `colorOnSurface`, `colorError`, dst.)
  dikonfigurasi di `res/values/themes.xml` (`Theme.Tugas13`).
- Dark Theme didukung lewat konfigurasi alternatif di `res/values-night/themes.xml`
  dan `res/values-night/colors.xml`, yang otomatis aktif saat sistem dalam mode gelap
  (memanfaatkan parent `Theme.MaterialComponents.DayNight`).

b. Typography
- Type scale kohesif dibangun di atas `TextAppearance.MaterialComponents.*` bawaan:
  `TextAppearance.Tugas13.Headline`, `.Subtitle`, `.Body`, `.Caption` (lihat
  `res/values/themes.xml`).
- Seluruh ukuran teks didefinisikan dalam satuan **sp**, bukan dp, agar tetap adaptif
  terhadap pengaturan ukuran font/aksesibilitas pengguna.

c. Material Components (4 komponen interaktif diimplementasikan)
1. `TextInputLayout` + `TextInputEditText` — untuk input nama lengkap & email,
   lengkap dengan validasi dan pesan error inline.
2. `FloatingActionButton` di dalam **`CoordinatorLayout`** — tombol simpan cepat
   yang melayang di pojok kanan-bawah.
3. `MaterialCardView` — menampilkan ringkasan profil setelah data berhasil disimpan.
4. `ottomNavigationView` — navigasi bawah dengan 3 tab (Home/Favorites/Profile).
5. `Snackbar` — feedback visual setiap kali profil disimpan, validasi gagal,
   atau tab navigasi dipilih.

d. Localization & RTL
- Seluruh string user-facing diekstrak ke `res/values/strings.xml` (default: English),
  tidak ada hardcoded string di layout XML maupun kode Kotlin.
- Folder bahasa alternatif `res/values-b+id/strings.xml` berisi terjemahan lengkap
  ke Bahasa Indonesia.
- Layout (`activity_main.xml`) menggunakan atribut `start`/`end`
  (`paddingStart`, `paddingEnd`, `layout_marginEnd`, `layout_gravity="bottom|end"`, dll.)
  bukan `left`/`right`, sehingga otomatis menyesuaikan diri pada perangkat dengan
  bahasa RTL (mis. Arab/Ibrani) — `android:supportsRtl="true"` juga diaktifkan
  di `AndroidManifest.xml`.


5. Screenshoot

https://drive.google.com/drive/folders/1Jl9mNjrzrFmmkpMqeRC8pc-9ufzJE4A7?usp=drive_link

6.Urutan Tingkat Prioritas (Precedence): Theme vs Style vs View Attribute

Ketika sebuah View memiliki pengaturan warna/ukuran yang berbeda di tiga tempat
sekaligus — Theme, Style, dan View Attribute langsung — Android selalu mengikuti
urutan prioritas dari yang **paling spesifik** ke yang **paling umum**.
View Attribute yang ditulis langsung di tag XML (misalnya `android:textColor="#FF0000"`
pada satu `TextView` tertentu) memiliki prioritas **paling tinggi** dan akan selalu
menang, karena dianggap sebagai pengaturan paling eksplisit untuk view tersebut.
Di bawahnya ada **Style** (`style="..."`) yang diterapkan ke view itu — style berlaku
seperti "template" yang bisa dipakai ulang oleh banyak view sejenis, sehingga
prioritasnya lebih rendah daripada atribut langsung tetapi lebih tinggi daripada Theme.
Terakhir, **Theme** yang didefinisikan di level aplikasi/activity (`android:theme` di
Manifest atau `Theme.xml`) memiliki prioritas **paling rendah** karena cakupannya
paling luas — Theme hanya akan "terpakai" jika atribut yang sama tidak didefinisikan
ulang oleh Style maupun View Attribute. Singkatnya: **View Attribute > Style > Theme**.

## 7. Struktur Folder Penting
```
app/src/main/
├── java/com/example/tugas13_ui_design/
│   └── MainActivity.kt
└── res/
    ├── values/
    │   ├── themes.xml          (Light theme + Type scale)
    │   ├── colors.xml          (Palet warna light)
    │   └── strings.xml         (Default strings - English)
    ├── values-night/
    │   ├── themes.xml          (Dark theme override)
    │   └── colors.xml          (Palet warna dark)
    ├── values-b+id/
    │   └── strings.xml         (Terjemahan Bahasa Indonesia)
    ├── layout/
    │   └── activity_main.xml   (CoordinatorLayout + Material Components, RTL-ready)
    └── menu/
        └── bottom_nav_menu.xml
```
