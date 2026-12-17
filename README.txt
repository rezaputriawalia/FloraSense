FLORASENSE - PROYEK NETBEANS (MAVEN WEB APPLICATION)
===================================================

ISI
- Kode tampilan asli yang kamu kirim dipindahkan ke JSP:
  home.jsp, explore.jsp, care.jsp, diagnosis.jsp, about.jsp, search.jsp.
- Halaman detail dibuat sebagai template tambahan karena kode detail terpisah belum dikirim.
- Java Servlet untuk routing setiap menu.
- Model/repository/service dasar.
- pom.xml: Java 17, Jakarta Servlet 6, Apache Jena 5.6.0.
- web.xml dan index.jsp.

CARA MEMBUKA
1. Ekstrak ZIP.
2. NetBeans > File > Open Project > pilih folder FloraSense_NetBeans.
3. Pastikan JDK 17 dan Apache Tomcat 10.1 tersedia.
4. Tunggu Maven mengunduh dependency.
5. Run project. URL awal diarahkan ke /home.

CATATAN PENTING
1. Tampilan JSP berasal dari HTML asli yang kamu kirim. CSS/JS asli tiap halaman dipertahankan di dalam file JSP agar desain tidak berubah karena ekstraksi.
2. File OWL belum tersedia di lampiran saat paket ini dibuat. Letakkan file asli di:
   src/main/resources/ontology/tanaman_hias.owl
3. Repository saat ini memakai dua data contoh untuk menguji routing. Ini BELUM membaca OWL.
4. Apache Jena sudah ditambahkan sebagai dependency, tetapi pembacaan OWL, namespace, dan query SPARQL belum diaktifkan. Harus disesuaikan dengan file OWL aslimu.
5. Beberapa tombol/fitur di kode HTML sumber memang masih berupa demo atau hanya interaksi frontend. Backend harus disambungkan satu per satu.
6. Jika HTML sumber memuat tautan gambar eksternal, pastikan gambar tersebut tetap dapat diakses. Folder assets/images/plants disediakan untuk gambar lokal.
7. Jangan deploy ke Tomcat 9 karena project menggunakan jakarta.servlet (Tomcat 10.1).

ROUTE
/home       Beranda
/plants     Eksplorasi
/plant?id=  Detail tanaman
/care       Panduan perawatan
/diagnosis  Diagnosis
/search?q=  Hasil pencarian
/about      Tentang Kami

STRUKTUR
src/main/java/com/florasense/{config,controller,model,repository,service}
src/main/resources/ontology
src/main/webapp/WEB-INF/views
src/main/webapp/assets
