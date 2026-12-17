<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="id">
<head>
    <meta charset="UTF-8"/>
    <meta content="width=device-width, initial-scale=1.0" name="viewport"/>
    <title>FloraSense — Botanical Glass Sanctuary &amp; Semantic Web</title>
    <script src="https://cdn.tailwindcss.com?plugins=forms,container-queries"></script>
    <link href="https://fonts.googleapis.com/css2?family=Plus+Jakarta+Sans:ital,wght@0,400;0,500;0,600;0,700;0,800;1,400;1,600&display=swap" rel="stylesheet"/>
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
            <!-- Brand Logo -->
            <a href="${pageContext.request.contextPath}/home" class="flex items-center gap-3 group">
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

            <!-- Center Frosted Capsule Nav -->
            <div class="hidden lg:flex items-center glass-nav-capsule space-x-1">
                <a href="${pageContext.request.contextPath}/home"
                   class="px-4 py-2 rounded-full text-xs font-bold bg-moss/30 text-beige border border-moss/50 flex items-center gap-1.5 shadow-sm">
                    <span class="w-1.5 h-1.5 rounded-full bg-peony"></span>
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
                   class="px-4 py-2 rounded-full text-xs font-semibold text-beige/80 hover:text-beige hover:bg-white/10 transition-all">
                    Tentang Kami
                </a>
            </div>

            <!-- Right CTA Pill -->
            <div class="flex items-center gap-3">
                <a href="${pageContext.request.contextPath}/plants"
                   class="hidden sm:inline-flex items-center gap-2 btn-peony px-5 py-2.5 rounded-full text-xs font-bold">
                    <span class="material-symbols-outlined text-sm">local_florist</span>
                    <span>${totalPlants} Spesies OWL</span>
                </a>
                <button type="button" id="mobileMenuBtn" class="lg:hidden p-2.5 rounded-full bg-white/10 text-beige border border-petal/30">
                    <span class="material-symbols-outlined">menu</span>
                </button>
            </div>
        </div>

        <!-- Mobile Menu Dropdown -->
        <div id="mobileMenu" class="hidden lg:hidden px-6 pb-5 pt-2 space-y-2 bg-forest-deep/95 backdrop-blur-xl border-t border-petal/20">
            <a class="block py-2.5 px-4 rounded-full bg-moss/30 text-beige font-bold text-sm" href="${pageContext.request.contextPath}/home">Beranda</a>
            <a class="block py-2.5 px-4 rounded-full text-beige/80 hover:bg-white/10 text-sm" href="${pageContext.request.contextPath}/plants">Eksplorasi Tanaman</a>
            <a class="block py-2.5 px-4 rounded-full text-beige/80 hover:bg-white/10 text-sm" href="${pageContext.request.contextPath}/search">Pencarian Semantik</a>
            <a class="block py-2.5 px-4 rounded-full text-beige/80 hover:bg-white/10 text-sm" href="${pageContext.request.contextPath}/care">Panduan Perawatan</a>
            <a class="block py-2.5 px-4 rounded-full text-beige/80 hover:bg-white/10 text-sm" href="${pageContext.request.contextPath}/diagnosis">Diagnosis Tanaman</a>
            <a class="block py-2.5 px-4 rounded-full text-beige/80 hover:bg-white/10 text-sm" href="${pageContext.request.contextPath}/about">Tentang Kami</a>
        </div>
    </nav>

    <main>
        <!-- HERO SECTION: Deep Forest Canvas with Botanical Glassmorphism -->
        <section class="sanctuary-hero-bg text-beige pt-12 pb-20 md:py-20 px-5 md:px-10 overflow-hidden">
            <div class="max-w-7xl mx-auto grid grid-cols-1 lg:grid-cols-12 gap-12 items-center">
                <!-- Left 7 Cols: Editorial Title, Search Capsule, Glass CTA & Metrics -->
                <div class="lg:col-span-7 z-10">
                    <!-- Frosted Pill Callout -->
                    <div class="inline-flex items-center gap-2 px-4 py-1.5 rounded-full glass-panel-dark mb-6">
                        <span class="material-symbols-outlined text-peony text-sm">auto_awesome</span>
                        <span class="text-[11px] font-bold uppercase tracking-[0.1em] text-petal">
                            Kurasi Botani Terlengkap • Semantic Web OWL
                        </span>
                    </div>

                    <h1 class="text-4xl sm:text-5xl md:text-[52px] font-bold tracking-[-0.03em] leading-[1.12] text-beige mb-5">
                        Eksplorasi Tanaman Hias<br/>
                        <span class="text-peony">Berbasis</span> <span class="text-rosy">Semantic Web</span>
                    </h1>

                    <p class="text-beige/80 text-base md:text-lg max-w-xl leading-relaxed mb-8 font-normal">
                        Temukan <strong class="text-petal font-semibold">${totalPlants} varietas tanaman hias pilihan</strong> dan panduan perawatan menyeluruh berbasis ontologi <code class="text-xs bg-white/10 px-2 py-0.5 rounded-full text-petal">Knowledge_Tanaman_Hias_Diperluas.owl</code> untuk menciptakan suasana hunian yang asri, segar, dan menenangkan.
                    </p>

                    <!-- Frosted Capsule Search Bar -->
                    <form action="${pageContext.request.contextPath}/search" method="get" class="max-w-xl mb-5">
                        <div class="search-capsule-glass rounded-full p-1.5 flex items-center">
                            <span class="material-symbols-outlined text-moss ml-4 mr-2">search</span>
                            <input type="text" name="q"
                                   placeholder="Cari tanaman favorit, bunga, warna, atau karakteristik (misal: Anggrek ungu)..."
                                   class="w-full bg-transparent border-none focus:ring-0 text-forest placeholder:text-forest/50 text-sm font-medium py-2.5"/>
                            <button type="submit" class="btn-moss px-6 py-2.5 rounded-full text-xs font-bold flex items-center gap-1.5 whitespace-nowrap">
                                <span>Cari</span>
                                <span class="material-symbols-outlined text-sm">arrow_forward</span>
                            </button>
                        </div>
                    </form>

                    <!-- Semantic Query Chips -->
                    <div class="mb-8">
                        <span class="text-[11px] font-bold uppercase tracking-wider text-petal/75 block mb-2">
                            Eksplorasi Kueri Semantik SPARQL:
                        </span>
                        <div class="flex flex-wrap gap-2">
                            <c:forEach var="exampleQuery" items="${exampleQueries}" begin="0" end="5">
                                <a href="${pageContext.request.contextPath}/search?q=${exampleQuery}"
                                   class="text-xs px-3.5 py-1.5 rounded-full bg-white/10 hover:bg-peony hover:text-dew text-beige/90 border border-petal/25 transition-all backdrop-blur-md">
                                    "<c:out value="${exampleQuery}"/>"
                                </a>
                            </c:forEach>
                        </div>
                    </div>

                    <!-- Primary Peony CTA & Secondary Glass CTA -->
                    <div class="flex flex-wrap items-center gap-4 mb-10">
                        <a href="${pageContext.request.contextPath}/plants"
                           class="btn-peony px-7 py-3.5 rounded-full text-sm font-bold flex items-center gap-2">
                            <span>Eksplorasi Tanaman</span>
                            <span class="material-symbols-outlined text-base">north_east</span>
                        </a>
                        <a href="${pageContext.request.contextPath}/care"
                           class="btn-glass-secondary px-7 py-3.5 rounded-full text-sm font-semibold flex items-center gap-2">
                            <span>Pelajari Perawatan</span>
                            <span class="material-symbols-outlined text-base text-petal">menu_book</span>
                        </a>
                    </div>

                    <!-- 3 Frosted Glass Stat Pods (Matching Reference Screenshot) -->
                    <div class="grid grid-cols-3 gap-3.5 max-w-lg">
                        <div class="glass-panel-dark rounded-2xl p-4">
                            <p class="text-2xl md:text-3xl font-extrabold text-beige">${totalPlants}+</p>
                            <p class="text-xs text-petal/80 font-medium mt-0.5">Varietas Pilihan</p>
                        </div>
                        <div class="glass-panel-dark rounded-2xl p-4">
                            <p class="text-2xl md:text-3xl font-extrabold text-peony">100%</p>
                            <p class="text-xs text-petal/80 font-medium mt-0.5">Panduan Ontologi</p>
                        </div>
                        <div class="glass-panel-dark rounded-2xl p-4">
                            <p class="text-2xl md:text-3xl font-extrabold text-moss">${totalClasses}</p>
                            <p class="text-xs text-petal/80 font-medium mt-0.5">Kelas Taksonomi</p>
                        </div>
                    </div>
                </div>

                <!-- Right 5 Cols: Greenhouse Frosted Glass Hero Vitrine -->
                <div class="lg:col-span-5">
                    <c:set var="heroPlant" value="${featuredPlants[0]}" />
                    <div class="greenhouse-frame p-3.5 relative group">
                        <div class="relative rounded-[1.75rem] overflow-hidden aspect-[4/5] bg-forest-deep">
                            <img src="${pageContext.request.contextPath}/${not empty heroPlant ? heroPlant.image : 'images/Anggrek/AnggrekPhalaenopsis.jpg'}"
                                 alt="<c:out value='${not empty heroPlant ? heroPlant.namaLokal : "Anggrek Bulan"}'/>"
                                 onerror="this.onerror=null;this.src='${pageContext.request.contextPath}/images/Anggrek/AnggrekPhalaenopsis.jpg';"
                                 class="w-full h-full object-cover group-hover:scale-105 transition-transform duration-700"/>
                            <div class="absolute inset-0 bg-gradient-to-t from-forest-deep/80 via-transparent to-black/20"></div>

                            <!-- Top Floating Badge -->
                            <div class="absolute top-4 left-4 right-4 flex justify-between items-center">
                                <span class="px-3.5 py-1.5 rounded-full bg-forest/75 backdrop-blur-md text-petal text-[11px] font-bold uppercase tracking-wider border border-petal/30">
                                    <c:out value="${not empty heroPlant ? heroPlant.kelompok : 'Anggrek'}"/> • <c:out value="${not empty heroPlant ? heroPlant.keluargaTanaman : 'Orchidaceae'}"/>
                                </span>
                                <span class="w-9 h-9 rounded-full bg-white/20 backdrop-blur-md flex items-center justify-center text-dew border border-white/30">
                                    <span class="material-symbols-outlined text-base">favorite</span>
                                </span>
                            </div>

                            <!-- Bottom Floating Glass Capsule (Matches Reference Image) -->
                            <a href="${pageContext.request.contextPath}/plant?id=${not empty heroPlant ? heroPlant.id : 'AnggrekBulan'}"
                               class="glass-floating-pill absolute bottom-4 left-4 right-4 rounded-2xl p-4 flex items-center justify-between group/pill hover:bg-white transition-all">
                                <div class="flex items-center gap-3.5">
                                    <div class="w-10 h-10 rounded-full bg-petal flex items-center justify-center text-peony">
                                        <span class="material-symbols-outlined">psychiatry</span>
                                    </div>
                                    <div>
                                        <p class="font-bold text-forest text-base leading-tight">
                                            <c:out value="${not empty heroPlant ? heroPlant.namaLokal : 'Anggrek Bulan'}"/> (<c:out value="${not empty heroPlant ? heroPlant.namaIlmiah : 'Phalaenopsis amabilis'}"/>)
                                        </p>
                                        <p class="text-xs font-semibold text-peony mt-0.5">
                                            Koleksi Botani Utama ✦ Klik untuk Detail Ontologi
                                        </p>
                                    </div>
                                </div>
                                <div class="w-9 h-9 rounded-full bg-petal/70 text-forest flex items-center justify-center group-hover/pill:bg-peony group-hover/pill:text-dew transition-colors">
                                    <span class="material-symbols-outlined text-base">arrow_forward</span>
                                </div>
                            </a>
                        </div>
                    </div>
                </div>
            </div>
        </section>

        <!-- CATEGORY PILLARS: Taksonomi Populer (11 Kelompok Tanaman Ontologi) -->
        <section class="max-w-7xl mx-auto px-5 md:px-10 pt-16 pb-10">
            <div class="flex flex-col sm:flex-row sm:items-end justify-between mb-8 gap-4">
                <div>
                    <span class="text-[11px] font-extrabold uppercase tracking-[0.14em] text-peony flex items-center gap-1.5">
                        <span class="w-2 h-2 rounded-full bg-peony"></span>
                        Taksonomi Populer Ontologi OWL
                    </span>
                    <h2 class="text-2xl md:text-3xl font-bold text-forest tracking-tight mt-1">
                        Kategori Tanaman Pilihan
                    </h2>
                </div>
                <a href="${pageContext.request.contextPath}/plants"
                   class="text-xs font-bold text-midnight hover:text-peony flex items-center gap-1 transition-colors">
                    <span>Lihat Semua (${totalPlants} Spesimen)</span>
                    <span class="material-symbols-outlined text-sm">arrow_forward</span>
                </a>
            </div>

            <div class="grid grid-cols-2 sm:grid-cols-3 md:grid-cols-4 lg:grid-cols-6 gap-4">
                <c:forEach var="cat" items="${categories}">
                    <a href="${pageContext.request.contextPath}/plants?category=${cat}"
                       class="glass-vitrine-light rounded-[1.75rem] p-5 text-center flex flex-col items-center justify-center group">
                        <div class="w-12 h-12 rounded-2xl bg-petal/60 group-hover:bg-peony text-peony group-hover:text-dew flex items-center justify-center mb-3 transition-colors shadow-sm">
                            <span class="material-symbols-outlined text-2xl">local_florist</span>
                        </div>
                        <h3 class="font-bold text-sm text-forest group-hover:text-peony transition-colors">
                            <c:out value="${cat}"/>
                        </h3>
                        <span class="text-[11px] font-semibold text-rosy mt-0.5">SubClass OWL</span>
                    </a>
                </c:forEach>
                <a href="${pageContext.request.contextPath}/plants"
                   class="glass-vitrine-light rounded-[1.75rem] p-5 text-center flex flex-col items-center justify-center group bg-forest/5">
                    <div class="w-12 h-12 rounded-2xl bg-moss/25 group-hover:bg-moss text-forest group-hover:text-beige flex items-center justify-center mb-3 transition-colors">
                        <span class="material-symbols-outlined text-2xl">grid_view</span>
                    </div>
                    <h3 class="font-bold text-sm text-forest">Semua Koleksi</h3>
                    <span class="text-[11px] font-semibold text-moss mt-0.5">${totalPlants} Spesies</span>
                </a>
            </div>
        </section>

        <!-- FEATURED SPECIMENS: Tanaman Pilihan Terpopuler -->
        <section class="max-w-7xl mx-auto px-5 md:px-10 py-12">
            <div class="flex flex-col sm:flex-row sm:items-end justify-between mb-8 gap-4">
                <div>
                    <span class="text-[11px] font-extrabold uppercase tracking-[0.14em] text-moss flex items-center gap-1.5">
                        <span class="w-2 h-2 rounded-full bg-moss"></span>
                        Spesimen Unggulan
                    </span>
                    <h2 class="text-2xl md:text-3xl font-bold text-forest tracking-tight mt-1">
                        Tanaman Pilihan Terpopuler
                    </h2>
                </div>
                <a href="${pageContext.request.contextPath}/plants"
                   class="text-xs font-bold text-forest hover:text-peony flex items-center gap-1.5 transition-colors">
                    <span>Lihat Seluruh Katalog</span>
                    <span class="material-symbols-outlined text-sm">arrow_forward</span>
                </a>
            </div>

            <div class="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 gap-7">
                <c:forEach var="plant" items="${featuredPlants}">
                    <div class="glass-vitrine-light rounded-[2rem] p-3.5 flex flex-col justify-between">
                        <div>
                            <!-- Top Inset Plant Photo -->
                            <a href="${pageContext.request.contextPath}/plant?id=${plant.id}"
                               class="relative rounded-[1.5rem] overflow-hidden aspect-[4/3] block bg-forest/10 mb-4 group">
                                <img src="${pageContext.request.contextPath}/${plant.image}"
                                     alt="<c:out value='${plant.namaLokal}'/>"
                                     onerror="this.onerror=null;this.src='${pageContext.request.contextPath}/images/Anggrek/AnggrekPhalaenopsis.jpg';"
                                     class="w-full h-full object-cover group-hover:scale-105 transition-transform duration-500"/>
                                <div class="absolute inset-0 bg-gradient-to-t from-black/55 via-transparent to-transparent"></div>

                                <!-- Upper Right Frosted Circular Trigger -->
                                <span class="absolute top-3 right-3 w-8 h-8 rounded-full bg-white/80 backdrop-blur-md text-peony flex items-center justify-center shadow">
                                    <span class="material-symbols-outlined text-sm">bookmark_heart</span>
                                </span>

                                <!-- Bottom Left Pills Over Photo -->
                                <div class="absolute bottom-3 left-3 flex flex-wrap gap-1.5">
                                    <span class="badge-peony text-[10px] font-bold px-3 py-1 rounded-full">
                                        ✦ <c:out value="${plant.kategori}"/>
                                    </span>
                                    <span class="bg-white/90 backdrop-blur-md text-forest text-[10px] font-bold px-3 py-1 rounded-full">
                                        <c:out value="${plant.tingkatKesulitan}"/>
                                    </span>
                                </div>
                            </a>

                            <!-- Card Body -->
                            <div class="px-2">
                                <div class="flex items-start justify-between gap-2 mb-1.5">
                                    <div>
                                        <a href="${pageContext.request.contextPath}/plant?id=${plant.id}" class="hover:text-peony transition-colors">
                                            <h3 class="font-bold text-lg text-forest leading-snug">
                                                <c:out value="${plant.namaLokal}"/>
                                            </h3>
                                        </a>
                                        <p class="text-xs italic text-forest/65">
                                            <c:out value="${plant.namaIlmiah}"/>
                                        </p>
                                    </div>
                                    <span class="badge-petal text-[10px] font-bold px-2.5 py-1 rounded-full whitespace-nowrap">
                                        <c:out value="${plant.kelompok}"/>
                                    </span>
                                </div>

                                <p class="text-xs text-forest/75 line-clamp-2 mb-4 leading-relaxed">
                                    <c:out value="${plant.deskripsi}"/>
                                </p>

                                <!-- Nested Glass Spec Grid -->
                                <div class="spec-pod-beige rounded-2xl p-3 grid grid-cols-2 gap-2 text-[11px] mb-4">
                                    <div class="flex items-center gap-1.5 text-forest font-semibold truncate">
                                        <span class="material-symbols-outlined text-sm text-moss">wb_sunny</span>
                                        <span class="truncate"><c:out value="${plant.pencahayaan}"/></span>
                                    </div>
                                    <div class="flex items-center gap-1.5 text-forest font-semibold truncate">
                                        <span class="material-symbols-outlined text-sm text-midnight">water_drop</span>
                                        <span class="truncate"><c:out value="${plant.penyiraman}"/></span>
                                    </div>
                                </div>
                            </div>
                        </div>

                        <!-- Bottom Pink/Peony Pill Action Bar -->
                        <div class="px-2 pb-1 flex items-center gap-2">
                            <a href="${pageContext.request.contextPath}/plant?id=${plant.id}"
                               class="flex-1 btn-peony py-2.5 px-4 rounded-full text-xs font-bold flex items-center justify-center gap-1.5">
                                <span>Lihat Detail</span>
                                <span class="material-symbols-outlined text-sm">arrow_forward</span>
                            </a>
                            <a href="${pageContext.request.contextPath}/care?id=${plant.id}"
                               class="w-9 h-9 rounded-full bg-moss/15 hover:bg-moss text-forest hover:text-beige flex items-center justify-center transition-colors"
                               title="Panduan Perawatan">
                                <span class="material-symbols-outlined text-sm">water_drop</span>
                            </a>
                            <a href="${pageContext.request.contextPath}/diagnosis?plant=${plant.id}"
                               class="w-9 h-9 rounded-full bg-petal/70 hover:bg-peony text-peony hover:text-dew flex items-center justify-center transition-colors"
                               title="Diagnosis Tanaman">
                                <span class="material-symbols-outlined text-sm">health_and_safety</span>
                            </a>
                        </div>
                    </div>
                </c:forEach>
            </div>
        </section>

        <!-- SEMANTIC WEB SANCTUARY BANNER -->
        <section class="max-w-7xl mx-auto px-5 md:px-10 py-10">
            <div class="sanctuary-hero-bg rounded-[2.25rem] p-8 md:p-12 text-beige shadow-xl border border-petal/30 grid grid-cols-1 lg:grid-cols-12 gap-8 items-center">
                <div class="lg:col-span-8">
                    <span class="inline-flex items-center gap-1.5 px-3.5 py-1 rounded-full bg-white/10 text-petal text-[11px] font-bold uppercase tracking-wider mb-3 border border-petal/25">
                        <span class="material-symbols-outlined text-xs text-peony">hub</span>
                        Apache Jena 5.6.0 &amp; SPARQL Engine
                    </span>
                    <h2 class="text-2xl md:text-4xl font-bold text-beige tracking-tight mb-3">
                        Butuh Diagnosis Gejala atau Panduan Perawatan Presisi?
                    </h2>
                    <p class="text-beige/80 text-sm md:text-base leading-relaxed max-w-2xl">
                        Seluruh informasi kebutuhan cahaya (Lux), frekuensi penyiraman, kelembapan, hingga analisis gejala hama dan penyakit terhubung langsung dengan <strong class="text-petal">${totalStatements} pernyataan RDF</strong> di dalam ontologi OWL kami.
                    </p>
                </div>
                <div class="lg:col-span-4 flex flex-wrap lg:justify-end gap-3">
                    <a href="${pageContext.request.contextPath}/diagnosis"
                       class="btn-peony px-6 py-3.5 rounded-full text-xs font-bold flex items-center gap-2">
                        <span class="material-symbols-outlined text-sm">troubleshoot</span>
                        <span>Buka Klinik Diagnosis</span>
                    </a>
                    <a href="${pageContext.request.contextPath}/about"
                       class="btn-warm-beige px-6 py-3.5 rounded-full text-xs font-bold flex items-center gap-2">
                        <span>Arsitektur OWL</span>
                    </a>
                </div>
            </div>
        </section>
    </main>

    <!-- Deep Forest Sanctuary Footer -->
    <footer class="sanctuary-hero-bg text-beige border-t border-petal/20 mt-12">
        <div class="max-w-7xl mx-auto px-5 md:px-10 py-14">
            <div class="grid grid-cols-1 md:grid-cols-4 gap-10 mb-10">
                <div class="md:col-span-2">
                    <a href="${pageContext.request.contextPath}/home" class="flex items-center gap-3 mb-4">
                        <div class="w-9 h-9 rounded-full bg-gradient-to-br from-moss to-midnight flex items-center justify-center border border-petal/40">
                            <span class="material-symbols-outlined text-beige text-lg">spa</span>
                        </div>
                        <span class="text-xl font-extrabold tracking-tight text-beige">
                            FloraSense<span class="text-peony">.</span>
                        </span>
                    </a>
                    <p class="text-beige/75 text-sm max-w-md leading-relaxed mb-4">
                        Bring Nature Closer to You. Panduan botani kurasi, katalog flora estetika, dan solusi perawatan cerdas berbasis Semantic Web (<code class="text-petal text-xs">Knowledge_Tanaman_Hias_Diperluas.owl</code>).
                    </p>
                    <div class="inline-flex items-center gap-2 px-3.5 py-1.5 rounded-full bg-white/10 text-petal text-[11px] font-semibold border border-petal/20">
                        <span class="w-2 h-2 rounded-full bg-moss"></span>
                        KOLEKSI BOTANI TERKURASI • ${totalPlants} SPESIES INDONESIA
                    </div>
                </div>
                <div>
                    <h4 class="font-bold text-petal mb-4 text-xs uppercase tracking-widest">Eksplorasi</h4>
                    <ul class="space-y-2.5 text-sm text-beige/80">
                        <li><a class="hover:text-peony transition-colors" href="${pageContext.request.contextPath}/home">Beranda</a></li>
                        <li><a class="hover:text-peony transition-colors" href="${pageContext.request.contextPath}/plants">Katalog 63 Tanaman</a></li>
                        <li><a class="hover:text-peony transition-colors" href="${pageContext.request.contextPath}/search">Pencarian Semantik</a></li>
                    </ul>
                </div>
                <div>
                    <h4 class="font-bold text-petal mb-4 text-xs uppercase tracking-widest">Panduan &amp; Solusi</h4>
                    <ul class="space-y-2.5 text-sm text-beige/80">
                        <li><a class="hover:text-peony transition-colors" href="${pageContext.request.contextPath}/care">Jadwal &amp; Panduan Perawatan</a></li>
                        <li><a class="hover:text-peony transition-colors" href="${pageContext.request.contextPath}/diagnosis">Diagnosis Daun &amp; Hama</a></li>
                        <li><a class="hover:text-peony transition-colors" href="${pageContext.request.contextPath}/about">Tentang &amp; Arsitektur OWL</a></li>
                    </ul>
                </div>
            </div>
            <div class="pt-6 border-t border-white/10 flex flex-col sm:flex-row justify-between items-center gap-4 text-xs text-beige/65">
                <p>© 2026 FloraSense Botanical Glass Sanctuary. Seluruh hak cipta dilindungi.</p>
                <p>Java 17 • Jakarta Servlet 6.0 • JSP/JSTL • Apache Jena 5.6.0 • SPARQL</p>
            </div>
        </div>
    </footer>

    <script src="${pageContext.request.contextPath}/assets/js/main.js"></script>
</body>
</html>
