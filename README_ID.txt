DITDUT FLOATING AI PRO — PANDUAN ANDROID

ISI PROYEK
- MainActivity.java: layar utama WebView dan jembatan JavaScript ke Android.
- FloatingService.java: bubble AI yang bisa dipindah dan panel mengambang.
- app/src/main/assets/index.html: dashboard, AI tutor offline sederhana, CBT latihan, pengaturan aksen.
- AndroidManifest.xml: izin overlay, notifikasi, dan foreground service.

CARA BUILD APK
1. Salin folder proyek ke komputer atau perangkat yang menjalankan AndroidIDE/Android Studio.
2. Buka folder DITDUT_FLOATING_AI_PRO sebagai proyek Gradle.
3. Pastikan Android SDK Platform 35 dan JDK 17 tersedia.
4. Tunggu Gradle Sync selesai.
5. Pilih Build > Build APK(s).
6. APK debug biasanya berada di app/build/outputs/apk/debug/app-debug.apk.
7. Pindahkan APK ke HP, lalu instal. Izinkan instalasi dari sumber tersebut bila Android memintanya.

PENGGUNAAN
1. Buka DITDUT FLOATING AI PRO.
2. Tekan AKTIFKAN FLOATING AI.
3. Android akan membuka halaman izin "Tampil di atas aplikasi lain".
4. Aktifkan izin untuk DITDUT FLOATING AI PRO.
5. Kembali ke aplikasi dan tekan AKTIFKAN FLOATING AI lagi.
6. Bubble AI akan muncul. Geser untuk memindahkan, ketuk untuk membuka panel.

CATATAN KOMPATIBILITAS
- Proyek ini memakai Android Native Java + WebView.
- Acode cocok untuk mengedit HTML/CSS/JS, tetapi tidak otomatis mengompilasi proyek Android Native menjadi APK.
- Untuk build native gunakan Android Studio atau AndroidIDE yang mendukung Gradle dan Android SDK.
- Android 13+ dapat meminta izin notifikasi.
- Android 14+ menerapkan aturan khusus foreground service. Jika perangkat menolak service, cek izin notifikasi, izin overlay, dan log build.
- Beberapa merek HP dapat membatasi aplikasi berjalan di latar belakang. Atur baterai ke unrestricted bila bubble berhenti, jika opsi tersedia.
- AI Tutor bawaan adalah panduan offline sederhana, bukan chatbot generatif online.
- Tidak ada fitur bypass ujian, anti-cheat, atau manipulasi aplikasi lain.
- Overlay hanya digunakan setelah pengguna mengaktifkannya sendiri dan memberi izin Android.

PENGEMBANGAN SELANJUTNYA
Untuk AI online sungguhan, tambahkan backend aman yang menyimpan API key di server. Jangan menaruh API key rahasia langsung di HTML atau APK.
