<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<!DOCTYPE html>
<html lang="id">
<head>
    <meta charset="utf-8"/>
    <meta content="width=device-width, initial-scale=1.0" name="viewport"/>
    <title>Pencarian Semantik — FloraSense Botanical Glass Sanctuary</title>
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
<body class="sanctuary-light-bg text-forest antialiased min-h-screen flex flex-col selection:bg-peony selection:text-dew">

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
                   class="px-4 py-2 rounded-full text-xs font-bold bg-moss/30 text-beige border border-moss/50 flex items-center gap-1.5 shadow-sm">
                    <span class="w-1.5 h-1.5 rounded-full bg-peony"></span>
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
                <a href="${pageContext.request.contextPath}/plants"
                   class="hidden sm:inline-flex items-center gap-1.5 btn-peony px-5 py-2.5 rounded-full text-xs font-bold">
                    <span class="material-symbols-outlined text-sm">grid_view</span>
                    <span>Katalog Lengkap</span>
                </a>
                <button type="button" id="mobileMenuBtn" class="lg:hidden p-2.5 rounded-full bg-white/10 text-beige border border-petal/30">
                    <span class="material-symbols-outlined">menu</span>
                </button>
            </div>
        </div>

        <div id="mobileMenu" class="hidden lg:hidden px-6 pb-5 pt-2 space-y-2 bg-forest-deep/95 backdrop-blur-xl border-t border-petal/20">
            <a class="block py-2.5 px-4 rounded-full text-beige/80 hover:bg-white/10 text-sm" href="${pageContext.request.contextPath}/home">Beranda</a>
            <a class="block py-2.5 px-4 rounded-full text-beige/80 hover:bg-white/10 text-sm" href="${pageContext.request.contextPath}/plants">Eksplorasi Tanaman</a>
            <a class="block py-2.5 px-4 rounded-full bg-moss/30 text-beige font-bold text-sm" href="${pageContext.request.contextPath}/search">Pencarian Semantik</a>
            <a class="block py-2.5 px-4 rounded-full text-beige/80 hover:bg-white/10 text-sm" href="${pageContext.request.contextPath}/care">Panduan Perawatan</a>
            <a class="block py-2.5 px-4 rounded-full text-beige/80 hover:bg-white/10 text-sm" href="${pageContext.request.contextPath}/diagnosis">Diagnosis Tanaman</a>
            <a class="block py-2.5 px-4 rounded-full text-beige/80 hover:bg-white/10 text-sm" href="${pageContext.request.contextPath}/about">Tentang Kami</a>
        </div>
    </nav>

    <!-- Hero Search Banner -->
    <section class="sanctuary-hero-bg text-beige py-12 px-5 md:px-10">
        <div class="max-w-5xl mx-auto text-center">
            <div class="inline-flex items-center gap-2 px-4 py-1.5 rounded-full glass-panel-dark mb-4">
                <span class="material-symbols-outlined text-peony text-sm">psychology_alt</span>
                <span class="text-[11px] font-bold uppercase tracking-widest text-petal">
                    Mesin Pencarian Semantik • SPARQL &amp; Kamus Sinonim Ontologi OWL
                </span>
            </div>
            <h1 class="text-3xl md:text-5xl font-extrabold text-beige tracking-tight mb-3">
                Pencarian Pengetahuan <span class="text-peony">FloraSense</span>
            </h1>
            <p class="text-beige/80 text-sm md:text-base max-w-2xl mx-auto mb-7">
                Cari apa saja: nama lokal, nama ilmiah, sinonim (<code class="text-petal text-xs">:altLabel</code>), warna bunga, kebutuhan cahaya, penyiraman, aroma, media tanam, pupuk, cara budidaya, hingga gejala hama &amp; penyakit.
            </p>

            <!-- Frosted Search Capsule -->
            <form action="${pageContext.request.contextPath}/search" method="get" class="max-w-3xl mx-auto mb-6">
                <div class="search-capsule-glass rounded-full p-2 flex flex-col sm:flex-row items-stretch sm:items-center gap-2">
                    <div class="flex items-center flex-1 pl-4">
                        <span class="material-symbols-outlined text-moss mr-2.5">search</span>
                        <input name="q" value="<c:out value='${query}'/>"
                               class="w-full border-none focus:ring-0 text-forest placeholder:text-forest/50 text-sm font-medium py-2.5 bg-transparent"
                               placeholder="Ketik kueri semantik: misal 'Anggrek yang memiliki warna ungu' atau 'gelombang cinta'..."
                               type="text"/>
                    </div>
                    <div class="flex items-center gap-2 px-2 sm:px-0">
                        <button type="submit" class="btn-peony px-7 py-3 rounded-full text-xs font-bold flex items-center justify-center gap-2 flex-1 sm:flex-initial">
                            <span class="material-symbols-outlined text-sm">manage_search</span>
                            <span>Telusuri Ontologi</span>
                        </button>
                        <c:if test="${not empty query}">
                            <a href="${pageContext.request.contextPath}/search"
                               class="w-10 h-10 rounded-full bg-petal/60 hover:bg-peony text-forest hover:text-dew flex items-center justify-center transition-colors"
                               title="Reset Pencarian">
                                <span class="material-symbols-outlined text-sm">close</span>
                            </a>
                        </c:if>
                    </div>
                </div>
            </form>

            <!-- Tested Semantic Query Chips -->
            <div class="max-w-4xl mx-auto">
                <span class="text-[11px] font-bold uppercase tracking-wider text-petal/75 block mb-2.5">
                    Klik Kueri Uji Semantik Ontologi:
                </span>
                <div class="flex flex-wrap justify-center gap-2">
                    <c:forEach var="exampleQuery" items="${exampleQueries}">
                        <a href="${pageContext.request.contextPath}/search?q=${exampleQuery}"
                           class="text-xs px-4 py-1.5 rounded-full transition-all border ${query == exampleQuery ? 'btn-peony border-dew font-bold' : 'bg-white/10 hover:bg-peony hover:text-dew text-beige border-petal/30 backdrop-blur-md'}">
                            <c:out value="${exampleQuery}"/>
                        </a>
                    </c:forEach>
                </div>
            </div>
        </div>
    </section>

    <main class="flex-grow max-w-7xl w-full mx-auto px-5 md:px-10 py-10">
        <!-- Result Status Bar -->
        <div class="glass-vitrine-light rounded-full px-6 py-3.5 mb-8 flex flex-wrap items-center justify-between gap-4">
            <div class="text-xs md:text-sm text-forest font-medium">
                <c:choose>
                    <c:when test="${not empty query}">
                        Hasil pencarian semantik untuk <strong class="text-peony font-extrabold">"<c:out value="${query}"/>"</strong>:
                        ditemukan <strong class="text-forest font-extrabold">${fn:length(results)} Spesimen</strong> yang relevan dalam ontologi.
                    </c:when>
                    <c:otherwise>
                        Menampilkan seluruh <strong class="text-forest font-extrabold">${fn:length(results)} Spesimen</strong> tanaman hias dalam ontologi.
                    </c:otherwise>
                </c:choose>
            </div>
            <a href="${pageContext.request.contextPath}/plants" class="text-xs font-bold text-midnight hover:text-peony flex items-center gap-1">
                <span>Filter Multi-Atribut di Eksplorasi</span>
                <span class="material-symbols-outlined text-sm">arrow_forward</span>
            </a>
        </div>

        <!-- Results Grid -->
        <c:choose>
            <c:when test="${not empty results}">
                <div class="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 gap-7">
                    <c:forEach var="plant" items="${results}">
                        <div class="glass-vitrine-light rounded-[2rem] p-3.5 flex flex-col justify-between">
                            <div>
                                <a href="${pageContext.request.contextPath}/plant?id=${plant.id}"
                                   class="relative aspect-[4/3] rounded-[1.5rem] overflow-hidden bg-forest/10 mb-4 block group">
                                    <img class="w-full h-full object-cover group-hover:scale-105 transition-transform duration-500"
                                         src="${pageContext.request.contextPath}/${plant.image}"
                                         alt="<c:out value='${plant.namaLokal}'/>"
                                         loading="lazy"
                                         onerror="this.onerror=null;this.src='${pageContext.request.contextPath}/images/Anggrek/AnggrekPhalaenopsis.jpg';"/>
                                    <div class="absolute inset-0 bg-gradient-to-t from-black/50 via-transparent to-transparent"></div>
                                    <div class="absolute top-3 left-3 flex gap-1.5">
                                        <span class="badge-peony text-[10px] font-bold px-3 py-1 rounded-full">
                                            ✦ <c:out value="${plant.kelompok}"/>
                                        </span>
                                        <span class="bg-white/90 backdrop-blur-md text-forest text-[10px] font-bold px-3 py-1 rounded-full">
                                            <c:out value="${plant.kategori}"/>
                                        </span>
                                    </div>
                                </a>

                                <div class="px-2">
                                    <a href="${pageContext.request.contextPath}/plant?id=${plant.id}" class="hover:text-peony transition-colors">
                                        <h3 class="text-lg font-bold text-forest leading-tight mb-0.5">
                                            <c:out value="${plant.namaLokal}"/>
                                        </h3>
                                    </a>
                                    <p class="text-xs italic text-forest/60 mb-2.5">
                                        <c:out value="${plant.namaIlmiah}"/> • Famili <c:out value="${plant.keluargaTanaman}"/>
                                    </p>
                                    <p class="text-xs text-forest/75 mb-3.5 line-clamp-2 leading-relaxed">
                                        <c:out value="${plant.deskripsi}"/>
                                    </p>

                                    <!-- Semantic Attributes Summary Pod -->
                                    <div class="spec-pod-beige rounded-2xl p-3 space-y-1.5 text-[11px] text-forest mb-4">
                                        <div class="flex items-center gap-1.5">
                                            <span class="material-symbols-outlined text-xs text-peony">palette</span>
                                            <span class="truncate"><strong>Warna:</strong> <c:out value="${plant.warna}"/></span>
                                        </div>
                                        <div class="flex items-center gap-1.5">
                                            <span class="material-symbols-outlined text-xs text-moss">air</span>
                                            <span class="truncate"><strong>Aroma:</strong> <c:out value="${plant.aroma}"/> • <strong>Tinggi:</strong> <c:out value="${plant.tinggi}"/></span>
                                        </div>
                                        <div class="flex items-center gap-1.5">
                                            <span class="material-symbols-outlined text-xs text-moss">wb_sunny</span>
                                            <span class="truncate"><strong>Cahaya:</strong> <c:out value="${plant.pencahayaan}"/></span>
                                        </div>
                                        <div class="flex items-center gap-1.5">
                                            <span class="material-symbols-outlined text-xs text-midnight">water_drop</span>
                                            <span class="truncate"><strong>Air:</strong> <c:out value="${plant.penyiraman}"/></span>
                                        </div>
                                        <div class="flex items-center gap-1.5">
                                            <span class="material-symbols-outlined text-xs text-peony">bug_report</span>
                                            <span class="truncate"><strong>Hama:</strong> <c:out value="${plant.hamaRingkas}"/></span>
                                        </div>
                                    </div>
                                </div>
                            </div>

                            <div class="px-2 pb-1 flex gap-2">
                                <a href="${pageContext.request.contextPath}/plant?id=${plant.id}"
                                   class="flex-1 btn-peony py-2.5 px-4 rounded-full text-xs font-bold flex items-center justify-center gap-1.5">
                                    <span>Lihat Detail Ontologi</span>
                                    <span class="material-symbols-outlined text-sm">arrow_forward</span>
                                </a>
                                <a href="${pageContext.request.contextPath}/care?id=${plant.id}"
                                   class="w-9 h-9 rounded-full bg-moss/15 hover:bg-moss text-forest hover:text-beige flex items-center justify-center transition-colors"
                                   title="Panduan Perawatan">
                                    <span class="material-symbols-outlined text-sm">water_drop</span>
                                </a>
                            </div>
                        </div>
                    </c:forEach>
                </div>
            </c:when>
            <c:otherwise>
                <div class="glass-vitrine-light rounded-[2.25rem] p-12 text-center max-w-2xl mx-auto my-8">
                    <div class="w-16 h-16 rounded-full bg-petal text-peony flex items-center justify-center mx-auto mb-4">
                        <span class="material-symbols-outlined text-3xl">manage_search</span>
                    </div>
                    <h3 class="text-2xl font-bold text-forest mb-2">Tidak Ditemukan Hasil untuk "<c:out value="${query}"/>"</h3>
                    <p class="text-xs text-forest/75 mb-6 leading-relaxed">
                        Tidak ada individual tanaman dalam ontologi <code class="text-xs">Knowledge_Tanaman_Hias_Diperluas.owl</code> yang memenuhi seluruh kriteria tersebut. Coba gunakan kata kunci nama tanaman, sinonim, warna bunga (putih, merah, ungu, kuning, pink), kebutuhan air/cahaya, atau pilih salah satu kueri contoh di atas.
                    </p>
                    <div class="flex flex-wrap justify-center gap-3">
                        <a href="${pageContext.request.contextPath}/search" class="btn-peony px-6 py-3 rounded-full text-xs font-bold">
                            Tampilkan Semua Tanaman
                        </a>
                        <a href="${pageContext.request.contextPath}/plants" class="btn-forest px-6 py-3 rounded-full text-xs font-bold">
                            Buka Katalog Eksplorasi
                        </a>
                    </div>
                </div>
            </c:otherwise>
        </c:choose>
    </main>

    <!-- Deep Forest Sanctuary Footer -->
    <footer class="sanctuary-hero-bg text-beige border-t border-petal/20 mt-12">
        <div class="max-w-7xl mx-auto px-5 md:px-10 py-10 flex flex-col sm:flex-row justify-between items-center gap-4 text-xs text-beige/70">
            <p>© 2026 FloraSense Botanical Glass Sanctuary • Pencarian berbasis ontologi OWL &amp; Apache Jena SPARQL.</p>
            <div class="flex gap-5">
                <a class="hover:text-peony" href="${pageContext.request.contextPath}/home">Beranda</a>
                <a class="hover:text-peony" href="${pageContext.request.contextPath}/plants">Eksplorasi</a>
                <a class="hover:text-peony" href="${pageContext.request.contextPath}/care">Perawatan</a>
                <a class="hover:text-peony" href="${pageContext.request.contextPath}/diagnosis">Diagnosis</a>
                <a class="hover:text-peony" href="${pageContext.request.contextPath}/about">Tentang</a>
            </div>
        </div>
    </footer>

    <script src="${pageContext.request.contextPath}/assets/js/main.js"></script>
</body>
</html>
