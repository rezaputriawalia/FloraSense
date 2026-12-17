<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<!DOCTYPE html>
<html lang="id">
<head>
    <meta charset="utf-8"/>
    <meta content="width=device-width, initial-scale=1.0" name="viewport"/>
    <title>Eksplorasi Koleksi Tanaman Hias — FloraSense</title>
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
        .list-view-mode {
            grid-template-columns: 1fr !important;
        }
        .list-view-mode .plant-card {
            flex-direction: row !important;
            align-items: stretch;
        }
        .list-view-mode .plant-card-img {
            width: 260px;
            min-width: 260px;
            height: auto !important;
            aspect-ratio: auto !important;
            margin-bottom: 0 !important;
        }
        @media (max-width: 640px) {
            .list-view-mode .plant-card {
                flex-direction: column !important;
            }
            .list-view-mode .plant-card-img {
                width: 100%;
                height: 220px !important;
            }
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
                   class="px-4 py-2 rounded-full text-xs font-bold bg-moss/30 text-beige border border-moss/50 flex items-center gap-1.5 shadow-sm">
                    <span class="w-1.5 h-1.5 rounded-full bg-peony"></span>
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

            <div class="flex items-center gap-3">
                <a href="${pageContext.request.contextPath}/search"
                   class="hidden sm:inline-flex items-center gap-1.5 btn-peony px-5 py-2.5 rounded-full text-xs font-bold">
                    <span class="material-symbols-outlined text-sm">psychology_alt</span>
                    <span>Pencarian Semantik</span>
                </a>
                <button type="button" id="mobileMenuBtn" class="lg:hidden p-2.5 rounded-full bg-white/10 text-beige border border-petal/30">
                    <span class="material-symbols-outlined">menu</span>
                </button>
            </div>
        </div>

        <div id="mobileMenu" class="hidden lg:hidden px-6 pb-5 pt-2 space-y-2 bg-forest-deep/95 backdrop-blur-xl border-t border-petal/20">
            <a class="block py-2.5 px-4 rounded-full text-beige/80 hover:bg-white/10 text-sm" href="${pageContext.request.contextPath}/home">Beranda</a>
            <a class="block py-2.5 px-4 rounded-full bg-moss/30 text-beige font-bold text-sm" href="${pageContext.request.contextPath}/plants">Eksplorasi Tanaman</a>
            <a class="block py-2.5 px-4 rounded-full text-beige/80 hover:bg-white/10 text-sm" href="${pageContext.request.contextPath}/search">Pencarian Semantik</a>
            <a class="block py-2.5 px-4 rounded-full text-beige/80 hover:bg-white/10 text-sm" href="${pageContext.request.contextPath}/care">Panduan Perawatan</a>
            <a class="block py-2.5 px-4 rounded-full text-beige/80 hover:bg-white/10 text-sm" href="${pageContext.request.contextPath}/diagnosis">Diagnosis Tanaman</a>
            <a class="block py-2.5 px-4 rounded-full text-beige/80 hover:bg-white/10 text-sm" href="${pageContext.request.contextPath}/about">Tentang Kami</a>
        </div>
    </nav>

    <!-- Header Section (Matches Reference Right Image) -->
    <header class="max-w-7xl mx-auto px-5 md:px-10 pt-8 pb-6">
        <!-- Breadcrumb -->
        <div class="flex items-center gap-2 text-xs text-forest/60 font-medium mb-5">
            <a href="${pageContext.request.contextPath}/home" class="hover:text-peony flex items-center gap-1">
                <span class="material-symbols-outlined text-sm">home</span> Beranda
            </a>
            <span>›</span>
            <span class="text-forest font-bold">Eksplorasi Tanaman</span>
        </div>

        <div class="flex flex-col lg:flex-row lg:items-center justify-between gap-6">
            <div class="max-w-2xl">
                <div class="inline-flex items-center gap-2 px-3.5 py-1 rounded-full badge-petal text-[11px] font-bold uppercase tracking-wider mb-3">
                    <span class="material-symbols-outlined text-xs">verified</span>
                    Katalog Herbarium Digital &amp; Konservasi • FloraSense OWL
                </div>
                <h1 class="text-3xl md:text-4xl font-extrabold text-forest tracking-tight mb-2">
                    Jelajahi Koleksi Tanaman Hias Kami
                </h1>
                <p class="text-forest/75 text-sm md:text-base leading-relaxed">
                    Temukan ragam flora tropis dan subtropis berdasarkan kelompok taksonomi, semarak warna bunga, kebutuhan paparan cahaya, dan frekuensi penyiraman dari basis pengetahuan ontologi.
                </p>
            </div>

            <!-- Right Frosted Species Counter Badge -->
            <div class="glass-vitrine-light rounded-2xl px-5 py-4 flex items-center gap-3.5 self-start lg:self-center">
                <div class="w-11 h-11 rounded-xl bg-midnight text-beige flex items-center justify-center shadow">
                    <span class="material-symbols-outlined">potted_plant</span>
                </div>
                <div>
                    <p class="text-xl font-extrabold text-forest leading-none">${totalAllPlants} Spesies</p>
                    <p class="text-[11px] font-semibold text-moss mt-1">✦ Terverifikasi Kurasi Botani OWL</p>
                </div>
            </div>
        </div>
    </header>

    <!-- Multi-Faceted Frosted Glass Filter Console -->
    <section class="max-w-7xl mx-auto px-5 md:px-10 mb-8">
        <form action="${pageContext.request.contextPath}/plants" method="get" id="filterForm" class="space-y-4">
            <input type="hidden" name="category" id="categoryInput" value="<c:out value='${selectedCategory}'/>"/>

            <!-- Capsule Search Bar -->
            <div class="glass-vitrine-light rounded-full p-2 flex flex-col sm:flex-row items-stretch sm:items-center gap-2">
                <div class="flex items-center flex-1 pl-4">
                    <span class="material-symbols-outlined text-moss mr-2.5">search</span>
                    <input type="text" name="q" id="searchInput" value="<c:out value='${keyword}'/>"
                           placeholder="Cari nama lokal, nama ilmiah, sinonim, warna, atau karakteristik (misal: Anggrek Bulan, Mawar Damask, kuping gajah)..."
                           class="w-full bg-transparent border-none focus:ring-0 text-sm font-medium text-forest placeholder:text-forest/45 py-2"/>
                </div>
                <div class="flex items-center gap-2 px-2 sm:px-0">
                    <button type="submit" class="btn-forest px-6 py-2.5 rounded-full text-xs font-bold flex items-center justify-center gap-1.5 flex-1 sm:flex-initial">
                        <span class="material-symbols-outlined text-sm">filter_alt</span>
                        <span>Cari Koleksi</span>
                    </button>
                </div>
            </div>

            <!-- Category Pills Row (11 Ontology Categories) -->
            <div class="flex items-center justify-between gap-3 flex-wrap pt-1">
                <div class="flex flex-wrap items-center gap-2">
                    <button type="button" onclick="selectCategory('')"
                            class="px-4 py-2 rounded-full text-xs font-bold transition-all flex items-center gap-1.5 ${empty selectedCategory ? 'btn-forest shadow-md' : 'glass-vitrine-light text-forest hover:border-peony'}">
                        <span class="material-symbols-outlined text-sm">grid_view</span>
                        <span>Semua Kategori (${totalAllPlants})</span>
                    </button>
                    <c:forEach var="cat" items="${categories}">
                        <button type="button" onclick="selectCategory('${cat}')"
                                class="px-4 py-2 rounded-full text-xs font-bold transition-all flex items-center gap-1.5 ${selectedCategory == cat ? 'btn-peony shadow-md' : 'glass-vitrine-light text-forest hover:border-peony'}">
                            <span class="material-symbols-outlined text-sm ${selectedCategory == cat ? 'text-dew' : 'text-peony'}">local_florist</span>
                            <span><c:out value="${cat}"/></span>
                        </button>
                    </c:forEach>
                </div>

                <!-- View Mode Toggle -->
                <div class="flex items-center gap-1.5 glass-vitrine-light p-1 rounded-full">
                    <button type="button" id="btnGridView" onclick="setCatalogView('grid')"
                            class="p-2 rounded-full bg-forest text-beige text-xs flex items-center justify-center transition-all" title="Tampilan Grid">
                        <span class="material-symbols-outlined text-base">grid_view</span>
                    </button>
                    <button type="button" id="btnListView" onclick="setCatalogView('list')"
                            class="p-2 rounded-full text-forest/70 hover:text-forest text-xs flex items-center justify-center transition-all" title="Tampilan Daftar">
                        <span class="material-symbols-outlined text-base">view_list</span>
                    </button>
                </div>
            </div>

            <!-- Sub-Toolbar: Attribute Dropdowns, Reset, Result Count & Sort -->
            <div class="glass-vitrine-light rounded-[1.75rem] p-4 grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-6 gap-3 items-center">
                <div>
                    <label class="block text-[10px] font-bold uppercase tracking-wider text-forest/60 mb-1">Warna Bunga</label>
                    <select name="warna" onchange="this.form.submit()" class="w-full rounded-full bg-beige/60 border-rosy/30 text-xs font-semibold text-forest py-2 px-3.5 focus:ring-peony focus:border-peony">
                        <option value="">Semua Warna</option>
                        <option value="Putih" ${selectedWarna == 'Putih' ? 'selected' : ''}>Putih</option>
                        <option value="Merah" ${selectedWarna == 'Merah' ? 'selected' : ''}>Merah</option>
                        <option value="Pink" ${selectedWarna == 'Pink' ? 'selected' : ''}>Pink / Merah Muda</option>
                        <option value="Kuning" ${selectedWarna == 'Kuning' ? 'selected' : ''}>Kuning</option>
                        <option value="Ungu" ${selectedWarna == 'Ungu' ? 'selected' : ''}>Ungu / Violet</option>
                        <option value="Oranye" ${selectedWarna == 'Oranye' ? 'selected' : ''}>Oranye / Jingga</option>
                        <option value="Hijau" ${selectedWarna == 'Hijau' ? 'selected' : ''}>Hijau</option>
                        <option value="Krem" ${selectedWarna == 'Krem' ? 'selected' : ''}>Krem</option>
                    </select>
                </div>

                <div>
                    <label class="block text-[10px] font-bold uppercase tracking-wider text-forest/60 mb-1">Kebutuhan Cahaya</label>
                    <select name="pencahayaan" onchange="this.form.submit()" class="w-full rounded-full bg-beige/60 border-rosy/30 text-xs font-semibold text-forest py-2 px-3.5 focus:ring-peony focus:border-peony">
                        <option value="">Semua Cahaya</option>
                        <option value="Teduh" ${selectedPencahayaan == 'Teduh' ? 'selected' : ''}>Teduh Parsial</option>
                        <option value="Penuh" ${selectedPencahayaan == 'Penuh' ? 'selected' : ''}>Sinar Matahari Penuh</option>
                        <option value="Tanpa_Sinar" ${selectedPencahayaan == 'Tanpa_Sinar' ? 'selected' : ''}>Terang Tanpa Sinar</option>
                        <option value="Hari_Pendek" ${selectedPencahayaan == 'Hari_Pendek' ? 'selected' : ''}>Fotoperiode Hari Pendek</option>
                    </select>
                </div>

                <div>
                    <label class="block text-[10px] font-bold uppercase tracking-wider text-forest/60 mb-1">Kebutuhan Air</label>
                    <select name="penyiraman" onchange="this.form.submit()" class="w-full rounded-full bg-beige/60 border-rosy/30 text-xs font-semibold text-forest py-2 px-3.5 focus:ring-peony focus:border-peony">
                        <option value="">Semua Penyiraman</option>
                        <option value="Sedikit" ${selectedPenyiraman == 'Sedikit' ? 'selected' : ''}>Hemat Air (150-300 ml)</option>
                        <option value="Banyak" ${selectedPenyiraman == 'Banyak' ? 'selected' : ''}>Air Cukup (400-500 ml)</option>
                        <option value="Penyiraman_Epifit" ${selectedPenyiraman == 'Penyiraman_Epifit' ? 'selected' : ''}>Epifit (Anggrek)</option>
                        <option value="Penyiraman_Anthurium" ${selectedPenyiraman == 'Penyiraman_Anthurium' ? 'selected' : ''}>Porous (Anthurium)</option>
                        <option value="Penyiraman_Umbi" ${selectedPenyiraman == 'Penyiraman_Umbi' ? 'selected' : ''}>Tanaman Umbi</option>
                    </select>
                </div>

                <div>
                    <label class="block text-[10px] font-bold uppercase tracking-wider text-forest/60 mb-1">Tingkat Perawatan</label>
                    <select name="kesulitan" onchange="this.form.submit()" class="w-full rounded-full bg-beige/60 border-rosy/30 text-xs font-semibold text-forest py-2 px-3.5 focus:ring-peony focus:border-peony">
                        <option value="">Semua Tingkat</option>
                        <option value="Mudah" ${selectedKesulitan == 'Mudah' ? 'selected' : ''}>Mudah / Sangat Mudah</option>
                        <option value="Sedang" ${selectedKesulitan == 'Sedang' ? 'selected' : ''}>Sedang</option>
                        <option value="Sulit" ${selectedKesulitan == 'Sulit' ? 'selected' : ''}>Sulit</option>
                    </select>
                </div>

                <div>
                    <label class="block text-[10px] font-bold uppercase tracking-wider text-forest/60 mb-1">Urutkan</label>
                    <select name="sort" onchange="this.form.submit()" class="w-full rounded-full bg-beige/60 border-rosy/30 text-xs font-semibold text-forest py-2 px-3.5 focus:ring-peony focus:border-peony">
                        <option value="category" ${selectedSort == 'category' ? 'selected' : ''}>Kelompok &amp; Nama</option>
                        <option value="name_asc" ${selectedSort == 'name_asc' ? 'selected' : ''}>Nama Lokal (A - Z)</option>
                        <option value="name_desc" ${selectedSort == 'name_desc' ? 'selected' : ''}>Nama Lokal (Z - A)</option>
                        <option value="scientific" ${selectedSort == 'scientific' ? 'selected' : ''}>Nama Ilmiah (A - Z)</option>
                    </select>
                </div>

                <div class="flex flex-col justify-end h-full pt-3 lg:pt-0">
                    <a href="${pageContext.request.contextPath}/plants"
                       class="w-full py-2 px-4 rounded-full border border-rosy/40 bg-petal/40 hover:bg-peony hover:text-dew text-forest text-xs font-bold flex items-center justify-center gap-1 transition-all">
                        <span class="material-symbols-outlined text-sm">restart_alt</span>
                        <span>Reset Filter</span>
                    </a>
                </div>
            </div>
        </form>

        <!-- Result Count Summary Bar -->
        <div class="flex flex-wrap items-center justify-between gap-2 mt-4 px-2 text-xs text-forest/75 font-medium">
            <div>
                Menampilkan <strong class="text-peony font-extrabold">${fn:length(plants)}</strong> dari <strong class="text-forest font-bold">${totalAllPlants} Spesimen</strong> dalam ontologi
                <c:if test="${not empty selectedCategory}">
                    • Kategori: <span class="badge-petal px-2.5 py-0.5 rounded-full font-bold"><c:out value="${selectedCategory}"/></span>
                </c:if>
                <c:if test="${not empty keyword}">
                    • Pencarian: <span class="badge-moss px-2.5 py-0.5 rounded-full font-bold">"<c:out value="${keyword}"/>"</span>
                </c:if>
            </div>
            <div>Sumber: <code class="text-[11px] bg-white/70 px-2 py-0.5 rounded-full">Knowledge_Tanaman_Hias_Diperluas.owl</code></div>
        </div>
    </section>

    <!-- Plant Cards Grid (Matches Reference Right Image) -->
    <main class="max-w-7xl mx-auto px-5 md:px-10 pb-16">
        <c:choose>
            <c:when test="${not empty plants}">
                <div id="catalogContainer" class="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 xl:grid-cols-4 gap-6">
                    <c:forEach var="plant" items="${plants}">
                        <div class="plant-card glass-vitrine-light rounded-[2rem] p-3.5 flex flex-col justify-between">
                            <a href="${pageContext.request.contextPath}/plant?id=${plant.id}"
                               class="plant-card-img relative aspect-[4/3] rounded-[1.5rem] overflow-hidden bg-forest/10 mb-3.5 block group">
                                <img src="${pageContext.request.contextPath}/${plant.image}"
                                     alt="<c:out value='${plant.namaLokal}'/>"
                                     loading="lazy"
                                     onerror="this.onerror=null;this.src='${pageContext.request.contextPath}/images/Anggrek/AnggrekPhalaenopsis.jpg';"
                                     class="w-full h-full object-cover group-hover:scale-105 transition-transform duration-500"/>
                                <div class="absolute inset-0 bg-gradient-to-t from-black/45 via-transparent to-transparent"></div>

                                <!-- Top Left Category Pill -->
                                <span class="absolute top-2.5 left-2.5 bg-white/90 backdrop-blur-md text-forest text-[10px] font-extrabold px-3 py-1 rounded-full shadow-sm flex items-center gap-1">
                                    <span class="w-1.5 h-1.5 rounded-full bg-moss"></span>
                                    <c:out value="${plant.kelompok}"/>
                                </span>

                                <!-- Top Right Bookmark Icon -->
                                <span class="absolute top-2.5 right-2.5 w-7 h-7 rounded-full bg-white/85 backdrop-blur-md text-peony flex items-center justify-center shadow-sm">
                                    <span class="material-symbols-outlined text-xs">favorite</span>
                                </span>
                            </a>

                            <div class="px-1.5 flex-1 flex flex-col justify-between">
                                <div>
                                    <a href="${pageContext.request.contextPath}/plant?id=${plant.id}" class="hover:text-peony transition-colors">
                                        <h3 class="font-bold text-base text-forest leading-snug">
                                            <c:out value="${plant.namaLokal}"/>
                                        </h3>
                                    </a>
                                    <p class="text-[11px] italic text-forest/60 mb-2">
                                        <c:out value="${plant.namaIlmiah}"/>
                                    </p>
                                    <p class="text-xs text-forest/75 line-clamp-2 mb-3.5 leading-relaxed">
                                        <c:out value="${plant.deskripsi}"/>
                                    </p>

                                    <!-- Warm Beige Micro-Spec Pod (Sunlight & Watering) -->
                                    <div class="spec-pod-beige rounded-2xl p-2.5 grid grid-cols-2 gap-2 text-[10px] mb-3.5">
                                        <div class="flex items-center gap-1.5 text-forest font-semibold truncate" title="${plant.pencahayaan}">
                                            <span class="material-symbols-outlined text-sm text-moss">wb_sunny</span>
                                            <span class="truncate"><c:out value="${plant.pencahayaan}"/></span>
                                        </div>
                                        <div class="flex items-center gap-1.5 text-forest font-semibold truncate" title="${plant.penyiraman}">
                                            <span class="material-symbols-outlined text-sm text-midnight">water_drop</span>
                                            <span class="truncate"><c:out value="${plant.penyiraman}"/></span>
                                        </div>
                                    </div>
                                </div>

                                <!-- Card Footer: Difficulty Badge + Lihat Detail Pill -->
                                <div class="pt-2 border-t border-rosy/20 flex items-center justify-between gap-2">
                                    <span class="text-[11px] font-bold text-midnight flex items-center gap-1">
                                        <span class="w-1.5 h-1.5 rounded-full bg-peony"></span>
                                        <c:out value="${plant.tingkatKesulitan}"/>
                                    </span>
                                    <div class="flex items-center gap-1.5">
                                        <a href="${pageContext.request.contextPath}/care?id=${plant.id}"
                                           class="w-7 h-7 rounded-full bg-moss/15 hover:bg-moss text-forest hover:text-beige flex items-center justify-center transition-colors"
                                           title="Panduan Perawatan">
                                            <span class="material-symbols-outlined text-xs">spa</span>
                                        </a>
                                        <a href="${pageContext.request.contextPath}/plant?id=${plant.id}"
                                           class="px-3.5 py-1.5 rounded-full bg-beige hover:bg-peony text-forest hover:text-dew border border-rosy/40 text-[11px] font-bold flex items-center gap-1 transition-all">
                                            <span>Lihat Detail</span>
                                            <span class="material-symbols-outlined text-xs">arrow_forward</span>
                                        </a>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </c:forEach>
                </div>
            </c:when>
            <c:otherwise>
                <div class="glass-vitrine-light rounded-[2.25rem] p-12 text-center max-w-xl mx-auto my-8">
                    <div class="w-16 h-16 rounded-full bg-petal text-peony flex items-center justify-center mx-auto mb-4">
                        <span class="material-symbols-outlined text-3xl">search_off</span>
                    </div>
                    <h3 class="text-xl font-bold text-forest mb-2">Tidak Ada Spesimen yang Cocok</h3>
                    <p class="text-xs text-forest/70 mb-6 leading-relaxed">
                        Kombinasi filter atau kata kunci pencarian tidak ditemukan dalam ontologi. Silakan ubah kriteria filter atau tekan tombol Reset.
                    </p>
                    <a href="${pageContext.request.contextPath}/plants"
                       class="inline-flex items-center gap-2 btn-peony px-6 py-3 rounded-full text-xs font-bold">
                        <span class="material-symbols-outlined text-sm">restart_alt</span>
                        <span>Reset Semua Filter</span>
                    </a>
                </div>
            </c:otherwise>
        </c:choose>

        <!-- Bottom Sanctuary CTA Banner (Matches Reference Right Image) -->
        <div class="sanctuary-hero-bg rounded-[2rem] p-7 md:p-9 text-beige mt-12 flex flex-col md:flex-row items-center justify-between gap-6 shadow-xl border border-petal/30">
            <div class="flex items-start gap-4">
                <div class="w-12 h-12 rounded-2xl bg-white/10 border border-petal/30 flex items-center justify-center text-peony shrink-0">
                    <span class="material-symbols-outlined">psychology_alt</span>
                </div>
                <div>
                    <span class="text-[10px] font-bold uppercase tracking-widest text-moss block mb-1">Pencarian Semantik &amp; Diagnosis</span>
                    <h3 class="text-xl font-bold text-beige mb-1">Ingin mencari dengan kalimat natural atau mendiagnosis gejala?</h3>
                    <p class="text-xs text-beige/75 max-w-xl">
                        Gunakan mesin pencari semantik berbasis SPARQL kami atau periksa kesehatan daun, batang, dan akar tanaman Anda di Klinik Diagnosis FloraSense.
                    </p>
                </div>
            </div>
            <div class="flex flex-wrap gap-3 shrink-0">
                <a href="${pageContext.request.contextPath}/search" class="btn-peony px-5 py-3 rounded-full text-xs font-bold">
                    Pencarian Semantik
                </a>
                <a href="${pageContext.request.contextPath}/diagnosis" class="btn-glass-secondary px-5 py-3 rounded-full text-xs font-bold">
                    Diagnosis Gejala
                </a>
            </div>
        </div>
    </main>

    <!-- Deep Forest Sanctuary Footer -->
    <footer class="sanctuary-hero-bg text-beige border-t border-petal/20">
        <div class="max-w-7xl mx-auto px-5 md:px-10 py-12 flex flex-col sm:flex-row justify-between items-center gap-4 text-xs text-beige/70">
            <div class="flex items-center gap-2">
                <span class="material-symbols-outlined text-peony text-base">spa</span>
                <strong class="text-beige">FloraSense.</strong>
                <span>© 2026 Botanical Glass Sanctuary • Semantic Web OWL</span>
            </div>
            <div class="flex flex-wrap gap-5">
                <a class="hover:text-peony" href="${pageContext.request.contextPath}/home">Beranda</a>
                <a class="hover:text-peony" href="${pageContext.request.contextPath}/plants">Eksplorasi</a>
                <a class="hover:text-peony" href="${pageContext.request.contextPath}/search">Pencarian</a>
                <a class="hover:text-peony" href="${pageContext.request.contextPath}/care">Perawatan</a>
                <a class="hover:text-peony" href="${pageContext.request.contextPath}/diagnosis">Diagnosis</a>
                <a class="hover:text-peony" href="${pageContext.request.contextPath}/about">Tentang</a>
            </div>
        </div>
    </footer>

    <script src="${pageContext.request.contextPath}/assets/js/main.js"></script>
    <script src="${pageContext.request.contextPath}/assets/js/explore.js"></script>
</body>
</html>
