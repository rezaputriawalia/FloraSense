<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="id">
<head>
    <meta charset="utf-8"/>
    <meta content="width=device-width, initial-scale=1.0" name="viewport"/>
    <title>Tentang Kami &amp; Arsitektur Semantic Web — FloraSense</title>
    <script src="https://cdn.tailwindcss.com?plugins=forms,container-queries"></script>
    <link href="https://fonts.googleapis.com/css2?family=Plus+Jakarta+Sans:wght@400;500;600;700;800&display=swap" rel="stylesheet"/>
    <link href="https://fonts.googleapis.com/css2?family=Material+Symbols+Outlined:wght,FILL@100..700,0..1&display=swap" rel="stylesheet"/>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css"/>
    <%@ include file="_theme.jspf" %>
    <script>
        tailwind.config = {
            theme: {
                extend: {
                    colors: {
                        "forest": "#0A3323",
                        "forest-deep": "#062116",
                        "moss": "#839958",
                        "midnight": "#105666",
                        "rosy": "#D3968C",
                        "peony": "#E88D9F",
                        "petal": "#F7D6DE",
                        "dew": "#FFF0F4",
                        "beige": "#F7F4D5",
                        "cream": "#FBF9EE"
                    },
                    fontFamily: {
                        "sans": ["Plus Jakarta Sans", "sans-serif"]
                    }
                }
            }
        }
    </script>
    <style>
        .material-symbols-outlined {
            font-variation-settings: 'FILL' 0, 'wght' 500, 'GRAD' 0, 'opsz' 24;
            vertical-align: middle;
        }
    </style>
</head>
<body class="sanctuary-light-bg text-forest antialiased selection:bg-peony selection:text-dew">

    <!-- Frosted Glass Top Navigation Bar -->
    <nav class="sticky top-0 z-50 glass-navbar">
        <div class="max-w-7xl mx-auto px-5 md:px-10 py-3.5 flex items-center justify-between">
            <a href="${pageContext.request.contextPath}/home" class="flex items-center gap-3">
                <div class="w-10 h-10 rounded-full bg-gradient-to-br from-moss to-midnight flex items-center justify-center border border-petal/40 shadow-md">
                    <span class="material-symbols-outlined text-beige text-xl">spa</span>
                </div>
                <div>
                    <span class="text-xl font-extrabold tracking-tight text-beige block leading-none">
                        FloraSense<span class="text-peony">.</span>
                    </span>
                    <span class="text-[10px] font-bold uppercase tracking-[0.18em] text-petal/80 block mt-0.5">
                        Bring Nature Closer
                    </span>
                </div>
            </a>

            <div class="hidden lg:flex items-center glass-nav-capsule space-x-1">
                <a href="${pageContext.request.contextPath}/home"
                   class="px-4 py-2 rounded-full text-xs font-semibold text-beige/80 hover:text-beige hover:bg-white/10 transition-all">
                    Beranda
                </a>
                <a href="${pageContext.request.contextPath}/plants"
                   class="px-4 py-2 rounded-full text-xs font-semibold text-beige/80 hover:text-beige hover:bg-white/10 transition-all">
                    Eksplorasi Tanaman
                </a>
                <a href="${pageContext.request.contextPath}/search"
                   class="px-4 py-2 rounded-full text-xs font-semibold text-beige/80 hover:text-beige hover:bg-white/10 transition-all">
                    Pencarian Semantik
                </a>
                <a href="${pageContext.request.contextPath}/care"
                   class="px-4 py-2 rounded-full text-xs font-semibold text-beige/80 hover:text-beige hover:bg-white/10 transition-all">
                    Panduan Perawatan
                </a>
                <a href="${pageContext.request.contextPath}/diagnosis"
                   class="px-4 py-2 rounded-full text-xs font-semibold text-beige/80 hover:text-beige hover:bg-white/10 transition-all">
                    Diagnosis Tanaman
                </a>
                <a href="${pageContext.request.contextPath}/about"
                   class="px-4 py-2 rounded-full text-xs font-bold bg-moss/30 text-beige border border-moss/50 flex items-center gap-1.5 shadow-sm">
                    <span class="w-1.5 h-1.5 rounded-full bg-peony"></span>
                    Tentang Kami
                </a>
            </div>

            <div class="flex items-center gap-3">
                <a href="${pageContext.request.contextPath}/plants"
                   class="hidden sm:inline-flex items-center gap-1.5 btn-peony px-5 py-2.5 rounded-full text-xs font-bold">
                    <span class="material-symbols-outlined text-sm">local_florist</span>
                    <span>Jelajahi Katalog</span>
                </a>
                <button type="button" id="mobileMenuBtn" class="lg:hidden p-2.5 rounded-full bg-white/10 text-beige border border-petal/30">
                    <span class="material-symbols-outlined">menu</span>
                </button>
            </div>
        </div>

        <div id="mobileMenu" class="hidden lg:hidden px-6 pb-5 pt-2 space-y-2 bg-forest-deep/95 backdrop-blur-xl border-t border-petal/20">
            <a class="block py-2.5 px-4 rounded-full text-beige/80 hover:bg-white/10 text-sm" href="${pageContext.request.contextPath}/home">Beranda</a>
            <a class="block py-2.5 px-4 rounded-full text-beige/80 hover:bg-white/10 text-sm" href="${pageContext.request.contextPath}/plants">Eksplorasi Tanaman</a>
            <a class="block py-2.5 px-4 rounded-full text-beige/80 hover:bg-white/10 text-sm" href="${pageContext.request.contextPath}/search">Pencarian Semantik</a>
            <a class="block py-2.5 px-4 rounded-full text-beige/80 hover:bg-white/10 text-sm" href="${pageContext.request.contextPath}/care">Panduan Perawatan</a>
            <a class="block py-2.5 px-4 rounded-full text-beige/80 hover:bg-white/10 text-sm" href="${pageContext.request.contextPath}/diagnosis">Diagnosis Tanaman</a>
            <a class="block py-2.5 px-4 rounded-full bg-moss/30 text-beige font-bold text-sm" href="${pageContext.request.contextPath}/about">Tentang Kami</a>
        </div>
    </nav>

    <main class="max-w-7xl mx-auto px-5 md:px-10 py-10">
        <!-- Hero Split Layout (Matches Reference Image 2 Left) -->
        <section class="grid grid-cols-1 lg:grid-cols-12 gap-10 items-center mb-16">
            <div class="lg:col-span-7">
                <div class="inline-flex items-center gap-1.5 px-4 py-1.5 rounded-full badge-petal text-[11px] font-bold uppercase tracking-wider mb-4">
                    <span class="material-symbols-outlined text-xs text-peony">hub</span>
                    Filosofi Botani Presisi &amp; Semantic Web
                </div>
                <h1 class="text-3xl sm:text-4xl md:text-5xl font-extrabold text-forest tracking-tight leading-[1.15] mb-4">
                    Mendekatkan Keindahan<br/>
                    Alam ke Dalam <span class="text-rosy">Kehidupan</span><br/>
                    <span class="text-peony">Sehari-hari</span>
                </h1>
                <p class="text-forest/75 text-sm md:text-base leading-relaxed mb-7 max-w-2xl">
                    <strong>FloraSense</strong> lahir dari perpaduan riset hortikultura, arsitektur estetika <em>Botanical Glass Sanctuary</em>, dan teknologi <strong>Semantic Web</strong>. Kami memodelkan pengetahuan tanaman hias secara formal menggunakan standar W3C <strong>RDF</strong>, <strong>OWL</strong> (<code class="text-xs bg-white/80 px-2 py-0.5 rounded-full">${ontologyFile}</code>), dan mesin kueri <strong>SPARQL Apache Jena 5.6.0</strong>.
                </p>

                <!-- 3 Frosted Glass Metrics Card -->
                <div class="glass-vitrine-light rounded-[1.75rem] p-5 grid grid-cols-3 gap-4 max-w-xl mb-7">
                    <div>
                        <p class="text-2xl md:text-3xl font-extrabold text-forest">${totalPrimaryPlants}</p>
                        <p class="text-xs text-forest/65 font-semibold mt-0.5">Spesies Terkurasi</p>
                    </div>
                    <div class="border-l border-rosy/25 pl-4">
                        <p class="text-2xl md:text-3xl font-extrabold text-peony">${totalClasses}</p>
                        <p class="text-xs text-forest/65 font-semibold mt-0.5">Kelas Ontologi OWL</p>
                    </div>
                    <div class="border-l border-rosy/25 pl-4">
                        <p class="text-2xl md:text-3xl font-extrabold text-moss">${totalStatements}</p>
                        <p class="text-xs text-forest/65 font-semibold mt-0.5">Triple RDF Aktif</p>
                    </div>
                </div>

                <div class="flex flex-wrap gap-3">
                    <a href="${pageContext.request.contextPath}/plants"
                       class="btn-peony px-7 py-3.5 rounded-full text-xs font-bold flex items-center gap-2">
                        <span>Jelajahi Katalog Botani</span>
                        <span class="material-symbols-outlined text-sm">arrow_forward</span>
                    </a>
                    <a href="${pageContext.request.contextPath}/search"
                       class="px-7 py-3.5 rounded-full glass-vitrine-light text-forest text-xs font-bold hover:border-peony">
                        Uji Pencarian Semantik
                    </a>
                </div>
            </div>

            <!-- Right 5 Cols: Greenhouse Vitrine Showcase -->
            <div class="lg:col-span-5">
                <div class="glass-vitrine-light rounded-[2.25rem] p-4 relative">
                    <div class="relative rounded-[1.75rem] overflow-hidden aspect-[4/4] bg-forest/10">
                        <img src="${pageContext.request.contextPath}/images/Anthurium/AnthuriumClarinervium.jpeg"
                             alt="FloraSense Signature Botanical Space"
                             onerror="this.onerror=null;this.src='${pageContext.request.contextPath}/images/Anggrek/AnggrekPhalaenopsis.jpg';"
                             class="w-full h-full object-cover"/>
                        <div class="absolute inset-0 bg-gradient-to-t from-forest-deep/80 via-transparent to-transparent"></div>

                        <!-- Top Right Seal Badge -->
                        <div class="absolute top-4 right-4 px-3.5 py-2 rounded-2xl bg-beige/90 backdrop-blur-md text-forest text-[10px] font-extrabold uppercase tracking-wider shadow">
                            <span class="material-symbols-outlined text-moss text-sm block mx-auto mb-0.5">verified</span>
                            100% OWL RDF
                        </div>

                        <!-- Bottom Glass Pill -->
                        <div class="glass-floating-pill absolute bottom-4 left-4 right-4 rounded-2xl p-4 flex items-center gap-3.5">
                            <div class="w-10 h-10 rounded-full bg-petal text-peony flex items-center justify-center shrink-0">
                                <span class="material-symbols-outlined">account_tree</span>
                            </div>
                            <div>
                                <p class="font-bold text-forest text-sm">Standardisasi Herbarium Semantik</p>
                                <p class="text-[11px] text-forest/70">${totalIndividuals} NamedIndividual • ${totalObjectProperties} Object Properties • ${totalDatatypeProperties} Data Properties</p>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </section>

        <!-- Visi & Misi FloraSense (Matches Reference Image 2 Middle Left) -->
        <section class="mb-16">
            <div class="text-center max-w-2xl mx-auto mb-8">
                <span class="text-[11px] font-extrabold uppercase tracking-[0.14em] text-moss">Fondasi Keberlanjutan &amp; Pengetahuan</span>
                <h2 class="text-2xl md:text-3xl font-extrabold text-forest mt-1">Visi &amp; Misi FloraSense</h2>
                <p class="text-xs text-forest/70 mt-1">Pedoman utama kami dalam menyajikan basis pengetahuan tanaman hias berbasis Semantic Web.</p>
            </div>

            <div class="grid grid-cols-1 md:grid-cols-2 gap-7">
                <div class="glass-vitrine-light rounded-[2rem] p-7 relative overflow-hidden">
                    <div class="flex items-center gap-3 mb-4">
                        <div class="w-11 h-11 rounded-2xl bg-petal text-peony flex items-center justify-center">
                            <span class="material-symbols-outlined">visibility</span>
                        </div>
                        <div>
                            <span class="text-[10px] font-extrabold uppercase tracking-widest text-peony block">Arah Masa Depan</span>
                            <h3 class="text-xl font-extrabold text-forest">Visi Kami</h3>
                        </div>
                    </div>
                    <p class="text-xs md:text-sm text-forest/80 leading-relaxed mb-5">
                        Menjadi pusat suaka pengetahuan botani modern berbasis Semantic Web yang menghubungkan taksonomi ilmiah, parameter mikroklimat, dan diagnostik hama/penyakit secara terstruktur dan mudah diakses oleh siapa saja.
                    </p>
                    <span class="inline-flex items-center gap-1.5 text-xs font-bold text-peony">
                        <span class="material-symbols-outlined text-sm">auto_awesome</span>
                        Integrasi Ontologi OWL &amp; Estetika Ruang Hijau
                    </span>
                </div>

                <div class="glass-vitrine-light rounded-[2rem] p-7 relative overflow-hidden">
                    <div class="flex items-center gap-3 mb-4">
                        <div class="w-11 h-11 rounded-2xl bg-moss/25 text-forest flex items-center justify-center">
                            <span class="material-symbols-outlined">task_alt</span>
                        </div>
                        <div>
                            <span class="text-[10px] font-extrabold uppercase tracking-widest text-moss block">Komitmen Terarah</span>
                            <h3 class="text-xl font-extrabold text-forest">Misi Kami</h3>
                        </div>
                    </div>
                    <ul class="space-y-2.5 text-xs md:text-sm text-forest/80 leading-relaxed">
                        <li class="flex items-start gap-2">
                            <span class="material-symbols-outlined text-moss text-base mt-0.5">check_circle</span>
                            <span>Menyajikan kurasi 63 varietas tanaman hias dalam 11 kelompok taksonomi dengan foto asli terverifikasi.</span>
                        </li>
                        <li class="flex items-start gap-2">
                            <span class="material-symbols-outlined text-moss text-base mt-0.5">check_circle</span>
                            <span>Mengimplementasikan pencarian semantik multi-atribut menggunakan Apache Jena 5.6.0 dan SPARQL.</span>
                        </li>
                        <li class="flex items-start gap-2">
                            <span class="material-symbols-outlined text-moss text-base mt-0.5">check_circle</span>
                            <span>Menyediakan panduan perawatan presisi dan diagnosis hama/penyakit langsung dari relasi objek ontologi.</span>
                        </li>
                    </ul>
                </div>
            </div>
        </section>

        <!-- 6 Pilar Arsitektur Semantic Web & Ontologi OWL (Requirement 6.G) -->
        <section class="mb-16">
            <div class="flex flex-col md:flex-row md:items-end justify-between mb-8 gap-3">
                <div>
                    <span class="text-[11px] font-extrabold uppercase tracking-[0.14em] text-peony">Arsitektur Inti Semantic Web</span>
                    <h2 class="text-2xl md:text-3xl font-extrabold text-forest mt-1">6 Komponen Ontologi pada FloraSense</h2>
                </div>
                <p class="text-xs text-forest/70 max-w-md">
                    Penjelasan teknis bagaimana RDF, OWL, SPARQL, Class, Individual, Data Property, dan Object Property bekerja di backend FloraSense.
                </p>
            </div>

            <div class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
                <!-- 1. Ontology, RDF & OWL -->
                <div class="glass-vitrine-light rounded-[2rem] p-6 flex flex-col justify-between">
                    <div>
                        <div class="flex items-center justify-between mb-4">
                            <div class="w-10 h-10 rounded-2xl bg-forest text-beige flex items-center justify-center">
                                <span class="material-symbols-outlined text-lg">schema</span>
                            </div>
                            <span class="text-[10px] font-extrabold uppercase tracking-widest text-forest/50">Pilar 01</span>
                        </div>
                        <h3 class="text-base font-extrabold text-forest mb-2">Ontology, RDF, &amp; OWL</h3>
                        <p class="text-xs text-forest/75 leading-relaxed mb-4">
                            <strong>RDF (Resource Description Framework)</strong> menyimpan pengetahuan dalam bentuk kalimat <em>Subject – Predicate – Object</em> (Triple). <strong>OWL (Web Ontology Language)</strong> mendefinisikan struktur formal hierarki kelas (<code class="bg-beige px-1.5 rounded">rdfs:subClassOf</code>) dan relasi ekuivalensi varian (<code class="bg-beige px-1.5 rounded">owl:sameAs</code>).
                        </p>
                    </div>
                    <span class="text-[11px] font-bold text-moss">${totalStatements} Triple RDF Terindeks</span>
                </div>

                <!-- 2. Class & SubClass -->
                <div class="glass-vitrine-light rounded-[2rem] p-6 flex flex-col justify-between">
                    <div>
                        <div class="flex items-center justify-between mb-4">
                            <div class="w-10 h-10 rounded-2xl bg-petal text-peony flex items-center justify-center">
                                <span class="material-symbols-outlined text-lg">category</span>
                            </div>
                            <span class="text-[10px] font-extrabold uppercase tracking-widest text-forest/50">Pilar 02</span>
                        </div>
                        <h3 class="text-base font-extrabold text-forest mb-2">Class &amp; SubClass (<code class="text-xs">owl:Class</code>)</h3>
                        <p class="text-xs text-forest/75 leading-relaxed mb-4">
                            Kelas induk tanaman adalah <code class="bg-beige px-1.5 rounded">:JenisTanamanHias</code> yang membawahi sub-kelas kelompok: <code class="bg-beige px-1 rounded">:Alpinia</code>, <code class="bg-beige px-1 rounded">:Anggrek</code>, <code class="bg-beige px-1 rounded">:Anthurium</code>, <code class="bg-beige px-1 rounded">:Anyelir</code>, <code class="bg-beige px-1 rounded">:Gerbera</code>, <code class="bg-beige px-1 rounded">:Gladiol</code>, <code class="bg-beige px-1 rounded">:Krisan</code>, <code class="bg-beige px-1 rounded">:Lili</code>, <code class="bg-beige px-1 rounded">:Mawar</code> (<code class="bg-beige px-1 rounded">:MawarModern</code> &amp; <code class="bg-beige px-1 rounded">:MawarKuno</code>), dan <code class="bg-beige px-1 rounded">:Sedap_Malam</code>, serta kelas <code class="bg-beige px-1 rounded">:Hama</code>, <code class="bg-beige px-1 rounded">:Penyakit</code>, dan <code class="bg-beige px-1 rounded">:MediaTanam</code>.
                        </p>
                    </div>
                    <span class="text-[11px] font-bold text-peony">${totalClasses} Kelas OWL Terdefinisi</span>
                </div>

                <!-- 3. NamedIndividual -->
                <div class="glass-vitrine-light rounded-[2rem] p-6 flex flex-col justify-between">
                    <div>
                        <div class="flex items-center justify-between mb-4">
                            <div class="w-10 h-10 rounded-2xl bg-moss/25 text-forest flex items-center justify-center">
                                <span class="material-symbols-outlined text-lg">local_florist</span>
                            </div>
                            <span class="text-[10px] font-extrabold uppercase tracking-widest text-forest/50">Pilar 03</span>
                        </div>
                        <h3 class="text-base font-extrabold text-forest mb-2">Individual (<code class="text-xs">owl:NamedIndividual</code>)</h3>
                        <p class="text-xs text-forest/75 leading-relaxed mb-4">
                            Individual adalah objek nyata anggota suatu kelas. Ontologi kami memuat <strong>63 individual tanaman utama</strong> (seperti <code class="bg-beige px-1 rounded">:AnggrekBulan</code>, <code class="bg-beige px-1 rounded">:DamaskRose</code>), ditambah individual varian warna, 9 warna bunga, 5 hama, 5 penyakit, serta puluhan parameter lingkungan &amp; perawatan.
                        </p>
                    </div>
                    <span class="text-[11px] font-bold text-moss">${totalIndividuals} Total NamedIndividual</span>
                </div>

                <!-- 4. Object Property -->
                <div class="glass-vitrine-light rounded-[2rem] p-6 flex flex-col justify-between">
                    <div>
                        <div class="flex items-center justify-between mb-4">
                            <div class="w-10 h-10 rounded-2xl bg-midnight/15 text-midnight flex items-center justify-center">
                                <span class="material-symbols-outlined text-lg">hub</span>
                            </div>
                            <span class="text-[10px] font-extrabold uppercase tracking-widest text-forest/50">Pilar 04</span>
                        </div>
                        <h3 class="text-base font-extrabold text-forest mb-2">Object Property (<code class="text-xs">owl:ObjectProperty</code>)</h3>
                        <p class="text-xs text-forest/75 leading-relaxed mb-4">
                            Menghubungkan satu individual ke individual lain: <code class="bg-beige px-1 rounded">:memilikiWarna</code>, <code class="bg-beige px-1 rounded">:memerlukanPencahayaan</code>, <code class="bg-beige px-1 rounded">:memerlukanPenyiraman</code>, <code class="bg-beige px-1 rounded">:memerlukanSuhu</code>, <code class="bg-beige px-1 rounded">:memerlukanKelembapan</code>, <code class="bg-beige px-1 rounded">:menggunakanMediaTanam</code>, <code class="bg-beige px-1 rounded">:memerlukanPemupukan</code>, <code class="bg-beige px-1 rounded">:menggunakanMetodeBudidaya</code>, <code class="bg-beige px-1 rounded">:terserangHama</code>, dan <code class="bg-beige px-1 rounded">:terkenaPenyakit</code>.
                        </p>
                    </div>
                    <span class="text-[11px] font-bold text-midnight">${totalObjectProperties} Relasi Objek Aktif</span>
                </div>

                <!-- 5. Datatype Property -->
                <div class="glass-vitrine-light rounded-[2rem] p-6 flex flex-col justify-between">
                    <div>
                        <div class="flex items-center justify-between mb-4">
                            <div class="w-10 h-10 rounded-2xl bg-petal text-peony flex items-center justify-center">
                                <span class="material-symbols-outlined text-lg">data_object</span>
                            </div>
                            <span class="text-[10px] font-extrabold uppercase tracking-widest text-forest/50">Pilar 05</span>
                        </div>
                        <h3 class="text-base font-extrabold text-forest mb-2">Data Property (<code class="text-xs">owl:DatatypeProperty</code>)</h3>
                        <p class="text-xs text-forest/75 leading-relaxed mb-4">
                            Menyimpan nilai literal bertipe data (<code class="bg-beige px-1 rounded">xsd:string</code>, <code class="bg-beige px-1 rounded">xsd:boolean</code>, <code class="bg-beige px-1 rounded">xsd:int</code>) seperti <code class="bg-beige px-1 rounded">:NamaLokal</code>, <code class="bg-beige px-1 rounded">:NamaIlmiah</code>, <code class="bg-beige px-1 rounded">:Dekripsi</code>, <code class="bg-beige px-1 rounded">:Aroma</code>, <code class="bg-beige px-1 rounded">:Tinggi</code>, <code class="bg-beige px-1 rounded">:BentukDaun</code>, <code class="bg-beige px-1 rounded">:TingkatKesulitan</code>, <code class="bg-beige px-1 rounded">:GejalaHama</code>, dan <code class="bg-beige px-1 rounded">:GejalaPenyakit</code>.
                        </p>
                    </div>
                    <span class="text-[11px] font-bold text-peony">${totalDatatypeProperties} Atribut Literal</span>
                </div>

                <!-- 6. SPARQL & Apache Jena -->
                <div class="glass-vitrine-light rounded-[2rem] p-6 flex flex-col justify-between">
                    <div>
                        <div class="flex items-center justify-between mb-4">
                            <div class="w-10 h-10 rounded-2xl bg-forest text-beige flex items-center justify-center">
                                <span class="material-symbols-outlined text-lg">terminal</span>
                            </div>
                            <span class="text-[10px] font-extrabold uppercase tracking-widest text-forest/50">Pilar 06</span>
                        </div>
                        <h3 class="text-base font-extrabold text-forest mb-2">SPARQL &amp; Apache Jena 5.6.0</h3>
                        <p class="text-xs text-forest/75 leading-relaxed mb-4">
                            Layer Repository Java mengeksekusi kueri <strong>SPARQL</strong> melalui Apache Jena untuk menelusuri graf pengetahuan, membaca anotasi sinonim (<code class="bg-beige px-1 rounded">:altLabel</code> &amp; <code class="bg-beige px-1 rounded">:prefLabel</code>), dan memproses pencarian semantik multi-kondisi secara transparan.
                        </p>
                    </div>
                    <span class="text-[11px] font-bold text-forest">100% Berbasis Graf Ontologi</span>
                </div>
            </div>
        </section>

        <!-- Example SPARQL Query Vitrine -->
        <section class="sanctuary-hero-bg rounded-[2.25rem] p-7 md:p-10 text-beige shadow-xl border border-petal/30">
            <div class="flex flex-col md:flex-row md:items-center justify-between gap-4 mb-5">
                <div>
                    <span class="text-[10px] font-extrabold uppercase tracking-widest text-peony block mb-1">Transparansi Kueri Semantik</span>
                    <h2 class="text-xl md:text-2xl font-bold text-beige">Contoh Kueri SPARQL pada Backend FloraSense</h2>
                </div>
                <span class="px-3.5 py-1 rounded-full bg-white/10 text-petal font-mono text-xs">
                    Namespace: ${ontologyNamespace}
                </span>
            </div>
            <pre class="bg-black/40 border border-white/10 text-petal p-5 rounded-2xl text-xs font-mono overflow-x-auto leading-relaxed">PREFIX : &lt;http://www.semanticweb.org/asus/ontologies/2026/8/untitled-ontology-13#&gt;
PREFIX rdf: &lt;http://www.w3.org/1999/02/22-rdf-syntax-ns#&gt;
PREFIX rdfs: &lt;http://www.w3.org/2000/01/rdf-schema#&gt;
PREFIX owl: &lt;http://www.w3.org/2002/07/owl#&gt;

SELECT DISTINCT ?plant ?namaLokal ?namaIlmiah ?warna ?cahaya ?air WHERE {
  ?plant a owl:NamedIndividual ;
         rdf:type ?cls ;
         :NamaLokal ?namaLokal ;
         :NamaIlmiah ?namaIlmiah .
  ?cls rdfs:subClassOf* :JenisTanamanHias .
  FILTER NOT EXISTS { ?plant :varianDari ?parent }
  OPTIONAL { ?plant :memilikiWarna ?warna }
  OPTIONAL { ?plant :memerlukanPencahayaan ?cahaya }
  OPTIONAL { ?plant :memerlukanPenyiraman ?air }
}</pre>
        </section>
    </main>

    <!-- Deep Forest Sanctuary Footer -->
    <footer class="sanctuary-hero-bg text-beige border-t border-petal/20 mt-14">
        <div class="max-w-7xl mx-auto px-5 md:px-10 py-10 flex flex-col sm:flex-row justify-between items-center gap-4 text-xs text-beige/70">
            <p>© 2026 FloraSense Botanical Glass Sanctuary • Java 17, Jakarta Servlet 6.0, JSP, Apache Jena 5.6.0.</p>
            <div class="flex gap-5">
                <a class="hover:text-peony" href="${pageContext.request.contextPath}/home">Beranda</a>
                <a class="hover:text-peony" href="${pageContext.request.contextPath}/plants">Eksplorasi</a>
                <a class="hover:text-peony" href="${pageContext.request.contextPath}/search">Pencarian</a>
                <a class="hover:text-peony" href="${pageContext.request.contextPath}/care">Perawatan</a>
                <a class="hover:text-peony" href="${pageContext.request.contextPath}/diagnosis">Diagnosis</a>
            </div>
        </div>
    </footer>

    <script src="${pageContext.request.contextPath}/assets/js/main.js"></script>
</body>
</html>
