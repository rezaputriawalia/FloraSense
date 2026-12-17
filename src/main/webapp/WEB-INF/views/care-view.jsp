<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="id">
<head>
    <meta charset="utf-8"/>
    <meta content="width=device-width, initial-scale=1.0" name="viewport"/>
    <title>Panduan Perawatan Tanaman — FloraSense Botanical Glass Sanctuary</title>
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
                   class="px-4 py-2 rounded-full text-xs font-bold bg-moss/30 text-beige border border-moss/50 flex items-center gap-1.5 shadow-sm">
                    <span class="w-1.5 h-1.5 rounded-full bg-peony"></span>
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
                    <span>Katalog Tanaman</span>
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
            <a class="block py-2.5 px-4 rounded-full bg-moss/30 text-beige font-bold text-sm" href="${pageContext.request.contextPath}/care">Panduan Perawatan</a>
            <a class="block py-2.5 px-4 rounded-full text-beige/80 hover:bg-white/10 text-sm" href="${pageContext.request.contextPath}/diagnosis">Diagnosis Tanaman</a>
            <a class="block py-2.5 px-4 rounded-full text-beige/80 hover:bg-white/10 text-sm" href="${pageContext.request.contextPath}/about">Tentang Kami</a>
        </div>
    </nav>

    <main class="max-w-7xl mx-auto px-5 md:px-10 py-10">
        <!-- Header & Frosted Glass Plant Selector -->
        <header class="mb-10">
            <div class="inline-flex items-center gap-2 px-4 py-1.5 rounded-full badge-petal text-[11px] font-bold uppercase tracking-wider mb-3">
                <span class="material-symbols-outlined text-xs text-peony">spa</span>
                Parameter Perawatan Presisi • Ontologi OWL
            </div>
            <h1 class="text-3xl md:text-5xl font-extrabold text-forest tracking-tight mb-3">
                Panduan Perawatan <span class="text-peony">Tanaman Hias</span>
            </h1>
            <p class="text-forest/75 text-sm md:text-base max-w-3xl mb-7 leading-relaxed">
                Pilih salah satu dari 63 individual tanaman hias di bawah ini untuk memuat parameter penyiraman, intensitas cahaya (Lux), suhu (°C), kelembapan (%), media tanam, pemupukan, dan metode budidaya langsung dari relasi objek ontologi.
            </p>

            <!-- Frosted Glass Plant Selector Console -->
            <div class="glass-vitrine-light rounded-[2rem] p-6">
                <form action="${pageContext.request.contextPath}/care" method="get" class="flex flex-col md:flex-row gap-3 items-stretch md:items-end mb-5">
                    <div class="flex-1">
                        <label for="plantSelect" class="block text-[11px] font-extrabold uppercase tracking-wider text-forest/70 mb-2">
                            Pilih Individual Tanaman dari Ontologi (63 Spesimen):
                        </label>
                        <select id="plantSelect" name="id" onchange="this.form.submit()"
                                class="w-full rounded-full bg-beige/70 border border-rosy/40 py-3 px-5 text-sm font-bold text-forest focus:ring-peony focus:border-peony">
                            <c:forEach var="p" items="${allPlants}">
                                <option value="${p.id}" ${selectedPlant.id == p.id ? 'selected' : ''}>
                                    [${p.kelompok}] ${p.namaLokal} (${p.namaIlmiah}) — Perawatan: ${p.tingkatKesulitan}
                                </option>
                            </c:forEach>
                        </select>
                    </div>
                    <button type="submit" class="btn-peony px-7 py-3 rounded-full text-xs font-bold flex items-center justify-center gap-2">
                        <span class="material-symbols-outlined text-sm">sync</span>
                        <span>Muat Panduan</span>
                    </button>
                </form>

                <!-- Quick Selection Pills -->
                <div>
                    <span class="block text-[10px] font-extrabold uppercase tracking-widest text-forest/60 mb-2">
                        Pilihan Cepat Spesimen Populer:
                    </span>
                    <div class="flex flex-wrap gap-2">
                        <c:forEach var="qp" items="${quickPlants}">
                            <a href="${pageContext.request.contextPath}/care?id=${qp.id}"
                               class="px-4 py-1.5 rounded-full text-xs font-bold transition-all ${selectedPlant.id == qp.id ? 'btn-peony shadow-sm' : 'bg-white/80 text-forest hover:bg-petal border border-rosy/30'}">
                                <c:out value="${qp.namaLokal}"/>
                            </a>
                        </c:forEach>
                    </div>
                </div>
            </div>
        </header>

        <c:if test="${not empty selectedPlant and not empty careGuide}">
            <!-- Selected Plant Hero Banner -->
            <section class="glass-vitrine-light rounded-[2.25rem] p-6 md:p-8 mb-10 grid grid-cols-1 lg:grid-cols-12 gap-8 items-center">
                <div class="lg:col-span-4">
                    <div class="relative aspect-[4/3] rounded-[1.75rem] overflow-hidden bg-forest/10 shadow-md">
                        <img src="${pageContext.request.contextPath}/${selectedPlant.image}"
                             alt="<c:out value='${selectedPlant.namaLokal}'/>"
                             onerror="this.onerror=null;this.src='${pageContext.request.contextPath}/images/Anggrek/AnggrekPhalaenopsis.jpg';"
                             class="w-full h-full object-cover"/>
                        <span class="absolute top-3 left-3 badge-peony text-xs font-bold px-3.5 py-1 rounded-full">
                            ✦ <c:out value="${selectedPlant.kelompok}"/>
                        </span>
                    </div>
                </div>
                <div class="lg:col-span-8 space-y-4">
                    <div class="flex flex-wrap items-center justify-between gap-3">
                        <div>
                            <span class="text-xs font-extrabold uppercase tracking-widest text-peony">
                                Famili <c:out value="${selectedPlant.keluargaTanaman}"/> • <c:out value="${selectedPlant.kategori}"/>
                            </span>
                            <h2 class="text-3xl md:text-4xl font-extrabold text-forest mt-1">
                                <c:out value="${selectedPlant.namaLokal}"/>
                            </h2>
                            <p class="text-base italic font-semibold text-rosy">
                                <c:out value="${selectedPlant.namaIlmiah}"/>
                            </p>
                        </div>
                        <span class="badge-moss px-4 py-1.5 rounded-full text-xs font-bold uppercase tracking-wider">
                            Kesulitan: <c:out value="${selectedPlant.tingkatKesulitan}"/>
                        </span>
                    </div>

                    <p class="text-sm text-forest/80 leading-relaxed">
                        <c:out value="${selectedPlant.deskripsi}"/>
                    </p>

                    <div class="grid grid-cols-2 sm:grid-cols-4 gap-3 pt-1 text-xs">
                        <div class="spec-pod-beige p-3 rounded-2xl">
                            <span class="text-forest/60 block text-[11px]">Tinggi Tanaman</span>
                            <strong class="text-forest font-bold"><c:out value="${selectedPlant.tinggi}"/></strong>
                        </div>
                        <div class="spec-pod-beige p-3 rounded-2xl">
                            <span class="text-forest/60 block text-[11px]">Umur Berbunga</span>
                            <strong class="text-forest font-bold"><c:out value="${selectedPlant.umurBerbunga}"/></strong>
                        </div>
                        <div class="spec-pod-beige p-3 rounded-2xl">
                            <span class="text-forest/60 block text-[11px]">Habitat Dataran</span>
                            <strong class="text-forest font-bold"><c:out value="${careGuide.altitudeLocation}"/></strong>
                        </div>
                        <div class="spec-pod-beige p-3 rounded-2xl">
                            <span class="text-forest/60 block text-[11px]">Penyangga</span>
                            <strong class="text-forest font-bold"><c:out value="${careGuide.supportTool}"/></strong>
                        </div>
                    </div>

                    <div class="flex flex-wrap gap-3 pt-2">
                        <a href="${pageContext.request.contextPath}/plant?id=${selectedPlant.id}"
                           class="btn-forest px-5 py-2.5 rounded-full text-xs font-bold flex items-center gap-1.5">
                            <span class="material-symbols-outlined text-sm text-moss">visibility</span>
                            <span>Lihat Profil <c:out value="${selectedPlant.namaLokal}"/></span>
                        </a>
                        <a href="${pageContext.request.contextPath}/diagnosis?plant=${selectedPlant.id}"
                           class="btn-peony px-5 py-2.5 rounded-full text-xs font-bold flex items-center gap-1.5">
                            <span class="material-symbols-outlined text-sm">health_and_safety</span>
                            <span>Diagnosis Gejala Tanaman Ini</span>
                        </a>
                    </div>
                </div>
            </section>

            <!-- 6 Care Parameters + Interactive Sanctuary Checklist -->
            <section class="grid grid-cols-1 lg:grid-cols-12 gap-8">
                <!-- Left 8 Cols: 6 Frosted Glass Care Vitrines -->
                <div class="lg:col-span-8 grid grid-cols-1 md:grid-cols-2 gap-6">
                    <!-- 1. Penyiraman -->
                    <div class="glass-vitrine-light p-6 rounded-[2rem] flex flex-col justify-between">
                        <div>
                            <div class="flex items-center justify-between mb-4">
                                <div class="w-11 h-11 rounded-2xl bg-midnight/15 text-midnight flex items-center justify-center">
                                    <span class="material-symbols-outlined">water_drop</span>
                                </div>
                                <span class="text-[11px] font-mono font-bold text-midnight">:memerlukanPenyiraman</span>
                            </div>
                            <h3 class="text-lg font-bold text-forest mb-1.5">Kebutuhan Penyiraman</h3>
                            <p class="text-xs text-forest/75 mb-4"><c:out value="${careGuide.watering}"/></p>
                        </div>
                        <div class="spec-pod-beige rounded-2xl p-3.5 space-y-2 text-xs">
                            <div class="flex justify-between">
                                <span class="text-forest/65">Frekuensi (:FrekuensiPenyiraman):</span>
                                <strong class="text-forest"><c:out value="${careGuide.wateringFrequency}"/></strong>
                            </div>
                            <div class="flex justify-between">
                                <span class="text-forest/65">Volume Air (:Volume):</span>
                                <strong class="text-forest"><c:out value="${careGuide.wateringVolume}"/></strong>
                            </div>
                            <div class="flex justify-between">
                                <span class="text-forest/65">Waktu Ideal (:WaktuIdeal):</span>
                                <strong class="text-forest"><c:out value="${careGuide.wateringIdealTime}"/></strong>
                            </div>
                        </div>
                    </div>

                    <!-- 2. Pencahayaan -->
                    <div class="glass-vitrine-light p-6 rounded-[2rem] flex flex-col justify-between">
                        <div>
                            <div class="flex items-center justify-between mb-4">
                                <div class="w-11 h-11 rounded-2xl bg-moss/20 text-forest flex items-center justify-center">
                                    <span class="material-symbols-outlined">wb_sunny</span>
                                </div>
                                <span class="text-[11px] font-mono font-bold text-moss">:memerlukanPencahayaan</span>
                            </div>
                            <h3 class="text-lg font-bold text-forest mb-1.5">Intensitas Pencahayaan</h3>
                            <p class="text-xs text-forest/75 mb-4"><c:out value="${careGuide.lighting}"/></p>
                        </div>
                        <div class="spec-pod-beige rounded-2xl p-3.5 space-y-2 text-xs">
                            <div class="flex justify-between">
                                <span class="text-forest/65">Tipe Cahaya:</span>
                                <strong class="text-forest"><c:out value="${careGuide.lightingType}"/></strong>
                            </div>
                            <div class="flex justify-between">
                                <span class="text-forest/65">Durasi (:DurasiPencahayaan):</span>
                                <strong class="text-forest"><c:out value="${careGuide.lightingDuration}"/></strong>
                            </div>
                            <div class="flex justify-between">
                                <span class="text-forest/65">Intensitas Lux:</span>
                                <strong class="text-forest"><c:out value="${careGuide.lightingLuxRange}"/></strong>
                            </div>
                        </div>
                    </div>

                    <!-- 3. Suhu & Kelembapan -->
                    <div class="glass-vitrine-light p-6 rounded-[2rem] flex flex-col justify-between">
                        <div>
                            <div class="flex items-center justify-between mb-4">
                                <div class="w-11 h-11 rounded-2xl bg-petal text-peony flex items-center justify-center">
                                    <span class="material-symbols-outlined">thermostat</span>
                                </div>
                                <span class="text-[11px] font-mono font-bold text-peony">:memerlukanSuhu &amp; :Kelembapan</span>
                            </div>
                            <h3 class="text-lg font-bold text-forest mb-1.5">Suhu &amp; Kelembapan Udara</h3>
                            <p class="text-xs text-forest/75 mb-4"><c:out value="${careGuide.temperature}"/> • <c:out value="${careGuide.humidity}"/></p>
                        </div>
                        <div class="spec-pod-beige rounded-2xl p-3.5 space-y-2 text-xs">
                            <div class="flex justify-between">
                                <span class="text-forest/65">Rentang Suhu Ideal:</span>
                                <strong class="text-forest"><c:out value="${careGuide.temperatureRange}"/> (Opt <c:out value="${careGuide.temperatureOptimal}"/>)</strong>
                            </div>
                            <div class="flex justify-between">
                                <span class="text-forest/65">Rentang Kelembapan:</span>
                                <strong class="text-forest"><c:out value="${careGuide.humidityRange}"/> (Opt <c:out value="${careGuide.humidityOptimal}"/>)</strong>
                            </div>
                        </div>
                    </div>

                    <!-- 4. Media Tanam -->
                    <div class="glass-vitrine-light p-6 rounded-[2rem] flex flex-col justify-between">
                        <div>
                            <div class="flex items-center justify-between mb-4">
                                <div class="w-11 h-11 rounded-2xl bg-moss/20 text-forest flex items-center justify-center">
                                    <span class="material-symbols-outlined">potted_plant</span>
                                </div>
                                <span class="text-[11px] font-mono font-bold text-moss">:menggunakanMediaTanam</span>
                            </div>
                            <h3 class="text-lg font-bold text-forest mb-1.5">Media Tanam &amp; Drainase</h3>
                            <p class="text-xs text-forest/75 mb-4"><c:out value="${careGuide.growingMedium}"/> — <c:out value="${careGuide.mediumCharacteristics}"/></p>
                        </div>
                        <div class="spec-pod-beige rounded-2xl p-3.5 space-y-2 text-xs">
                            <div class="flex justify-between">
                                <span class="text-forest/65">Drainase (:KemampuanDrainase):</span>
                                <strong class="text-forest"><c:out value="${careGuide.mediumDrainage}"/></strong>
                            </div>
                            <div class="flex justify-between">
                                <span class="text-forest/65">pH Optimal (:PhOptimal):</span>
                                <strong class="text-forest"><c:out value="${careGuide.mediumPh}"/></strong>
                            </div>
                            <div class="flex justify-between">
                                <span class="text-forest/65">Daya Tahan (:DayaTahanMedia):</span>
                                <strong class="text-forest"><c:out value="${careGuide.mediumDurability}"/></strong>
                            </div>
                        </div>
                    </div>

                    <!-- 5. Pemupukan -->
                    <div class="glass-vitrine-light p-6 rounded-[2rem] flex flex-col justify-between">
                        <div>
                            <div class="flex items-center justify-between mb-4">
                                <div class="w-11 h-11 rounded-2xl bg-petal text-peony flex items-center justify-center">
                                    <span class="material-symbols-outlined">science</span>
                                </div>
                                <span class="text-[11px] font-mono font-bold text-peony">:memerlukanPemupukan</span>
                            </div>
                            <h3 class="text-lg font-bold text-forest mb-1.5">Program Pemupukan</h3>
                            <p class="text-xs text-forest/75 mb-4"><c:out value="${careGuide.fertilizerDescription}"/></p>
                        </div>
                        <div class="spec-pod-beige rounded-2xl p-3.5 space-y-2 text-xs">
                            <div class="flex justify-between">
                                <span class="text-forest/65">Komposisi (:JenisKomposisi):</span>
                                <strong class="text-forest"><c:out value="${careGuide.fertilizerComposition}"/></strong>
                            </div>
                            <div class="flex justify-between">
                                <span class="text-forest/65">Dosis (:DosisPupuk):</span>
                                <strong class="text-forest"><c:out value="${careGuide.fertilizerDose}"/></strong>
                            </div>
                            <div class="flex justify-between">
                                <span class="text-forest/65">Interval (:IntervalPupuk):</span>
                                <strong class="text-forest"><c:out value="${careGuide.fertilizerInterval}"/></strong>
                            </div>
                        </div>
                    </div>

                    <!-- 6. Metode Budidaya -->
                    <div class="glass-vitrine-light p-6 rounded-[2rem] flex flex-col justify-between">
                        <div>
                            <div class="flex items-center justify-between mb-4">
                                <div class="w-11 h-11 rounded-2xl bg-midnight/15 text-midnight flex items-center justify-center">
                                    <span class="material-symbols-outlined">compost</span>
                                </div>
                                <span class="text-[11px] font-mono font-bold text-midnight">:menggunakanMetodeBudidaya</span>
                            </div>
                            <h3 class="text-lg font-bold text-forest mb-1.5">Perbanyakan &amp; Budidaya</h3>
                            <p class="text-xs text-forest/75 mb-4"><c:out value="${careGuide.propagationMethod}"/></p>
                        </div>
                        <div class="spec-pod-beige rounded-2xl p-3.5 space-y-2 text-xs">
                            <div class="flex justify-between">
                                <span class="text-forest/65">Musim Tanam (:MusimTanam):</span>
                                <strong class="text-forest"><c:out value="${careGuide.plantingSeason}"/></strong>
                            </div>
                            <div class="flex justify-between">
                                <span class="text-forest/65">Durasi Tumbuh (:lamaWaktuBudidaya):</span>
                                <strong class="text-forest"><c:out value="${careGuide.propagationDuration}"/></strong>
                            </div>
                        </div>
                    </div>
                </div>

                <!-- Right 4 Cols: Deep Forest Glass Interactive Checklist -->
                <div class="lg:col-span-4">
                    <div class="sanctuary-hero-bg text-beige p-7 rounded-[2.25rem] shadow-xl border border-petal/30 sticky top-24"
                         id="careChecklistPanel"
                         data-plant-id="<c:out value='${selectedPlant.id}'/>"
                         data-plant-name="<c:out value='${selectedPlant.namaLokal}'/>">
                        <div class="flex items-center justify-between mb-2">
                            <span class="text-[11px] uppercase tracking-widest text-peony font-extrabold">Checklist Interaktif</span>
                            <span id="checklistProgressBadge" class="text-xs font-bold px-3 py-1 rounded-full bg-white/15 text-petal">0/5 Selesai</span>
                        </div>
                        <h3 class="text-2xl font-extrabold text-beige mb-1">Rutinitas Perawatan</h3>
                        <p class="text-xs text-beige/80 mb-5">
                            Target spesimen aktif: <strong class="text-petal"><c:out value="${selectedPlant.namaLokal}"/></strong>
                        </p>

                        <!-- Progress Bar -->
                        <div class="w-full h-2.5 bg-white/15 rounded-full overflow-hidden mb-6">
                            <div id="checklistProgressBar" class="h-full bg-gradient-to-r from-peony to-moss transition-all duration-300" style="width: 0%;"></div>
                        </div>

                        <div class="space-y-3 mb-6" id="careTaskList">
                            <label class="flex items-start gap-3 p-3.5 rounded-2xl bg-white/10 hover:bg-white/15 border border-petal/15 cursor-pointer transition-colors">
                                <input type="checkbox" data-task-key="water" class="care-task-cb mt-0.5 rounded text-peony focus:ring-0"/>
                                <span class="text-xs leading-relaxed text-beige/90">
                                    <strong class="text-petal">Penyiraman Terukur:</strong> Siram <c:out value="${careGuide.wateringVolume}"/> (<c:out value="${careGuide.wateringFrequency}"/>) pada waktu <c:out value="${careGuide.wateringIdealTime}"/>.
                                </span>
                            </label>
                            <label class="flex items-start gap-3 p-3.5 rounded-2xl bg-white/10 hover:bg-white/15 border border-petal/15 cursor-pointer transition-colors">
                                <input type="checkbox" data-task-key="light" class="care-task-cb mt-0.5 rounded text-peony focus:ring-0"/>
                                <span class="text-xs leading-relaxed text-beige/90">
                                    <strong class="text-petal">Kontrol Pencahayaan:</strong> Pastikan paparan <c:out value="${careGuide.lightingType}"/> selama <c:out value="${careGuide.lightingDuration}"/>.
                                </span>
                            </label>
                            <label class="flex items-start gap-3 p-3.5 rounded-2xl bg-white/10 hover:bg-white/15 border border-petal/15 cursor-pointer transition-colors">
                                <input type="checkbox" data-task-key="fertilizer" class="care-task-cb mt-0.5 rounded text-peony focus:ring-0"/>
                                <span class="text-xs leading-relaxed text-beige/90">
                                    <strong class="text-petal">Aplikasi Nutrisi:</strong> Berikan <c:out value="${careGuide.fertilizerComposition}"/> dosis <c:out value="${careGuide.fertilizerDose}"/> (<c:out value="${careGuide.fertilizerInterval}"/>).
                                </span>
                            </label>
                            <label class="flex items-start gap-3 p-3.5 rounded-2xl bg-white/10 hover:bg-white/15 border border-petal/15 cursor-pointer transition-colors">
                                <input type="checkbox" data-task-key="media" class="care-task-cb mt-0.5 rounded text-peony focus:ring-0"/>
                                <span class="text-xs leading-relaxed text-beige/90">
                                    <strong class="text-petal">Pemeriksaan Media &amp; Drainase:</strong> Cek kelembapan <c:out value="${careGuide.growingMedium}"/> (pH <c:out value="${careGuide.mediumPh}"/>).
                                </span>
                            </label>
                            <label class="flex items-start gap-3 p-3.5 rounded-2xl bg-white/10 hover:bg-white/15 border border-petal/15 cursor-pointer transition-colors">
                                <input type="checkbox" data-task-key="pest" class="care-task-cb mt-0.5 rounded text-peony focus:ring-0"/>
                                <span class="text-xs leading-relaxed text-beige/90">
                                    <strong class="text-petal">Inspeksi Sanitasi Daun &amp; Akar:</strong> Periksa gejala dini <c:out value="${selectedPlant.hamaRingkas}"/> serta <c:out value="${selectedPlant.penyakitRingkas}"/>.
                                </span>
                            </label>
                        </div>

                        <button type="button" id="btnResetChecklist"
                                class="w-full py-3 px-4 rounded-full btn-peony text-xs font-bold flex items-center justify-center gap-1.5 mb-4">
                            <span class="material-symbols-outlined text-sm">restart_alt</span>
                            <span>Reset Checklist Tanaman Ini</span>
                        </button>

                        <!-- Transparent Storage Notice -->
                        <div class="p-3.5 rounded-2xl bg-black/25 border border-petal/20 text-[11px] text-beige/80 leading-relaxed">
                            <strong class="text-petal block mb-0.5">Catatan Penyimpanan Progres:</strong>
                            Progres checklist disimpan secara lokal pada peramban Anda menggunakan <code class="text-[10px] bg-white/10 px-1.5 py-0.5 rounded-full text-petal">localStorage</code> untuk setiap ID tanaman (bukan basis data akun server permanen).
                        </div>
                    </div>
                </div>
            </section>
        </c:if>
    </main>

    <!-- Deep Forest Sanctuary Footer -->
    <footer class="sanctuary-hero-bg text-beige border-t border-petal/20 mt-16">
        <div class="max-w-7xl mx-auto px-5 md:px-10 py-10 flex flex-col sm:flex-row justify-between items-center gap-4 text-xs text-beige/70">
            <p>© 2026 FloraSense Botanical Glass Sanctuary • Panduan perawatan bersumber dari ontologi OWL.</p>
            <div class="flex gap-5">
                <a class="hover:text-peony" href="${pageContext.request.contextPath}/home">Beranda</a>
                <a class="hover:text-peony" href="${pageContext.request.contextPath}/plants">Eksplorasi</a>
                <a class="hover:text-peony" href="${pageContext.request.contextPath}/search">Pencarian</a>
                <a class="hover:text-peony" href="${pageContext.request.contextPath}/diagnosis">Diagnosis</a>
                <a class="hover:text-peony" href="${pageContext.request.contextPath}/about">Tentang</a>
            </div>
        </div>
    </footer>

    <script src="${pageContext.request.contextPath}/assets/js/main.js"></script>
    <script src="${pageContext.request.contextPath}/assets/js/care.js"></script>
</body>
</html>
