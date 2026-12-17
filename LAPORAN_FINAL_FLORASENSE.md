# LAPORAN FINAL AUDIT, PERBAIKAN, DAN PENYELESAIAN WEBSITE FLORASENSE

**Nama Proyek:** FloraSense — Sistem Eksplorasi, Pencarian Semantik, Panduan Perawatan, dan Diagnosis Tanaman Hias Berbasis Semantic Web  
**Lokasi Proyek:** `C:\SEMESTER 5\WEB SEMATIK\FloraSense_NetBeans\FloraSense_NetBeans`  
**Stack Teknologi:** Java 17, Apache Maven, JSP + JSTL 3.0, Jakarta Servlet 6.0, Apache Tomcat 10.1, Apache Jena 5.6.0, OWL/RDF (`Knowledge_Tanaman_Hias_Diperluas.owl`), SPARQL, HTML5, CSS3 (Tailwind CSS), JavaScript.

---

## 1. Struktur Project

```text
FloraSense_NetBeans/
├── pom.xml                                        # Konfigurasi Maven Web Application (WAR, Java 17, Jena 5.6.0)
├── LAPORAN_FINAL_FLORASENSE.md                    # Dokumentasi final audit, perbaikan, dan pengujian
├── src/
│   ├── main/
│   │   ├── java/com/florasense/
│   │   │   ├── config/
│   │   │   │   ├── OntologyConfig.java            # Konstanta path & namespace IRI ontologi OWL
│   │   │   │   ├── OntologyLoader.java            # Thread-safe loader & statistik ontologi Apache Jena
│   │   │   │   └── WebConfig.java                 # Konfigurasi aplikasi web
│   │   │   ├── controller/
│   │   │   │   ├── HomeServlet.java               # Endpoint /home (statistik ontologi, tanaman unggulan, kueri)
│   │   │   │   ├── PlantServlet.java              # Endpoint /plants (katalog 63 tanaman & filter multi-atribut)
│   │   │   │   ├── PlantDetailServlet.java        # Endpoint /plant & /plant-detail (profil lengkap & tanaman terkait)
│   │   │   │   ├── SearchServlet.java             # Endpoint /search (pencarian semantik multi-kondisi)
│   │   │   │   ├── CareServlet.java               # Endpoint /care (panduan perawatan dari ontologi & checklist)
│   │   │   │   ├── DiagnosisServlet.java          # Endpoint /diagnosis (diagnosis hama & penyakit berbasis ontologi)
│   │   │   │   └── AboutServlet.java              # Endpoint /about (dokumentasi RDF/OWL/SPARQL & metrik langsung)
│   │   │   ├── model/
│   │   │   │   ├── Plant.java                     # Model lengkap individual tanaman + relasi ontologi
│   │   │   │   ├── CareGuide.java                 # Model parameter perawatan (air, cahaya, suhu, kelembapan, media, pupuk, budidaya)
│   │   │   │   ├── Pest.java                      # Model individual :Hama (spesies, bagian diserang, gejala, pengendalian, keparahan)
│   │   │   │   ├── Disease.java                   # Model individual :Penyakit (patogen, bagian terinfeksi, gejala, penanganan, keparahan)
│   │   │   │   └── DiagnosisResult.java           # Model hasil pencocokan gejala diagnosis terhadap ontologi
│   │   │   ├── repository/
│   │   │   │   ├── PlantRepository.java           # Query SPARQL 63 tanaman, pemetaan gambar, filter, & semantic search
│   │   │   │   ├── CareRepository.java            # Query SPARQL parameter perawatan tanaman dari ontologi
│   │   │   │   ├── DiseaseRepository.java         # Query SPARQL seluruh individual :Hama dan :Penyakit
│   │   │   │   └── DiagnosisRepository.java       # Mesin pencocokan gejala fisik & kondisi lingkungan terhadap ontologi
│   │   │   └── service/
│   │   │       ├── PlantService.java              # Layanan bisnis katalog & detail tanaman
│   │   │       ├── SearchService.java             # Layanan bisnis pencarian semantik & contoh kueri uji
│   │   │       ├── CareService.java               # Layanan bisnis panduan perawatan tanaman
│   │   │       └── DiagnosisService.java          # Layanan bisnis diagnosis hama & penyakit
│   │   ├── resources/ontology/
│   │   │   └── Knowledge_Tanaman_Hias_Diperluas.owl # Basis pengetahuan utama RDF/OWL (63 tanaman + relasi)
│   │   └── webapp/
│   │       ├── index.jsp                          # Redirect otomatis ke /home
│   │       ├── WEB-INF/
│   │       │   ├── web.xml                        # Konfigurasi deployment Jakarta Servlet 6.0
│   │       │   └── views/
│   │       │       ├── home.jsp                   # Halaman Beranda
│   │       │       ├── explore.jsp                # Halaman Eksplorasi Katalog 63 Tanaman
│   │       │       ├── plant-detail.jsp           # Halaman Detail Tanaman & Tanaman Terkait
│   │       │       ├── search.jsp                 # Halaman Pencarian Semantik
│   │       │       ├── care-view.jsp              # Halaman Panduan Perawatan & Checklist Interaktif
│   │       │       ├── diagnosis-view.jsp         # Halaman Diagnosis Hama & Penyakit
│   │       │       └── about-view.jsp             # Halaman Tentang & Penjelasan Arsitektur Semantic Web
│   │       ├── assets/
│   │       │   ├── css/ (`style.css`, `interactions.css`)
│   │       │   ├── js/ (`main.js`, `explore.js`, `care.js`, `diagnosis.js`, `interactions.js`)
│   │       │   └── images/katalog/                # Struktur folder katalog gambar per kategori tanaman
│   │       └── images/                            # Penyimpanan 63 file foto asli JPEG per kategori tanaman
│   └── test/java/com/florasense/
│       └── FloraSenseOntologyTest.java            # Pengujian otomatis ontologi, 63 gambar, SPARQL, search, care, & diagnosis
```

---

## 2. Daftar Temuan Audit Awal

Sebelum perbaikan dilakukan, ditemukan masalah-masalah kritis berikut pada source code awal:

1. **Ketidaksesuaian Namespace & Kelas Ontologi pada Backend:**
   - `OntologyConfig.java` menggunakan namespace dummy `http://www.florasense.com/ontology#`, sedangkan file `Knowledge_Tanaman_Hias_Diperluas.owl` menggunakan `http://www.semanticweb.org/asus/ontologies/2026/8/untitled-ontology-13#`.
   - `PlantRepository.java` melakukan query terhadap kelas `:TanamanHias`, padahal kelas induk di dalam OWL adalah `:JenisTanamanHias`.
   - Properti anotasi `prefLabel` dan `altLabel` di dalam OWL didefinisikan pada namespace ontologi sendiri (`:prefLabel`, `:altLabel`), bukan namespace SKOS standar, sehingga seluruh sinonim gagal terbaca pada kode lama.
2. **Ketidaksesuaian Individual Tanaman di Ontologi vs Target 63 Individual:**
   - Di file OWL awal, terdapat duplikasi individual `GerberaStandard` dan `GerberaStandar` (tanpa `rdf:type`), sedangkan kelas `:HybridPerpetual` belum memiliki `owl:NamedIndividual` tersendiri (datanya tercampur pada `:BourbonRose`).
   - Individual `:AlpiniaZerumbet` memiliki dua tag `<Dekripsi>` di mana tag kedua (`"Hias Daun & Bunga"`) seharusnya merupakan `<KategoriHias>`.
3. **Gambar Tanaman Tidak Muncul & 3 Gambar Tidak Akurat:**
   - Tidak ada properti gambar di dalam OWL maupun pemetaan gambar di `PlantRepository.java`, sehingga `plant.getImage()` selalu bernilai string kosong (`""`) dan seluruh kartu katalog menampilkan ikon placeholder.
   - Pada `search.jsp`, atribut `src` gambar menggunakan prefix yang salah.
   - Pada `home.jsp`, gambar menggunakan URL eksternal Google User Content dan link kartu mengarah ke `/plant-detail?id=Monstera_Deliciosa` yang menghasilkan **HTTP 404** (karena servlet hanya dipetakan ke `/plant` dan tanaman *Monstera* tidak ada di ontologi).
   - Dari inspeksi visual terhadap 63 file gambar di `src/main/webapp/images/`:
     - `Alpinia/AlpiniaAnderae.jpg` menampilkan foto bunga merah *Alpinia purpurata*, bukan daun belang *Alpinia sanderae*.
     - `Anggrek/AnggrekDendrobium.jpg` menampilkan sketsa gambar tangan abad ke-19, bukan foto bunga asli.
     - `Anggrek/AnggrekBulan.jpg` dan `Anggrek/AnggrekPhalaenopsis.jpg` tertukar antara *Phalaenopsis amabilis* putih murni (Anggrek Bulan) dan *Phalaenopsis* hibrida bercorak ungu.
4. **Repository & Service Hanya Berupa Stub Kosong:**
   - `CareRepository.java`, `CareService.java`, `DiseaseRepository.java`, `DiagnosisRepository.java`, `DiagnosisService.java`, dan `SearchService.java` hanya berisi kerangka kelas kosong tanpa implementasi.
5. **Halaman Frontend (`care.jsp`, `diagnosis.jsp`, `about.jsp`) Hanya Tampilan Statis & Klaim Palsu:**
   - `care.jsp` menampilkan tanaman statis yang tidak ada di ontologi (*Monstera Deliciosa*, *Sirih Gading*, *Echeveria*) dan tombol pemilih tanaman hanya memunculkan toast tanpa mengubah data perawatan.
   - `diagnosis.jsp` menampilkan tanaman statis (*Philodendron Pink Princess*, *Sansevieria*, *Calathea*), mengklaim menggunakan **"Presisi Klinis AI"**, dan tombol unggah foto hanya memunculkan `alert()` palsu.
   - `about.jsp` hanya berisi teks pemasaran umum tanpa penjelasan Semantic Web, RDF, OWL, SPARQL, Class, Individual, Data Property, maupun Object Property, serta memiliki link `href="#"` dan `https://wa.me/` kosong.
   - File `care.jsp`, `diagnosis.jsp`, dan `about.jsp` mengalami kerusakan encoding karakter (`0xFFFD` / ``) dan tidak memiliki deklarasi `<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>`.
   - `interactions.js` mencoba menyuntikkan galeri gambar dengan nama file yang tidak ada (`ayu-pujiastuty-agrihorti.jpg`, dll.) sehingga memicu broken image.

---

## 3. Daftar Fitur yang Diperbaiki & Ditambahkan

1. **Perbaikan Ontologi (`Knowledge_Tanaman_Hias_Diperluas.owl`):**
   - Memisahkan individual `:BourbonRose` (*Rosa × borboniana* / Mawar Bourbon) dan menambahkan individual `:HybridPerpetual` (*Rosa Hybrid Perpetual* / Mawar Abadi) lengkap dengan tipe kelas `:HybridPerpetual`, data properties, object properties, dan sinonim (`:altLabel`, `:prefLabel`).
   - Memperbaiki tag `<KategoriHias>Hias Daun &amp; Bunga</KategoriHias>` pada `:AlpiniaZerumbet`.
   - Hasil query SPARQL untuk individual tanaman utama (`?cls rdfs:subClassOf* :JenisTanamanHias` dengan `:NamaLokal` dan bukan sub-varian `:varianDari`) kini menghasilkan **tepat 63 individual tanaman utama**.
2. **Pemuatan Ontologi & Statistik Langsung (`OntologyLoader.java` & `OntologyConfig.java`):**
   - Memperbaiki `ONTOLOGY_NAMESPACE` ke `http://www.semanticweb.org/asus/ontologies/2026/8/untitled-ontology-13#`.
   - Mengimplementasikan caching `Model` thread-safe di `OntologyLoader` serta metode `getOntologyStatistics()` yang menghitung jumlah triple RDF, kelas OWL, NamedIndividual, Object Property, dan Datatype Property secara langsung via SPARQL.
3. **Pencarian Semantik Multi-Kondisi (`PlantRepository.java` & `SearchService.java`):**
   - Mendukung pencarian berdasarkan nama lokal (`:NamaLokal`), nama ilmiah (`:NamaIlmiah`), sinonim (`:prefLabel` & `:altLabel` pada namespace ontologi), warna bunga (`:memilikiWarna` & `:Warna`), kebutuhan cahaya (`:memerlukanPencahayaan`), kebutuhan penyiraman (`:memerlukanPenyiraman`), karakteristik & aroma (`:Aroma`, `:BentukDaun`, `:Dekripsi`), kelas/kategori tanaman (`rdfs:subClassOf*`), serta kerentanan hama (`:terserangHama`) dan penyakit (`:terkenaPenyakit`).
   - Mendukung kueri gabungan (Logical AND antar-faset semantik), seperti *"Anggrek yang memiliki warna ungu"*, *"Bunga berwarna putih"*, *"Tanaman yang membutuhkan sedikit air"*, *"Bunga yang cocok di tempat teduh"*, *"Bunga yang memiliki aroma harum"*, *"Jenis bunga mawar"*, *"Bunga yang rentan terhadap kutu daun"*, dan *"Tanaman yang membutuhkan banyak cahaya"*.
4. **Katalog Eksplorasi Multi-Filter (`PlantServlet.java`, `explore.jsp`, `explore.js`):**
   - Menampilkan seluruh 63 individual tanaman dengan foto asli dan fallback `onerror`.
   - Filter kategori menggunakan 11 kelompok tanaman asli dari ontologi (`Alpinia`, `Anggrek`, `Anthurium`, `Anyelir`, `Gerbera`, `Gladiol`, `Krisan`, `Lili`, `Mawar Modern`, `Mawar Kuno`, `Sedap Malam`).
   - Menyediakan filter kombinasi: Kata Kunci, Kelompok Kelas, Warna Bunga, Kebutuhan Cahaya, Kebutuhan Air, Tingkat Kesulitan, Pengurutan (Sorting A-Z, Z-A, Nama Ilmiah, Kelompok), tombol Reset Filter, serta pengubah tampilan Grid / List View.
5. **Halaman Detail Tanaman & Tanaman Terkait (`PlantDetailServlet.java` & `plant-detail.jsp`):**
   - Mendukung URL `/plant?id=...` maupun `/plant-detail?id=...` serta mendukung resolusi alias ID (misal `AlpiniaAnderae` ↔ `AlpiniaSanderae`, `Anthurium_jenmanii` ↔ `AnthuriumJenmanii`, `MawarDamask` ↔ `DamaskRose`, dll.).
   - Menampilkan foto tanaman, URI & hierarki kelas OWL, sinonim (`:altLabel`), nama lokal, nama ilmiah, famili (`:KeluargaTanaman`), kategori hias, tingkat kesulitan, deskripsi, warna, tinggi, aroma, bentuk daun, umur berbunga, 8 parameter lingkungan & perawatan (pencahayaan, penyiraman, suhu, kelembapan, media tanam, pemupukan, budidaya, dataran), daftar lengkap Hama Terkait (spesies, gejala, pengendalian), daftar lengkap Penyakit Terkait (patogen, gejala, penanganan), serta kartu **Tanaman Terkait** yang dapat diklik.
6. **Panduan Perawatan Berbasis Ontologi (`CareRepository.java`, `CareService.java`, `CareServlet.java`, `care-view.jsp`, `care.js`):**
   - Pengguna dapat memilih salah satu dari 63 tanaman ontologi melalui dropdown maupun pill populer.
   - Seluruh parameter perawatan (frekuensi & volume air, waktu ideal penyiraman, tipe & durasi cahaya, intensitas Lux, rentang suhu °C, kelembapan %, media tanam, drainase, pH, daya tahan media, komposisi/dosis/interval pupuk, musim tanam, dan durasi budidaya) diambil dari graf ontologi via SPARQL.
   - Dilengkapi checklist rutinitas perawatan interaktif yang menyimpan progres secara konsisten per ID tanaman di `localStorage` peramban, disertai penjelasan transparan bahwa penyimpanan menggunakan `localStorage` browser (bukan database server permanen).
7. **Diagnosis Hama & Penyakit Berbasis Ontologi (`DiseaseRepository.java`, `DiagnosisRepository.java`, `DiagnosisService.java`, `DiagnosisServlet.java`, `diagnosis-view.jsp`, `diagnosis.js`):**
   - Menghapus klaim AI palsu dan menghapus zona upload foto dekoratif yang hanya menampilkan `alert()`.
   - Pengguna dapat memilih salah satu dari 63 tanaman ontologi, mencentang gejala fisik yang berasal dari properti `:GejalaHama` dan `:GejalaPenyakit` di ontologi, memilih kondisi lingkungan, dan memasukkan catatan gejala.
   - Sistem mencocokkan gejala terhadap individual `:Hama` dan `:Penyakit` di ontologi, memprioritaskan ancaman yang terhubung langsung melalui relasi `:terserangHama` dan `:terkenaPenyakit` pada tanaman terpilih, serta menampilkan skor kecocokan, tingkat keparahan, penjelasan relasi ontologi, spesies/patogen, dan langkah pengendaliannya.
8. **Halaman Tentang & Dokumentasi Semantic Web (`AboutServlet.java` & `about-view.jsp`):**
   - Menampilkan statistik langsung dari ontologi yang dimuat oleh Apache Jena.
   - Menjelaskan konsep Semantic Web, Ontology, RDF, OWL, SPARQL, Class (`owl:Class`), Individual (`owl:NamedIndividual`), Object Property (`owl:ObjectProperty`), dan Data Property (`owl:DatatypeProperty`) secara jelas dan akurat sesuai implementasi aktual proyek.

---

## 4. Laporan Pemasangan & Verifikasi 63 Gambar Individual Tanaman

- **Jumlah Target Individual:** 63 individual
- **Jumlah Gambar Terpasang & Terverifikasi:** **63 / 63 (100% Terpasang)**
- **Jumlah Gambar Belum Tersedia:** **0**
- **Perbaikan Kualitas Gambar:**
  1. `AlpiniaSanderae` (`AlpiniaAnderae.jpg`): Diganti dengan foto asli daun belang variegata *Alpinia sanderae* dari Wikimedia Commons (`File:Alpinia_sanderae_1zz.jpg`, fotografer: David J. Stang, lisensi CC BY-SA 4.0).
  2. `AnggrekDendrobium` (`AnggrekDendrobium.jpg`): Diganti dengan foto asli bunga *Dendrobium bigibbum* (*Dendrobium phalaenopsis*) dari Wikimedia Commons (`File:Dendrobium_bigibbum_2zz.jpg`, fotografer: David J. Stang, lisensi CC BY-SA 4.0).
  3. `AnggrekBulan` & `AnggrekPhalaenopsis`: Disesuaikan pemetaannya sehingga `AnggrekBulan` (*Phalaenopsis amabilis* — Puspa Pesona berwarna putih) menampilkan foto *Phalaenopsis amabilis* putih asli, dan `AnggrekPhalaenopsis` (*Phalaenopsis spp.* hibrida) menampilkan foto *Phalaenopsis* hibrida bercorak ungu.

### Tabel Pemetaan 63 Individual Tanaman & File Gambar

| No | Kelompok | ID Prompt / Alias | ID Individual OWL | Nama Lokal | Nama Ilmiah | Path Gambar Aktif | Sumber & Lisensi |
|---:|---|---|---|---|---|---|---|
| 1 | Alpinia | `AlpiniaGalanga` | `AlpiniaGalanga` | Lengkuas Besar | *AlpiniaGalanga* | `images/Alpinia/AlpiniaGalanga.jpg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 2 | Alpinia | `AlpiniaAnderae` | `AlpiniaSanderae` | Alpinia Sander | *Alpinia sanderae* | `images/Alpinia/AlpiniaAnderae.jpg` | Wikimedia Commons — David J. Stang (CC BY-SA 4.0) |
| 3 | Alpinia | `AlpiniaZerumbet` | `AlpiniaZerumbet` | Jahe Cangkang | *Alpinia zerumbet* | `images/Alpinia/AlpiniaZerumbet.jpg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 4 | Alpinia | `AlpiniaPurpurata` | `AlpiniaPurpurata` | Bunga Honje | *Alpinia purpurata* | `images/Alpinia/AlpiniaPurpurata.jpg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 5 | Anggrek | `AnggrekVanda` | `AnggrekVanda` | Vanda | *Vanda spp.* | `images/Anggrek/AnggrekVanda.jpg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 6 | Anggrek | `AnggrekTebu` | `AnggrekTebu` | Anggrek Macan | *Grammatophyllum speciosum* | `images/Anggrek/AnggrekTebu.jpg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 7 | Anggrek | `AnggrekSpathoglottis` | `AnggrekSpathoglottis` | Anggrek Tanah | *Spathoglottis plicata* | `images/Anggrek/AnggrekSpathoglottis.jpg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 8 | Anggrek | `AnggrekPhalaenopsis` | `AnggrekPhalaenopsis` | Phalaenopsis Hibrida | *Phalaenopsis spp.* | `images/Anggrek/AnggrekBulan.jpg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 9 | Anggrek | `AnggrekDendrobium` | `AnggrekDendrobium` | Dendrobium | *Dendrobium spp.* | `images/Anggrek/AnggrekDendrobium.jpg` | Wikimedia Commons — David J. Stang (CC BY-SA 4.0) |
| 10 | Anggrek | `AnggrekBulan` | `AnggrekBulan` | Anggrek Bulan | *Phalaenopsis amabilis* | `images/Anggrek/AnggrekPhalaenopsis.jpg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 11 | Anthurium | `Anthurium_jenmanii` | `AnthuriumJenmanii` | Anthurium Jenmanii | *Anthurium jenmanii* | `images/Anthurium/Anthurium_jenmanii.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 12 | Anthurium | `AnthuriumRegale` | `AnthuriumRegale` | Anthurium Regale | *Anthurium regale* | `images/Anthurium/AnthuriumRegale.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 13 | Anthurium | `AnthuriumClarinervium` | `AnthuriumClarinervium` | Kuping Gajah | *Anthurium clarinervium* | `images/Anthurium/AnthuriumClarinervium.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 14 | Anthurium | `AnthuriumWarocqueanum` | `AnthuriumWarocqueanum` | Ratu Anthurium | *Anthurium warocqueanum* | `images/Anthurium/AnthuriumWarocqueanum.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 15 | Anthurium | `AnthuriumHookeri` | `AnthuriumHookeri` | Gelombang Cinta | *Anthurium hookeri* | `images/Anthurium/AnthuriumHookeri.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 16 | Anthurium | `AnthuriumCrystallinum` | `AnthuriumCrystallinum` | Kuping Gajah Kristal | *Anthurium crystallinum* | `images/Anthurium/AnthuriumCrystallinum.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 17 | Anthurium | `AnthuriumScherzerianum` | `AnthuriumScherzerianum` | Anthurium Flamingo | *Anthurium scherzerianum* | `images/Anthurium/AnthuriumScherzerianum.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 18 | Anthurium | `AnthuriumAndraeanum` | `AnthuriumAndraeanum` | Anthurium Bunga | *Anthurium andraeanum* | `images/Anthurium/AnthuriumAndraeanum.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 19 | Anyelir | `AnyelirTaman` | `AnyelirTaman` | Sweet William | *Dianthus barbatus* | `images/Anyelir/AnyelirTaman.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 20 | Anyelir | `AnyelirMini` | `AnyelirMini` | Anyelir Kerdil | *Dianthus chinensis* | `images/Anyelir/AnyelirMini.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 21 | Anyelir | `AnyelirSpray` | `AnyelirSpray` | Anyelir Ranting | *Dianthus caryophyllus* | `images/Anyelir/AnyelirSpray.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 22 | Anyelir | `AnyelirStandar` | `AnyelirStandar` | Anyelir Potong | *Dianthus caryophyllus* | `images/Anyelir/AnyelirStandar.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 23 | Gerbera | `GerberaSpider` | `GerberaSpider` | Gerbera Laba-laba | *Gerbera spider* | `images/Gerbera/GerberaSpider.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 24 | Gerbera | `GerberaMiniature` | `GerberaMiniature` | Gerbera Mini | *Gerbera mini* | `images/Gerbera/GerberaMiniature.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 25 | Gerbera | `GerberaStandard` | `GerberaStandard` | Gerbera Besar | *Gerbera jamesonii* | `images/Gerbera/GerberaStandard.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 26 | Gladiol | `GladiolusNanus` | `GladiolusNanus` | Gladiol Mini | *Gladiolus nanus* | `images/Gladiol/GladiolusNanus.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 27 | Gladiol | `GladiolusPrimulinus` | `GladiolusPrimulinus` | Gladiol Tudung | *Gladiolus primulinus* | `images/Gladiol/GladiolusPrimulinus.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 28 | Gladiol | `GladiolusGrandiflorus` | `GladiolusGrandiflorus` | Gladiol Besar | *Gladiolus hybridus* | `images/Gladiol/GladiolusGrandiflorus.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 29 | Krisan | `KrisanSingle` | `KrisanSingle` | Krisan Tunggal | *Chrysanthemum single* | `images/Krisan/KrisanSingle.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 30 | Krisan | `KrisanSpoon` | `KrisanSpoon` | Krisan Sendok | *Chrysanthemum spoon* | `images/Krisan/KrisanSpoon.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 31 | Krisan | `KrisanReflex` | `KrisanReflex` | Krisan Melengkung Luar | *Chrysanthemum reflex* | `images/Krisan/KrisanReflex.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 32 | Krisan | `KrisanIncurve` | `KrisanIncurve` | Krisan Bola | *Chrysanthemum incurve* | `images/Krisan/KrisanIncurve.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 33 | Krisan | `KrisanDekoratif` | `KrisanDekoratif` | Krisan Hias | *Chrysanthemum morifolium* | `images/Krisan/KrisanDekoratif.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 34 | Krisan | `KrisanSpider` | `KrisanSpider` | Krisan Laba-laba | *Chrysanthemum spider* | `images/Krisan/KrisanSpider.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 35 | Krisan | `KrisanAnemon` | `KrisanAnemon` | Krisan Bantalan | *Chrysanthemum anemone* | `images/Krisan/KrisanAnemon.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 36 | Krisan | `KrisanPompon` | `KrisanPompon` | Krisan Kancing | *Chrysanthemum pompon* | `images/Krisan/KrisanPompon.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 37 | Krisan | `KrisanSpray` | `KrisanSpray` | Krisan Ranting | *Chrysanthemum morifolium* | `images/Krisan/KrisanSpray.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 38 | Krisan | `KrisanStandar` | `KrisanStandar` | Krisan Besar | *Chrysanthemum morifolium* | `images/Krisan/KrisanStandar.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 39 | Lili | `CallaLily` | `CallaLily` | Cala Lily | *Zantedeschia aethiopica* | `images/Lili/CallaLily.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 40 | Lili | `TigerLily` | `TigerLily` | Lily Macan | *Lilium lancifolium* | `images/Lili/TigerLily.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 41 | Lili | `EasterLily` | `EasterLily` | Lily Paskah | *Lilium longiflorum* | `images/Lili/EasterLily.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 42 | Lili | `TrumpetLily` | `TrumpetLily` | Lily Terompet | *Lilium longiflorum* | `images/Lili/TrumpetLily.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 43 | Lili | `OrientalLily` | `OrientalLily` | Lily Harum | *Lilium oriental hybrids* | `images/Lili/OrientalLily.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 44 | Lili | `AsiaticLily` | `AsiaticLily` | Lily Asia | *Lilium asiatic hybrids* | `images/Lili/AsiaticLily.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 45 | Mawar Modern | `ShrubRose` | `ShrubRose` | Mawar Semak | *Rosa shrub* | `images/Mawar_Modern/ShrubRose.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 46 | Mawar Modern | `ClimbingRose` | `ClimbingRose` | Mawar Rambat | *Rosa climbing* | `images/Mawar_Modern/ClimbingRose.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 47 | Mawar Modern | `MiniatureRose` | `MiniatureRose` | Mawar Mini | *Rosa chinensis minima* | `images/Mawar_Modern/MiniatureRose.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 48 | Mawar Modern | `PolyanthaRose` | `PolyanthaRose` | Mawar Polyantha | *Rosa polyantha* | `images/Mawar_Modern/PolyanthaRose.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 49 | Mawar Modern | `GrandifloraRose` | `GrandifloraRose` | Mawar Grandiflora | *Rosa grandiflora* | `images/Mawar_Modern/GrandifloraRose.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 50 | Mawar Modern | `FloribundaRose` | `FloribundaRose` | Mawar Floribunda | *Rosa floribunda* | `images/Mawar_Modern/FloribundaRose.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 51 | Mawar Modern | `HybridTeaRose` | `HybridTeaRose` | Mawar Potong | *Rosa hybrid tea* | `images/Mawar_Modern/HybridTeaRose.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 52 | Mawar Kuno | `HybridPerpetual` | `HybridPerpetual` | Mawar Abadi (Hybrid Perpetual) | *Rosa Hybrid Perpetual* | `images/Mawar_Kuno/HybridPerpetual.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 53 | Mawar Kuno | `BourbonRoses` | `BourbonRose` | Mawar Bourbon | *Rosa × borboniana* | `images/Mawar_Kuno/BourbonRoses.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 54 | Mawar Kuno | `ChinaRoses` | `ChinaRose` | Mawar Cina | *Rosa chinensis* | `images/Mawar_Kuno/ChinaRoses.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 55 | Mawar Kuno | `MawarLumut` | `MossRose` | Mawar Lumut | *Rosa centifolia muscosa* | `images/Mawar_Kuno/MawarLumut.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 56 | Mawar Kuno | `Centifolia` | `CentifoliaRose` | Mawar Kubis | *Rosa centifolia* | `images/Mawar_Kuno/Centifolia.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 57 | Mawar Kuno | `MawarGallica` | `GallicaRose` | Mawar Gallica | *Rosa gallica* | `images/Mawar_Kuno/MawarGallica.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 58 | Mawar Kuno | `MawarDamask` | `DamaskRose` | Mawar Damask | *Rosa damascena* | `images/Mawar_Kuno/MawarDamask.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 59 | Mawar Kuno | `Alba` | `AlbaRose` | Mawar Putih Kuno | *Rosa alba* | `images/Mawar_Kuno/Alba.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 60 | Sedap Malam | `SedapMalamMini` | `SedapMalamMini` | Sedap Malam Kerdil | *Polianthes tuberosa dwarf* | `images/Sedap_Malam/SedapMalamMini.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 61 | Sedap Malam | `SedapMalamVariegata` | `SedapMalamVariegata` | Sedap Malam Variegata | *Polianthes tuberosa var.* | `images/Sedap_Malam/SedapMalamVariegata.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 62 | Sedap Malam | `SedapMalamGanda` | `SedapMalamGanda` | Sedap Malam Kelopak Ganda | *Polianthes tuberosa 'The Pearl'* | `images/Sedap_Malam/SedapMalamGanda.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |
| 63 | Sedap Malam | `SedapMalamTunggal` | `SedapMalamTunggal` | Sedap Malam Biasa | *Polianthes tuberosa* | `images/Sedap_Malam/SedapMalamTunggal.jpeg` | Dokumentasi Botani / Wikimedia Commons (CC BY-SA) |

---

## 5. Daftar File yang Diubah & Ditambahkan

### File yang Diubah:
1. `src/main/resources/ontology/Knowledge_Tanaman_Hias_Diperluas.owl`
2. `src/main/java/com/florasense/config/OntologyConfig.java`
3. `src/main/java/com/florasense/config/OntologyLoader.java`
4. `src/main/java/com/florasense/model/Plant.java`
5. `src/main/java/com/florasense/model/CareGuide.java`
6. `src/main/java/com/florasense/model/Pest.java`
7. `src/main/java/com/florasense/model/Disease.java`
8. `src/main/java/com/florasense/model/DiagnosisResult.java`
9. `src/main/java/com/florasense/repository/PlantRepository.java`
10. `src/main/java/com/florasense/repository/CareRepository.java`
11. `src/main/java/com/florasense/repository/DiseaseRepository.java`
12. `src/main/java/com/florasense/repository/DiagnosisRepository.java`
13. `src/main/java/com/florasense/service/PlantService.java`
14. `src/main/java/com/florasense/service/SearchService.java`
15. `src/main/java/com/florasense/service/CareService.java`
16. `src/main/java/com/florasense/service/DiagnosisService.java`
17. `src/main/java/com/florasense/controller/HomeServlet.java`
18. `src/main/java/com/florasense/controller/PlantServlet.java`
19. `src/main/java/com/florasense/controller/PlantDetailServlet.java`
20. `src/main/java/com/florasense/controller/SearchServlet.java`
21. `src/main/java/com/florasense/controller/CareServlet.java`
22. `src/main/java/com/florasense/controller/DiagnosisServlet.java`
23. `src/main/java/com/florasense/controller/AboutServlet.java`
24. `src/main/webapp/WEB-INF/views/home.jsp`
25. `src/main/webapp/WEB-INF/views/explore.jsp`
26. `src/main/webapp/WEB-INF/views/plant-detail.jsp`
27. `src/main/webapp/WEB-INF/views/search.jsp`
28. `src/main/webapp/assets/js/main.js`
29. `src/main/webapp/assets/js/explore.js`
30. `src/main/webapp/assets/js/care.js`
31. `src/main/webapp/assets/js/diagnosis.js`
32. `src/main/webapp/assets/js/interactions.js`
33. `src/main/webapp/images/Alpinia/AlpiniaAnderae.jpg`
34. `src/main/webapp/images/Anggrek/AnggrekDendrobium.jpg`

### File yang Ditambahkan:
1. `src/main/webapp/WEB-INF/views/care-view.jsp` (View UTF-8 bersih untuk `/care`)
2. `src/main/webapp/WEB-INF/views/diagnosis-view.jsp` (View UTF-8 bersih untuk `/diagnosis`)
3. `src/main/webapp/WEB-INF/views/about-view.jsp` (View UTF-8 bersih untuk `/about`)
4. `src/test/java/com/florasense/FloraSenseOntologyTest.java` (Suite pengujian otomatis backend, SPARQL, 63 gambar, & semantic search)
5. `LAPORAN_FINAL_FLORASENSE.md` (Dokumen laporan akhir proyek)

---

## 6. Hasil Pengujian

1. **Kompilasi Java (`javac --release 17`):**
   - Seluruh 22 kelas utama Java di `src/main/java` dan kelas pengujian di `src/test/java` berhasil dikompilasi tanpa error maupun warning.
2. **Pengujian Suite Verifikasi Ontologi & Semantic Web (`FloraSenseOntologyTest`):**
   - `[PASS] 1. testOntologyLoadsAndHasTriples`: Ontologi berhasil dimuat oleh Apache Jena (>1.500 triple RDF, >=50 kelas OWL, >=140 NamedIndividual).
   - `[PASS] 2. testAll63PrimaryPlantsLoadedAndHaveValidImages`: Tepat **63 individual tanaman utama** terbaca dari ontologi dan masing-masing memiliki file foto JPEG valid (>5 KB) di disk.
   - `[PASS] 3. testAll63TargetPromptAliasesResolve`: Seluruh 63 ID tanaman pada spesifikasi prompt dapat di-resolve oleh `PlantService.getPlantById(id)`.
   - `[PASS] 4. testSemanticSearchRequiredQueries`: Seluruh 8 skenario pencarian semantik wajib berhasil mengembalikan tanaman yang akurat sesuai data ontologi:
     - *"Bunga berwarna putih"* → Mengembalikan hanya tanaman yang memiliki warna Putih.
     - *"Tanaman yang membutuhkan sedikit air"* → Mengembalikan tanaman dengan rezim penyiraman hemat air (`150 ml` – `300 ml`).
     - *"Bunga yang cocok di tempat teduh"* → Mengembalikan tanaman dengan kebutuhan cahaya `Cahaya_Teduh_Parsial` atau `Cahaya_Terang_Tanpa_Sinar`.
     - *"Bunga yang memiliki aroma harum"* → Mengembalikan hanya tanaman dengan properti `:Aroma = true`.
     - *"Jenis bunga mawar"* → Mengembalikan tepat 15 varietas Mawar (7 Mawar Modern + 8 Mawar Kuno).
     - *"Bunga yang rentan terhadap kutu daun"* → Mengembalikan hanya tanaman yang memiliki relasi `:terserangHama :HamaKutuDaun`.
     - *"Anggrek yang memiliki warna ungu"* → Mengembalikan hanya tanaman dari kelompok `Anggrek` yang memiliki warna `Ungu` (Logical AND).
     - *"Tanaman yang membutuhkan banyak cahaya"* → Mengembalikan hanya tanaman dengan kebutuhan cahaya `Cahaya_Matahari_Penuh` / `CahayaMatahariFull`.
   - `[PASS] 5. testCareGuideAndDiagnosisServices`: `CareService` mengambil parameter perawatan aktual dari ontologi dan `DiagnosisService` mencocokkan gejala fisik terhadap `:HamaKutuDaun` dan `:PenyakitBusukAkar` secara akurat.
3. **Verifikasi Kompilasi Seluruh Halaman JSP dengan Apache Tomcat 10.1.61 Jasper (`org.apache.jasper.JspC`):**
   - Seluruh file JSP (`index.jsp`, `home.jsp`, `explore.jsp`, `plant-detail.jsp`, `search.jsp`, `care-view.jsp`, `diagnosis-view.jsp`, `about-view.jsp`) berhasil dikompilasi menjadi bytecode Servlet oleh Jasper Tomcat 10.1 dengan **0 error**.

---

## 7. Cara Menjalankan Project di NetBeans & Apache Tomcat 10.1

1. **Buka Project di Apache NetBeans (NetBeans 17+ / NetBeans 24):**
   - Pilih menu **File → Open Project...**
   - Arahkan ke folder `C:\SEMESTER 5\WEB SEMATIK\FloraSense_NetBeans\FloraSense_NetBeans` lalu klik **Open Project**.
2. **Pastikan Server Apache Tomcat 10.1 Terkonfigurasi:**
   - Klik kanan pada project **FloraSense** → **Properties → Run**.
   - Pastikan **Server** disetel ke **Apache Tomcat 10.1.x** dan **Java Platform** disetel ke **JDK 17** (atau lebih baru dengan `--release 17`).
3. **Build & Jalankan:**
   - Klik kanan pada project **FloraSense** → **Clean and Build** (atau jalankan `mvn clean package` melalui terminal pengguna).
   - Klik **Run** (tombol Play hijau) untuk men-deploy `target/FloraSense.war` ke Apache Tomcat 10.1.
   - Buka browser di `http://localhost:8080/FloraSense/` (otomatis mengarah ke `/home`).
