# Laporan perubahan FloraSense

## Perubahan

- Menambahkan `interactions.js` dan `interactions.css`; tiap halaman memuat tambahan ini tanpa mengganti implementasi Java, POM, OWL, atau desain halaman yang sudah ada.
- Mengaktifkan favorit yang tersimpan di browser, pencarian dan filter katalog, pengurutan, tampilan kisi/baris, serta navigasi halaman untuk daftar tanaman yang ditampilkan.
- Mengaktifkan pilihan tanaman dan checklist perawatan dengan penyimpanan progres per tanaman.
- Mengaktifkan pilihan kondisi lingkungan, analisis gejala awal, dan tombol atur ulang pada halaman diagnosis.
- Membuat tombol detail menampilkan dialog informasi tanaman.
- Menambahkan galeri foto lokal pilihan dari katalog pada halaman Beranda.

## Foto katalog yang ditambahkan

Foto dipotong dari halaman profil varietas yang sesuai di *Katalog Hortikultura Tanaman Hias* dan disimpan di `assets/images/katalog/`:

- Ayu Pujiastuty Agrihorti dan Permata Agrihorti — anggrek Phalaenopsis.
- Alisha Agrihorti — krisan.
- Rosanda — mawar mini.
- Jamrud — anthurium.
- Dian Arum — sedap malam.
- Alika — gladiol.

Galeri menampilkan nama varietas dan kelompok tanaman sebagaimana tercantum pada katalog.

## Pemeriksaan yang dijalankan

- `mvn clean package -DskipTests` — **BUILD SUCCESS**; WAR dibuat di `target/FloraSense.war` (17.728.571 byte).
- Pemeriksaan isi WAR — berhasil; OWL, JSP, JavaScript, CSS, dan gambar katalog ditemukan di dalam arsip.
- Kompilasi semua JSP dengan Apache Tomcat Jasper 10.1.31 — **8 halaman dibuat, 0 kesalahan**.
- Pemeriksaan sintaks `main.js` dan `interactions.js` dengan Node.js — berhasil.
- Pemeriksaan langsung pemuatan OWL dan pencarian repository — **4.741 statement OWL**, **80 tanaman**; pencarian “Anggrek Bulan” menghasilkan 2 hasil, “Phalaenopsis amabilis” 1 hasil, dan “mawar” 14 hasil.

## Batas pemeriksaan

Tomcat 10.1 tidak tersedia sebagai server yang dapat dijalankan di lingkungan ini. Karena itu, deploy WAR dan uji halaman melalui HTTP/browser belum dilakukan. Maven juga dijalankan dengan `-DskipTests`; pemeriksaan yang tercantum di atas adalah build, kompilasi JSP, pemeriksaan aset WAR, pemeriksaan sintaks JavaScript, dan smoke check OWL/repository.
