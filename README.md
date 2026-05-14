# PreMovie

PreMovie adalah aplikasi Android berbasis Java yang dikembangkan menggunakan Android Studio. Aplikasi ini dirancang untuk memberikan pengalaman mendengarkan soundtrack film secara praktis dan nyaman. Pengguna dapat memutar musik secara background meskipun aplikasi ditutup, menyimpan soundtrack favorit, serta melihat poster atau artwork film dengan fitur zoom menggunakan PhotoView.

---

## Fitur Utama

### Background Music Playback
Aplikasi memungkinkan pengguna tetap mendengarkan soundtrack meskipun aplikasi diminimize atau ditutup. Musik akan tetap berjalan di background menggunakan service pada Android.

### Add to Favorites
Pengguna dapat menyimpan soundtrack favorit ke dalam daftar khusus sehingga lebih mudah diakses kembali.

### PhotoView Integration
PreMovie menggunakan library PhotoView untuk memberikan fitur zoom in dan zoom out pada gambar poster atau artwork soundtrack.

### User Interface Sederhana dan Responsif
Tampilan aplikasi dibuat sederhana, mudah digunakan, dan nyaman untuk navigasi pengguna.

---

## Teknologi yang Digunakan

- Java
- Android Studio
- Android SDK
- MediaPlayer API
- PhotoView Library

---

## Dependency

### PhotoView
Library PhotoView digunakan untuk mendukung fitur zoom pada gambar.

```gradle
implementation 'com.github.chrisbanes:PhotoView:2.3.0'
```

---

## Struktur Project

```bash
PreMovie/
├── activities/
├── adapters/
├── models/
├── services/
├── fragments/
├── resources/
└── utils/
```

---

## Fungsionalitas Utama

### Music Playback Service
Aplikasi menggunakan background service agar musik tetap berjalan walaupun aplikasi ditutup atau berpindah halaman.

### Favorite Soundtrack
Pengguna dapat menambahkan soundtrack yang disukai ke daftar favorit untuk akses yang lebih cepat.

### Interactive Image Viewer
Poster film atau cover soundtrack dapat diperbesar menggunakan gesture zoom melalui PhotoView.

---

## Cara Menjalankan Project

1. Clone repository ini:

```bash
git clone https://github.com/username/premovie.git
```

2. Buka project menggunakan Android Studio.

3. Lakukan Gradle Sync.

4. Jalankan aplikasi menggunakan emulator atau perangkat Android.

---

## Requirement

- Android Studio
- Minimum SDK 21
- Java Development Kit (JDK)
