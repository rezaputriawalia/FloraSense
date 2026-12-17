<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<!DOCTYPE html>
<html lang="id">
<head>
    <meta charset="utf-8"/>
    <meta content="width=device-width, initial-scale=1.0" name="viewport"/>
    <title><c:out value="${not empty plant ? plant.namaLokal : 'Detail Spesimen'}"/> — FloraSense Botanical Glass Sanctuary</title>
    <script src="https://cdn.tailwindcss.com?plugins=forms,container-queries"></script>
    <link href="https://fonts.googleapis.com/css2?family=Plus+Jakarta+Sans:ital,wght@0,400;0,500;0,600;0,700;0,800;1,400&display=swap" rel="stylesheet"/>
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
                <a href="${pageContext.request.contextPath}/plants"
                   class="inline-flex items-center gap-1.5 btn-glass-secondary px-4 py-2 rounded-full text-xs font-bold">
                    <span class="material-symbols-outlined text-sm">arrow_back</span>
                    <span>Kembali ke Katalog</span>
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

    <main class="max-w-7xl mx-auto px-5 md:px-10 py-8">
        <c:choose>
            <c:when test="${not empty plant}">
                <!-- Breadcrumb -->
                <nav class="flex flex-wrap items-center gap-2 text-xs text-forest/65 font-medium mb-6">
                    <a class="hover:text-peony flex items-center gap-1" href="${pageContext.request.contextPath}/home">
                        <span class="material-symbols-outlined text-sm">home</span> Beranda
                    </a>
                    <span>›</span>
                    <a class="hover:text-peony" href="${pageContext.request.contextPath}/plants">Katalog Tanaman</a>
                    <span>›</span>
                    <a class="hover:text-peony" href="${pageContext.request.contextPath}/plants?category=${plant.kelompok}"><c:out value="${plant.kelompok}"/></a>
                    <span>›</span>
                    <span class="text-forest font-bold"><c:out value="${plant.namaLokal}"/></span>
                </nav>

                <!-- Hero Specimen Vitrine Card -->
                <section class="grid grid-cols-1 lg:grid-cols-12 gap-8 mb-14 items-start">
                    <!-- Left 5 Cols: Greenhouse Photo Frame + OWL URI Card -->
                    <div class="lg:col-span-5 space-y-5">
                        <div class="glass-vitrine-light rounded-[2.25rem] p-3.5">
                            <div class="relative rounded-[1.75rem] overflow-hidden aspect-[4/4] bg-forest/10">
                                <img src="${pageContext.request.contextPath}/${plant.image}"
                                     alt="<c:out value='${plant.namaLokal}'/>"
                                     onerror="this.onerror=null;this.src='${pageContext.request.contextPath}/images/Anggrek/AnggrekPhalaenopsis.jpg';"
                                     class="w-full h-full object-cover"/>
                                <div class="absolute inset-0 bg-gradient-to-t from-black/50 via-transparent to-transparent"></div>
                                <div class="absolute top-4 left-4 flex flex-wrap gap-2">
                                    <span class="badge-peony text-xs font-bold px-3.5 py-1.5 rounded-full">
                                        ✦ <c:out value="${plant.kelompok}"/>
                                    </span>
                                    <span class="bg-white/90 backdrop-blur-md text-forest text-xs font-bold px-3.5 py-1.5 rounded-full">
                                        <c:out value="${plant.kategori}"/>
                                    </span>
                                </div>
                            </div>
                        </div>

                        <!-- OWL Semantic Metadata Pod -->
                        <div class="sanctuary-hero-bg rounded-[1.75rem] p-5 text-beige border border-petal/30 shadow-lg text-xs space-y-2">
                            <div class="flex items-center justify-between">
                                <span class="font-bold text-petal flex items-center gap-1.5">
                                    <span class="material-symbols-outlined text-sm text-peony">hub</span>
                                    Identitas Individual Ontologi OWL
                                </span>
                                <span class="px-2.5 py-0.5 rounded-full bg-white/10 text-moss font-mono text-[10px] font-bold">owl:NamedIndividual</span>
                            </div>
                            <p class="font-mono text-[11px] text-beige/80 break-all">
                                <strong class="text-petal">URI:</strong> :${plant.id}
                            </p>
                            <p class="text-[11px] text-beige/80">
                                <strong class="text-petal">Hierarki Kelas:</strong>
                                <code class="bg-white/10 px-2 py-0.5 rounded-full">:${plant.subKelas}</code> →
                                <code class="bg-white/10 px-2 py-0.5 rounded-full">:JenisTanamanHias</code>
                            </p>
                            <p class="text-[11px] text-beige/80 leading-relaxed">
                                <strong class="text-petal">Sinonim (:altLabel / :prefLabel):</strong> <c:out value="${plant.sinonim}"/>
                            </p>
                        </div>
                    </div>

                    <!-- Right 7 Cols: Botanical Profile, Specs & Action Triggers -->
                    <div class="lg:col-span-7 space-y-5">
                        <div class="glass-vitrine-light rounded-[2.25rem] p-7 md:p-8">
                            <div class="flex flex-wrap items-center gap-2 mb-3">
                                <span class="badge-petal px-3.5 py-1 rounded-full text-xs font-bold uppercase tracking-wider">
                                    Famili: <c:out value="${plant.keluargaTanaman}"/>
                                </span>
                                <span class="badge-moss px-3.5 py-1 rounded-full text-xs font-bold">
                                    Perawatan: <c:out value="${plant.tingkatKesulitan}"/>
                                </span>
                            </div>

                            <h1 class="text-3xl md:text-5xl font-extrabold text-forest tracking-tight leading-tight mb-1">
                                <c:out value="${plant.namaLokal}"/>
                            </h1>
                            <p class="text-lg italic font-semibold text-rosy mb-5">
                                <c:out value="${plant.namaIlmiah}"/>
                            </p>

                            <div class="spec-pod-beige rounded-2xl p-4 mb-6">
                                <span class="text-[10px] font-extrabold uppercase tracking-widest text-midnight block mb-1">
                                    Deskripsi Botani (:Dekripsi)
                                </span>
                                <p class="text-sm text-forest leading-relaxed font-medium">
                                    <c:out value="${plant.deskripsi}"/>
                                </p>
                            </div>

                            <!-- 4 Core Data Properties Pods -->
                            <div class="grid grid-cols-1 sm:grid-cols-2 gap-3.5 mb-6">
                                <div class="p-4 rounded-2xl bg-white/80 border border-rosy/25">
                                    <div class="flex items-center gap-2 text-peony text-[11px] font-extrabold uppercase tracking-wider mb-1">
                                        <span class="material-symbols-outlined text-base">palette</span>
                                        Warna Bunga / Daun (:Warna)
                                    </div>
                                    <p class="text-sm font-bold text-forest"><c:out value="${plant.warna}"/></p>
                                </div>

                                <div class="p-4 rounded-2xl bg-white/80 border border-rosy/25">
                                    <div class="flex items-center gap-2 text-moss text-[11px] font-extrabold uppercase tracking-wider mb-1">
                                        <span class="material-symbols-outlined text-base">straighten</span>
                                        Tinggi &amp; Aroma (:Tinggi, :Aroma)
                                    </div>
                                    <p class="text-sm font-bold text-forest"><c:out value="${plant.tinggi}"/> • <c:out value="${plant.aroma}"/></p>
                                </div>

                                <div class="p-4 rounded-2xl bg-white/80 border border-rosy/25">
                                    <div class="flex items-center gap-2 text-midnight text-[11px] font-extrabold uppercase tracking-wider mb-1">
                                        <span class="material-symbols-outlined text-base">eco</span>
                                        Morfologi Daun (:BentukDaun)
                                    </div>
                                    <p class="text-sm font-bold text-forest"><c:out value="${plant.bentukDaun}"/></p>
                                </div>

                                <div class="p-4 rounded-2xl bg-white/80 border border-rosy/25">
                                    <div class="flex items-center gap-2 text-rosy text-[11px] font-extrabold uppercase tracking-wider mb-1">
                                        <span class="material-symbols-outlined text-base">schedule</span>
                                        Umur Berbunga (:UmurBerbunga)
                                    </div>
                                    <p class="text-sm font-bold text-forest"><c:out value="${plant.umurBerbunga}"/></p>
                                </div>
                            </div>

                            <!-- 8 Object Properties Care & Environment Grid -->
                            <div class="rounded-2xl bg-forest/5 border border-moss/25 p-5 mb-6">
                                <h2 class="text-xs font-extrabold uppercase tracking-widest text-forest flex items-center gap-2 mb-4">
                                    <span class="material-symbols-outlined text-peony text-base">wb_twilight</span>
                                    Parameter Lingkungan &amp; Perawatan (Object Properties OWL)
                                </h2>
                                <div class="grid grid-cols-1 md:grid-cols-2 gap-4 text-xs">
                                    <div class="flex items-start gap-2.5">
                                        <span class="material-symbols-outlined text-moss text-base mt-0.5">wb_sunny</span>
                                        <div>
                                            <span class="text-[10px] font-bold uppercase text-forest/60 block">Pencahayaan (:memerlukanPencahayaan)</span>
                                            <strong class="text-forest"><c:out value="${plant.pencahayaan}"/></strong>
                                        </div>
                                    </div>
                                    <div class="flex items-start gap-2.5">
                                        <span class="material-symbols-outlined text-midnight text-base mt-0.5">water_drop</span>
                                        <div>
                                            <span class="text-[10px] font-bold uppercase text-forest/60 block">Penyiraman (:memerlukanPenyiraman)</span>
                                            <strong class="text-forest"><c:out value="${plant.penyiraman}"/></strong>
                                        </div>
                                    </div>
                                    <div class="flex items-start gap-2.5">
                                        <span class="material-symbols-outlined text-peony text-base mt-0.5">thermostat</span>
                                        <div>
                                            <span class="text-[10px] font-bold uppercase text-forest/60 block">Suhu Ideal (:memerlukanSuhu)</span>
                                            <strong class="text-forest"><c:out value="${plant.suhu}"/></strong>
                                        </div>
                                    </div>
                                    <div class="flex items-start gap-2.5">
                                        <span class="material-symbols-outlined text-midnight text-base mt-0.5">humidity_percentage</span>
                                        <div>
                                            <span class="text-[10px] font-bold uppercase text-forest/60 block">Kelembapan (:memerlukanKelembapan)</span>
                                            <strong class="text-forest"><c:out value="${plant.kelembapan}"/></strong>
                                        </div>
                                    </div>
                                    <div class="flex items-start gap-2.5">
                                        <span class="material-symbols-outlined text-moss text-base mt-0.5">potted_plant</span>
                                        <div>
                                            <span class="text-[10px] font-bold uppercase text-forest/60 block">Media Tanam (:menggunakanMediaTanam)</span>
                                            <strong class="text-forest"><c:out value="${plant.mediaTanam}"/></strong>
                                        </div>
                                    </div>
                                    <div class="flex items-start gap-2.5">
                                        <span class="material-symbols-outlined text-peony text-base mt-0.5">science</span>
                                        <div>
                                            <span class="text-[10px] font-bold uppercase text-forest/60 block">Pemupukan (:memerlukanPemupukan)</span>
                                            <strong class="text-forest"><c:out value="${plant.pemupukan}"/></strong>
                                        </div>
                                    </div>
                                    <div class="flex items-start gap-2.5">
                                        <span class="material-symbols-outlined text-moss text-base mt-0.5">compost</span>
                                        <div>
                                            <span class="text-[10px] font-bold uppercase text-forest/60 block">Budidaya (:menggunakanMetodeBudidaya)</span>
                                            <strong class="text-forest"><c:out value="${plant.metodeBudidaya}"/></strong>
                                        </div>
                                    </div>
                                    <div class="flex items-start gap-2.5">
                                        <span class="material-symbols-outlined text-midnight text-base mt-0.5">landscape</span>
                                        <div>
                                            <span class="text-[10px] font-bold uppercase text-forest/60 block">Habitat Dataran (:tumbuhPadaDataran)</span>
                                            <strong class="text-forest"><c:out value="${plant.dataran}"/></strong>
                                        </div>
                                    </div>
                                </div>
                            </div>

                            <!-- Action Buttons -->
                            <div class="flex flex-wrap gap-3">
                                <a href="${pageContext.request.contextPath}/care?id=${plant.id}"
                                   class="btn-forest px-6 py-3.5 rounded-full text-xs font-bold flex items-center gap-2">
                                    <span class="material-symbols-outlined text-sm text-moss">event_available</span>
                                    <span>Panduan &amp; Checklist Perawatan</span>
                                </a>
                                <a href="${pageContext.request.contextPath}/diagnosis?plant=${plant.id}"
                                   class="btn-peony px-6 py-3.5 rounded-full text-xs font-bold flex items-center gap-2">
                                    <span class="material-symbols-outlined text-sm">health_and_safety</span>
                                    <span>Diagnosis Gejala <c:out value="${plant.namaLokal}"/></span>
                                </a>
                            </div>
                        </div>
                    </div>
                </section>

                <!-- Related Pests & Diseases from Ontology -->
                <section class="mb-14">
                    <div class="mb-6">
                        <span class="text-[11px] font-extrabold uppercase tracking-[0.14em] text-peony">
                            Relasi Ancaman Biologis (:terserangHama &amp; :terkenaPenyakit)
                        </span>
                        <h2 class="text-2xl md:text-3xl font-bold text-forest mt-1">
                            Hama &amp; Penyakit Terkait pada <c:out value="${plant.namaLokal}"/>
                        </h2>
                    </div>

                    <div class="grid grid-cols-1 lg:grid-cols-2 gap-7">
                        <!-- Hama Terkait -->
                        <div class="glass-vitrine-light rounded-[2rem] p-6">
                            <h3 class="text-base font-bold text-forest mb-4 flex items-center gap-2">
                                <span class="w-8 h-8 rounded-full bg-petal text-peony flex items-center justify-center">
                                    <span class="material-symbols-outlined text-base">pest_control</span>
                                </span>
                                <span>Hama Terkait (${fn:length(plant.hamaList)} Individual OWL)</span>
                            </h3>
                            <div class="space-y-3.5">
                                <c:forEach var="pest" items="${plant.hamaList}">
                                    <div class="p-4 rounded-2xl bg-white/85 border border-rosy/25">
                                        <div class="flex flex-wrap justify-between items-center gap-2 mb-1">
                                            <span class="font-bold text-forest text-sm"><c:out value="${pest.name}"/></span>
                                            <span class="badge-petal text-[10px] font-bold px-2.5 py-0.5 rounded-full italic"><c:out value="${pest.species}"/></span>
                                        </div>
                                        <p class="text-xs text-forest/75 mb-1">
                                            <strong>Bagian Diserang:</strong> <c:out value="${pest.attackedPart}"/> •
                                            <strong>Keparahan:</strong> <span class="text-peony font-bold"><c:out value="${pest.severity}"/></span>
                                        </p>
                                        <p class="text-xs text-forest/80 mb-2">
                                            <strong>Gejala (:GejalaHama):</strong> <c:out value="${pest.symptoms}"/>
                                        </p>
                                        <div class="spec-pod-beige px-3.5 py-2.5 rounded-xl text-xs text-forest">
                                            <strong>Pengendalian (:CaraPengendalianHama):</strong> <c:out value="${pest.control}"/>
                                        </div>
                                    </div>
                                </c:forEach>
                            </div>
                        </div>

                        <!-- Penyakit Terkait -->
                        <div class="glass-vitrine-light rounded-[2rem] p-6">
                            <h3 class="text-base font-bold text-forest mb-4 flex items-center gap-2">
                                <span class="w-8 h-8 rounded-full bg-moss/20 text-forest flex items-center justify-center">
                                    <span class="material-symbols-outlined text-base">coronavirus</span>
                                </span>
                                <span>Penyakit Terkait (${fn:length(plant.penyakitList)} Individual OWL)</span>
                            </h3>
                            <div class="space-y-3.5">
                                <c:forEach var="dis" items="${plant.penyakitList}">
                                    <div class="p-4 rounded-2xl bg-white/85 border border-rosy/25">
                                        <div class="flex flex-wrap justify-between items-center gap-2 mb-1">
                                            <span class="font-bold text-forest text-sm"><c:out value="${dis.name}"/></span>
                                            <span class="badge-moss text-[10px] font-bold px-2.5 py-0.5 rounded-full italic">Patogen: <c:out value="${dis.pathogen}"/></span>
                                        </div>
                                        <p class="text-xs text-forest/75 mb-1">
                                            <strong>Bagian Terinfeksi:</strong> <c:out value="${dis.attackedPart}"/> •
                                            <strong>Keparahan:</strong> <span class="text-peony font-bold"><c:out value="${dis.severity}"/></span>
                                        </p>
                                        <p class="text-xs text-forest/80 mb-2">
                                            <strong>Gejala (:GejalaPenyakit):</strong> <c:out value="${dis.symptoms}"/>
                                        </p>
                                        <div class="spec-pod-beige px-3.5 py-2.5 rounded-xl text-xs text-forest">
                                            <strong>Protokol Penanganan:</strong> <c:out value="${dis.control}"/>
                                        </div>
                                    </div>
                                </c:forEach>
                            </div>
                        </div>
                    </div>
                </section>

                <!-- Related Plants Section -->
                <c:if test="${not empty relatedPlants}">
                    <section class="pt-6 border-t border-rosy/25">
                        <div class="flex flex-col sm:flex-row justify-between items-start sm:items-end mb-7 gap-4">
                            <div>
                                <span class="text-[11px] font-extrabold uppercase tracking-[0.14em] text-moss">
                                    Relasi Kelas Ontologi (${plant.kelompok})
                                </span>
                                <h2 class="text-2xl md:text-3xl font-bold text-forest mt-1">
                                    Tanaman Terkait dalam Kelompok <c:out value="${plant.kelompok}"/>
                                </h2>
                            </div>
                            <a href="${pageContext.request.contextPath}/plants?category=${plant.kelompok}"
                               class="text-xs font-bold text-peony hover:underline flex items-center gap-1">
                                <span>Lihat Semua <c:out value="${plant.kelompok}"/></span>
                                <span class="material-symbols-outlined text-sm">arrow_forward</span>
                            </a>
                        </div>

                        <div class="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-6">
                            <c:forEach var="rel" items="${relatedPlants}">
                                <a href="${pageContext.request.contextPath}/plant?id=${rel.id}"
                                   class="glass-vitrine-light rounded-[2rem] p-3.5 flex flex-col justify-between group">
                                    <div>
                                        <div class="relative aspect-[4/3] rounded-[1.5rem] overflow-hidden bg-forest/10 mb-3">
                                            <img src="${pageContext.request.contextPath}/${rel.image}"
                                                 alt="<c:out value='${rel.namaLokal}'/>"
                                                 onerror="this.onerror=null;this.src='${pageContext.request.contextPath}/images/Anggrek/AnggrekPhalaenopsis.jpg';"
                                                 class="w-full h-full object-cover group-hover:scale-105 transition-transform duration-500"/>
                                            <span class="absolute top-2.5 left-2.5 badge-peony text-[10px] font-bold px-2.5 py-0.5 rounded-full">
                                                <c:out value="${rel.kelompok}"/>
                                            </span>
                                        </div>
                                        <div class="px-1.5">
                                            <h3 class="font-bold text-base text-forest group-hover:text-peony transition-colors">
                                                <c:out value="${rel.namaLokal}"/>
                                            </h3>
                                            <p class="text-[11px] italic text-forest/60 mb-2"><c:out value="${rel.namaIlmiah}"/></p>
                                            <p class="text-xs text-forest/75 line-clamp-2"><c:out value="${rel.deskripsi}"/></p>
                                        </div>
                                    </div>
                                    <div class="mt-3 pt-2.5 px-1.5 border-t border-rosy/20 flex items-center justify-between text-xs font-bold text-peony">
                                        <span>Buka Spesimen</span>
                                        <span class="material-symbols-outlined text-sm group-hover:translate-x-1 transition-transform">arrow_forward</span>
                                    </div>
                                </a>
                            </c:forEach>
                        </div>
                    </section>
                </c:if>
            </c:when>
            <c:otherwise>
                <div class="glass-vitrine-light rounded-[2.25rem] p-12 text-center max-w-xl mx-auto my-12">
                    <div class="w-16 h-16 rounded-full bg-petal text-peony flex items-center justify-center mx-auto mb-4">
                        <span class="material-symbols-outlined text-3xl">error_outline</span>
                    </div>
                    <h1 class="text-2xl font-bold text-forest mb-2">Individual Tanaman Tidak Ditemukan</h1>
                    <p class="text-xs text-forest/70 mb-6">
                        ID tanaman yang diminta tidak terdaftar dalam ontologi <code class="text-xs">Knowledge_Tanaman_Hias_Diperluas.owl</code>.
                    </p>
                    <a href="${pageContext.request.contextPath}/plants" class="inline-flex items-center gap-2 btn-peony px-6 py-3 rounded-full text-xs font-bold">
                        <span class="material-symbols-outlined text-sm">arrow_back</span>
                        <span>Kembali ke Katalog Tanaman</span>
                    </a>
                </div>
            </c:otherwise>
        </c:choose>
    </main>

    <!-- Deep Forest Sanctuary Footer -->
    <footer class="sanctuary-hero-bg text-beige border-t border-petal/20 mt-12">
        <div class="max-w-7xl mx-auto px-5 md:px-10 py-10 flex flex-col sm:flex-row justify-between items-center gap-4 text-xs text-beige/70">
            <p>© 2026 FloraSense Botanical Glass Sanctuary • Seluruh data bersumber dari ontologi OWL.</p>
            <div class="flex gap-5">
                <a class="hover:text-peony" href="${pageContext.request.contextPath}/home">Beranda</a>
                <a class="hover:text-peony" href="${pageContext.request.contextPath}/plants">Katalog</a>
                <a class="hover:text-peony" href="${pageContext.request.contextPath}/search">Pencarian</a>
                <a class="hover:text-peony" href="${pageContext.request.contextPath}/care">Perawatan</a>
                <a class="hover:text-peony" href="${pageContext.request.contextPath}/diagnosis">Diagnosis</a>
                <a class="hover:text-peony" href="${pageContext.request.contextPath}/about">Tentang</a>
            </div>
        </div>
    </footer>

    <script src="${pageContext.request.contextPath}/assets/js/main.js"></script>
</body>
</html>
