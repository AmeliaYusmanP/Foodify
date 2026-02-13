# 🍽️ Foodify - Authentic Indonesian Recipe Manager

**Foodify** adalah aplikasi Android premium yang dirancang khusus untuk pecinta kuliner Nusantara. Aplikasi ini memungkinkan pengguna untuk menjelajahi, menyimpan, dan mengelola katalog resep masakan Indonesia mereka sendiri dengan pengalaman pengguna yang sangat halus dan desain yang elegan.

---

## ✨ Fitur Unggulan

*   **🚀 Smart Splash & Auto-Login**: Pengalaman pembuka yang cepat dengan sistem sesi. Masuk sekali, dan aplikasi akan mengingat Anda.
*   **📖 Interactive Onboarding**: Perkenalan fitur aplikasi dengan animasi slide yang informatif.
*   **🔐 Multi-User System**: Sistem registrasi dan login yang proper. Setiap pengguna memiliki "Buku Resep" pribadi yang tidak akan bercampur dengan pengguna lain.
*   **🖼️ Recipe CRUD (Create, Read, Update, Delete)**: 
    *   Tambah resep baru lengkap dengan foto dari galeri.
    *   Edit detail resep kapan saja.
    *   Hapus resep yang sudah tidak diperlukan.
*   **🔍 Real-time Search**: Cari masakan favorit Anda secara instan melalui kolom pencarian di Dashboard.
*   **❤️ Favourites System**: Tandai resep terbaik Anda sebagai favorit dengan animasi ikon hati yang *smooth*.
*   **👤 Profile Personalization**: Ubah foto profil dan nama pengguna Anda. Foto profil disimpan secara permanen di memori internal.
*   **🎨 Premium UI/UX**: 
    *   Logo kustom berbasis Vector (XML) yang tajam.
    *   Popup notifikasi kustom yang selaras dengan tema hijau Foodify.
    *   Transisi antar halaman yang sangat halus menggunakan Fragments.

---

## 🛠️ Tech Stack

Aplikasi ini dibangun menggunakan teknologi Android modern untuk memastikan stabilitas dan performa:

- **Language**: [Kotlin](https://kotlinlang.org/)
- **UI Framework**: XML dengan [Material Design 3](https://m3.material.io/)
- **Architecture**: Single Activity with Multiple Fragments (untuk navigasi yang smooth).
- **Image Loading**: [Coil](https://coil-kt.github.io/coil/) (Fast & Lightweight Image Loader).
- **Data Persistence**: 
    - `SharedPreferences` untuk sesi user dan preferensi.
    - `GSON` untuk serialisasi objek resep kompleks.
    - `Internal Storage` untuk penyimpanan foto permanen.
- **View Binding**: Untuk interaksi komponen UI yang aman dan efisien.

---

## 🚀 Cara Menjalankan Proyek

1. **Clone Repository**
   ```bash
   git clone https://github.com/username/foodify.git
   ```
2. **Buka di Android Studio**
   Tunggu hingga proses *Gradle Sync* selesai.
3. **Run Application**
   Gunakan Emulator atau Device fisik dengan minimal **Android 9.0 (API Level 28)**.

---

## 👤 Developer Profile

**Amelia Yusman Pramudita**  
**NIM**: 20230810009  
**Prodi**: Teknik Informatika  
**Universitas**: Universitas Kuningan  

---

Developed with ❤️ by **Amelia Yusman Pramudita**
