<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<!DOCTYPE html>
<html lang="id">
<head>
    <meta charset="utf-8"/>
    <meta content="width=device-width, initial-scale=1.0" name="viewport"/>
    <title>Klinik &amp; Diagnosis Botani — FloraSense Botanical Glass Sanctuary</title>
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
                   class="px-4 py-2 rounded-full text-xs font-bold bg-moss/30 text-beige border border-moss/50 flex items-center gap-1.5 shadow-sm">
                    <span class="w-1.5 h-1.5 rounded-full bg-peony"></span>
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
            <a class="block py-2.5 px-4 rounded-full text-beige/80 hover:bg-white/10 text-sm" href="${pageContext.request.contextPath}/care">Panduan Perawatan</a>
            <a class="block py-2.5 px-4 rounded-full bg-moss/30 text-beige font-bold text-sm" href="${pageContext.request.contextPath}/diagnosis">Diagnosis Tanaman</a>
            <a class="block py-2.5 px-4 rounded-full text-beige/80 hover:bg-white/10 text-sm" href="${pageContext.request.contextPath}/about">Tentang Kami</a>
        </div>
    </nav>

    <main class="max-w-7xl mx-auto px-5 md:px-10 py-10">
        <!-- Centered Editorial Header + 3-Step Capsule Indicator (Matches Reference Image 2 Right) -->
        <header class="text-center max-w-3xl mx-auto mb-10">
            <div class="inline-flex items-center gap-1.5 px-4 py-1.5 rounded-full badge-petal text-[11px] font-bold uppercase tracking-widest mb-4">
                <span class="material-symbols-outlined text-xs text-peony">health_and_safety</span>
                Klinik &amp; Diagnosis Botani • Relasi Ontologi OWL
            </div>
            <h1 class="text-3xl md:text-5xl font-extrabold text-forest tracking-tight leading-tight mb-3">
                Kenali Masalah pada<br/><span class="text-peony">Tanamanmu</span>
            </h1>
            <p class="text-forest/75 text-sm md:text-base leading-relaxed mb-7">
                Deteksi akurat berbasis pencocokan gejala visual daun, bunga, batang, serta mikroklimat sekitar pot terhadap properti <code class="text-xs bg-white/80 px-2 py-0.5 rounded-full">:terserangHama</code> dan <code class="text-xs bg-white/80 px-2 py-0.5 rounded-full">:terkenaPenyakit</code> pada ontologi OWL.
            </p>

            <!-- 3-Step Frosted Glass Pill Indicator -->
            <div class="inline-flex flex-wrap justify-center items-center gap-3 glass-vitrine-light px-5 py-2.5 rounded-full text-xs">
                <div class="flex items-center gap-2">
                    <span class="w-6 h-6 rounded-full badge-peony font-bold flex items-center justify-center text-[11px]">1</span>
                    <span class="font-bold text-forest">Pilih Spesimen</span>
                </div>
                <span class="text-rosy">•</span>
                <div class="flex items-center gap-2">
                    <span class="w-6 h-6 rounded-full bg-moss/25 text-forest font-bold flex items-center justify-center text-[11px]">2</span>
                    <span class="font-bold text-forest">Tandai Gejala Fisik</span>
                </div>
                <span class="text-rosy">•</span>
                <div class="flex items-center gap-2">
                    <span class="w-6 h-6 rounded-full bg-midnight/15 text-midnight font-bold flex items-center justify-center text-[11px]">3</span>
                    <span class="font-bold text-forest">Protokol Penanganan</span>
                </div>
            </div>
        </header>

        <!-- Main 2-Column Glass Diagnostic Console -->
        <div class="grid grid-cols-1 lg:grid-cols-12 gap-8 items-start mb-14">
            <!-- Left 7 Cols: Data Indikasi Gejala Form -->
            <div class="lg:col-span-7 glass-vitrine-light rounded-[2.25rem] p-6 md:p-8">
                <div class="flex items-center justify-between pb-4 mb-6 border-b border-rosy/25">
                    <h2 class="text-lg font-extrabold text-forest flex items-center gap-2">
                        <span class="material-symbols-outlined text-moss">clinical_notes</span>
                        <span>Data Indikasi Gejala</span>
                    </h2>
                    <span class="badge-petal px-3 py-1 rounded-full text-[11px] font-bold">
                        Aturan Ontologi OWL
                    </span>
                </div>

                <form action="${pageContext.request.contextPath}/diagnosis" method="post" id="diagnosisForm">
                    <!-- 1. Select Plant -->
                    <div class="mb-6">
                        <div class="flex justify-between items-center mb-2">
                            <label for="diagPlantSelect" class="text-xs font-extrabold uppercase tracking-wider text-forest">
                                Jenis Spesimen Tanaman
                            </label>
                            <span class="text-[11px] text-peony font-semibold">63 Spesimen Ontologi</span>
                        </div>
                        <select id="diagPlantSelect" name="plant"
                                class="w-full rounded-full bg-beige/70 border border-rosy/40 py-3 px-5 text-sm font-bold text-forest focus:ring-peony focus:border-peony">
                            <c:forEach var="p" items="${allPlants}">
                                <option value="${p.id}" ${selectedPlant.id == p.id ? 'selected' : ''}>
                                    [${p.kelompok}] ${p.namaLokal} (${p.namaIlmiah})
                                </option>
                            </c:forEach>
                        </select>
                    </div>

                    <!-- 2. Symptom Checkboxes Grid -->
                    <div class="mb-6">
                        <div class="flex items-center justify-between mb-3">
                            <label class="text-xs font-extrabold uppercase tracking-wider text-forest">
                                Tanda Kerusakan Visual (:GejalaHama &amp; :GejalaPenyakit)
                            </label>
                            <button type="button" onclick="clearSymptomCheckboxes()" class="text-xs font-bold text-peony hover:underline">
                                Bersihkan Pilihan
                            </button>
                        </div>

                        <div class="grid grid-cols-1 sm:grid-cols-2 gap-3">
                            <c:forEach var="sym" items="${symptomOptions}">
                                <label class="flex items-start gap-3 p-3.5 rounded-2xl border border-rosy/30 bg-white/80 hover:border-peony hover:bg-dew/60 cursor-pointer transition-all">
                                    <input type="checkbox" name="symptoms" value="${sym.code}"
                                           ${selectedSymptomSet.contains(sym.code) ? 'checked' : ''}
                                           class="symptom-cb mt-0.5 rounded-full text-peony focus:ring-peony"/>
                                    <div class="text-xs leading-snug">
                                        <span class="inline-block px-2 py-0.5 rounded-full badge-petal font-bold text-[10px] uppercase mb-1">
                                            <c:out value="${sym.category}"/>
                                        </span>
                                        <p class="text-forest font-semibold"><c:out value="${sym.label}"/></p>
                                    </div>
                                </label>
                            </c:forEach>
                        </div>
                    </div>

                    <!-- 3. Environmental Condition & Notes -->
                    <div class="grid grid-cols-1 sm:grid-cols-2 gap-4 mb-7">
                        <div>
                            <label for="envSelect" class="block text-xs font-extrabold uppercase tracking-wider text-forest mb-2">
                                Kondisi Lingkungan Sekitar Pot
                            </label>
                            <select id="envSelect" name="env"
                                    class="w-full rounded-full bg-beige/70 border border-rosy/40 py-2.5 px-4 text-xs font-bold text-forest focus:ring-peony">
                                <option value="" ${empty envCondition ? 'selected' : ''}>Normal / Standar</option>
                                <option value="lembap_basah" ${envCondition == 'lembap_basah' ? 'selected' : ''}>Lembap Tinggi / Media Basah</option>
                                <option value="kering_panas" ${envCondition == 'kering_panas' ? 'selected' : ''}>Udara Panas &amp; Kering</option>
                                <option value="hujan_genangan" ${envCondition == 'hujan_genangan' ? 'selected' : ''}>Musim Hujan / Genangan Air</option>
                            </select>
                        </div>
                        <div>
                            <label for="notesInput" class="block text-xs font-extrabold uppercase tracking-wider text-forest mb-2">
                                Catatan Gejala Tambahan (Opsional)
                            </label>
                            <input id="notesInput" name="notes" type="text" value="<c:out value='${notes}'/>"
                                   placeholder="Misal: daun keriting, akar busuk, kutu..."
                                   class="w-full rounded-full bg-beige/70 border border-rosy/40 py-2.5 px-4 text-xs font-medium text-forest focus:ring-peony"/>
                        </div>
                    </div>

                    <!-- Submit & Reset Pills -->
                    <div class="flex flex-wrap items-center justify-between gap-3 pt-4 border-t border-rosy/25">
                        <a href="${pageContext.request.contextPath}/diagnosis?plant=${selectedPlant.id}"
                           class="px-5 py-3 rounded-full border border-rosy/40 bg-white/80 hover:bg-petal text-forest text-xs font-bold flex items-center gap-1.5 transition-all">
                            <span class="material-symbols-outlined text-sm">restart_alt</span>
                            <span>Atur Ulang Form</span>
                        </a>
                        <button type="submit"
                                class="btn-peony px-8 py-3.5 rounded-full text-xs font-bold flex items-center gap-2 shadow-md">
                            <span class="material-symbols-outlined text-sm">troubleshoot</span>
                            <span>Analisis Gejala Sekarang</span>
                        </button>
                    </div>
                </form>
            </div>

            <!-- Right 5 Cols: Live Diagnostic Report Card (Matches Reference Image 2 Right) -->
            <div class="lg:col-span-5 space-y-6">
                <div class="glass-vitrine-light rounded-[2.25rem] p-6 md:p-7">
                    <div class="flex items-center justify-between mb-4">
                        <span class="text-[11px] font-extrabold uppercase tracking-wider text-peony flex items-center gap-1.5">
                            <span class="w-2 h-2 rounded-full bg-peony"></span>
                            Laporan Diagnostik Ontologi
                        </span>
                        <span class="badge-petal px-3 py-1 rounded-full text-[11px] font-bold">
                            SPARQL Matcher
                        </span>
                    </div>

                    <!-- Specimen Reference Photo Card -->
                    <c:if test="${not empty selectedPlant}">
                        <div class="relative rounded-[1.5rem] overflow-hidden aspect-[16/9] bg-forest/10 mb-5 shadow-sm">
                            <img src="${pageContext.request.contextPath}/${selectedPlant.image}"
                                 alt="<c:out value='${selectedPlant.namaLokal}'/>"
                                 onerror="this.onerror=null;this.src='${pageContext.request.contextPath}/images/Anggrek/AnggrekPhalaenopsis.jpg';"
                                 class="w-full h-full object-cover"/>
                            <div class="absolute inset-0 bg-gradient-to-t from-forest-deep/85 via-black/20 to-transparent"></div>
                            <div class="absolute bottom-3 left-3.5 right-3.5 flex items-end justify-between text-beige">
                                <div>
                                    <span class="text-[10px] uppercase tracking-wider text-petal font-bold block">Spesimen Referensi</span>
                                    <p class="font-bold text-sm"><c:out value="${selectedPlant.namaLokal}"/> (<c:out value="${selectedPlant.namaIlmiah}"/>)</p>
                                </div>
                                <a href="${pageContext.request.contextPath}/plant?id=${selectedPlant.id}"
                                   class="px-3 py-1 rounded-full bg-white/20 backdrop-blur-md text-[11px] font-bold text-dew hover:bg-peony transition-colors">
                                    Profil →
                                </a>
                            </div>
                        </div>
                    </c:if>

                    <c:choose>
                        <c:when test="${not empty diagnosisResults}">
                            <div class="space-y-4">
                                <c:forEach var="res" items="${diagnosisResults}">
                                    <div class="p-5 rounded-[1.5rem] border ${res.directlyLinkedToPlant ? 'border-peony bg-petal/30' : 'border-rosy/30 bg-white/85'}">
                                        <div class="flex flex-wrap items-start justify-between gap-2 mb-2">
                                            <div>
                                                <span class="badge-peony text-[10px] font-bold uppercase px-2.5 py-0.5 rounded-full">
                                                    <c:out value="${res.threatType}"/>
                                                </span>
                                                <h3 class="text-lg font-extrabold text-forest mt-1.5">
                                                    <c:out value="${res.matchedThreat}"/>
                                                </h3>
                                                <p class="text-xs italic text-forest/65">
                                                    Patogen / Spesies: <c:out value="${res.scientificName}"/>
                                                </p>
                                            </div>
                                            <div class="text-right">
                                                <span class="inline-block px-3 py-1 rounded-full bg-forest text-beige text-xs font-extrabold">
                                                    Kecocokan ${res.matchScore}%
                                                </span>
                                                <span class="block text-[11px] text-peony font-bold mt-1">
                                                    Keparahan: <c:out value="${res.severity}"/>
                                                </span>
                                            </div>
                                        </div>

                                        <p class="text-xs text-forest/80 mb-3 leading-relaxed">
                                            <c:out value="${res.explanation}"/>
                                        </p>

                                        <div class="spec-pod-beige p-3 rounded-xl space-y-1 text-xs mb-3">
                                            <div><strong>Bagian Terserang:</strong> <c:out value="${res.attackedPart}"/></div>
                                            <div><strong>Gejala di Ontologi:</strong> <c:out value="${res.symptoms}"/></div>
                                        </div>

                                        <div class="sanctuary-hero-bg p-3.5 rounded-xl text-beige text-xs leading-relaxed">
                                            <strong class="text-petal block mb-0.5">✦ Rekomendasi Pengendalian &amp; Penanganan:</strong>
                                            <c:out value="${res.control}"/>
                                        </div>
                                    </div>
                                </c:forEach>
                            </div>
                        </c:when>
                        <c:when test="${not empty statusMessage}">
                            <div class="p-5 rounded-2xl bg-petal/45 border border-peony text-forest text-xs leading-relaxed">
                                <div class="flex items-center gap-2 font-extrabold text-sm text-peony mb-1">
                                    <span class="material-symbols-outlined">info</span>
                                    Diagnosis Belum Dapat Ditentukan
                                </div>
                                <p><c:out value="${statusMessage}"/></p>
                            </div>
                        </c:when>
                        <c:otherwise>
                            <div class="p-5 rounded-2xl spec-pod-beige text-xs space-y-2">
                                <p class="font-bold text-forest text-sm flex items-center gap-1.5">
                                    <span class="material-symbols-outlined text-peony text-base">verified</span>
                                    Siap Menganalisis <c:out value="${selectedPlant.namaLokal}"/>
                                </p>
                                <p class="text-forest/75 leading-relaxed">
                                    Menurut ontologi OWL, spesimen ini memiliki kerentanan terhadap hama <strong class="text-forest"><c:out value="${selectedPlant.hamaRingkas}"/></strong> dan penyakit <strong class="text-forest"><c:out value="${selectedPlant.penyakitRingkas}"/></strong>. Centang gejala yang terlihat di sebelah kiri lalu klik <strong>"Analisis Gejala Sekarang"</strong>.
                                </p>
                            </div>
                        </c:otherwise>
                    </c:choose>
                </div>
            </div>
        </div>

        <!-- Protokol Penanganan 3 Langkah Section (Matches Reference Image 2 Bottom Right) -->
        <section class="pt-4">
            <div class="flex flex-col md:flex-row md:items-end justify-between mb-7 gap-3">
                <div>
                    <span class="text-[11px] font-extrabold uppercase tracking-[0.14em] text-moss flex items-center gap-1.5">
                        <span class="material-symbols-outlined text-sm">shield_with_heart</span>
                        Tindakan Terarah Kurator Botani
                    </span>
                    <h2 class="text-2xl md:text-3xl font-extrabold text-forest mt-1">
                        Protokol Penanganan 3 Langkah
                    </h2>
                </div>
                <p class="text-xs text-forest/70 max-w-md">
                    Langkah pertolongan pertama terpadu berdasarkan pengetahuan pengendalian hama dan penyakit pada ontologi FloraSense.
                </p>
            </div>

            <div class="grid grid-cols-1 md:grid-cols-3 gap-6">
                <div class="glass-vitrine-light rounded-[2rem] p-6">
                    <div class="flex items-center justify-between mb-4">
                        <span class="w-10 h-10 rounded-2xl bg-petal text-peony font-extrabold text-sm flex items-center justify-center">01</span>
                        <span class="badge-petal px-3 py-1 rounded-full text-[11px] font-bold">Segera (Hari Ini)</span>
                    </div>
                    <h3 class="font-bold text-base text-forest mb-2">Isolasi &amp; Sanitasi Fisik Terkendali</h3>
                    <p class="text-xs text-forest/75 leading-relaxed mb-4">
                        Pangkas daun, kelopak bunga, atau akar yang mengalami nekrosis/busuk menggunakan gunting steril untuk menghentikan penyebaran spora patogen maupun koloni kutu daun.
                    </p>
                    <div class="text-[11px] font-bold text-moss flex items-center gap-1.5">
                        <span class="material-symbols-outlined text-sm">check_circle</span>
                        <span>Gunakan alat pangkas steril</span>
                    </div>
                </div>

                <div class="glass-vitrine-light rounded-[2rem] p-6">
                    <div class="flex items-center justify-between mb-4">
                        <span class="w-10 h-10 rounded-2xl bg-moss/25 text-forest font-extrabold text-sm flex items-center justify-center">02</span>
                        <span class="badge-moss px-3 py-1 rounded-full text-[11px] font-bold">Aplikasi Berkala</span>
                    </div>
                    <h3 class="font-bold text-base text-forest mb-2">Pengendalian Biologis &amp; Selektif</h3>
                    <p class="text-xs text-forest/75 leading-relaxed mb-4">
                        Aplikasikan insektisida nabati (minyak mimba/neem oil), akarisida untuk tungau merah, atau fungisida sesuai patogen yang teridentifikasi dari hasil diagnosis ontologi.
                    </p>
                    <div class="text-[11px] font-bold text-moss flex items-center gap-1.5">
                        <span class="material-symbols-outlined text-sm">schedule</span>
                        <span>Semprot pada pagi/sore hari</span>
                    </div>
                </div>

                <div class="glass-vitrine-light rounded-[2rem] p-6">
                    <div class="flex items-center justify-between mb-4">
                        <span class="w-10 h-10 rounded-2xl bg-midnight/15 text-midnight font-extrabold text-sm flex items-center justify-center">03</span>
                        <span class="badge-midnight px-3 py-1 rounded-full text-[11px] font-bold">Pemulihan Mikroklimat</span>
                    </div>
                    <h3 class="font-bold text-base text-forest mb-2">Kalibrasi Drainase &amp; Aerasi Ruang</h3>
                    <p class="text-xs text-forest/75 leading-relaxed mb-4">
                        Sesuaikan kembali jadwal penyiraman, kelembapan, dan paparan cahaya mengacu pada halaman Panduan Perawatan untuk mencegah infeksi berulang.
                    </p>
                    <div class="text-[11px] font-bold text-midnight flex items-center gap-1.5">
                        <span class="material-symbols-outlined text-sm">verified_user</span>
                        <span>Cegah transmisi spora silang</span>
                    </div>
                </div>
            </div>
        </section>
    </main>

    <!-- Deep Forest Sanctuary Footer -->
    <footer class="sanctuary-hero-bg text-beige border-t border-petal/20 mt-14">
        <div class="max-w-7xl mx-auto px-5 md:px-10 py-10 flex flex-col sm:flex-row justify-between items-center gap-4 text-xs text-beige/70">
            <p>© 2026 FloraSense Botanical Glass Sanctuary • Sistem diagnosis berbasis relasi ontologi OWL.</p>
            <div class="flex gap-5">
                <a class="hover:text-peony" href="${pageContext.request.contextPath}/home">Beranda</a>
                <a class="hover:text-peony" href="${pageContext.request.contextPath}/plants">Eksplorasi</a>
                <a class="hover:text-peony" href="${pageContext.request.contextPath}/search">Pencarian</a>
                <a class="hover:text-peony" href="${pageContext.request.contextPath}/care">Perawatan</a>
                <a class="hover:text-peony" href="${pageContext.request.contextPath}/about">Tentang</a>
            </div>
        </div>
    </footer>

    <script src="${pageContext.request.contextPath}/assets/js/main.js"></script>
    <script src="${pageContext.request.contextPath}/assets/js/diagnosis.js"></script>
</body>
</html>
