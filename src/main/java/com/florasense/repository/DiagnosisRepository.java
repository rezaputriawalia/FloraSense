package com.florasense.repository;

import com.florasense.model.DiagnosisResult;
import com.florasense.model.Disease;
import com.florasense.model.Pest;
import com.florasense.model.Plant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

public class DiagnosisRepository {

    private final DiseaseRepository diseaseRepository = new DiseaseRepository();

    public static class SymptomOption {
        private final String code;
        private final String category;
        private final String label;
        private final String targetThreatId;
        private final List<String> keywords;

        public SymptomOption(String code, String category, String label, String targetThreatId, String... keywords) {
            this.code = code;
            this.category = category;
            this.label = label;
            this.targetThreatId = targetThreatId;
            this.keywords = Arrays.asList(keywords);
        }

        public String getCode() {
            return code;
        }

        public String getCategory() {
            return category;
        }

        public String getLabel() {
            return label;
        }

        public String getTargetThreatId() {
            return targetThreatId;
        }

        public List<String> getKeywords() {
            return keywords;
        }
    }

    private static final List<SymptomOption> ONTOLOGY_SYMPTOMS = Arrays.asList(
        // Gejala Hama dari Knowledge_Tanaman_Hias_Diperluas.owl
        new SymptomOption("SYM_KUTU_KERITING", "Daun & Pucuk",
                "Daun muda keriting, kerdil, dan terdapat embun madu lengket di pucuk (Gejala Kutu Daun)",
                "HamaKutuDaun", "keriting", "kerdil", "embun madu", "lengket", "kutu daun", "aphid", "pucuk"),
        new SymptomOption("SYM_THRIPS_PERAK", "Bunga & Daun Muda",
                "Bercak/garis keperakan pada mahkota bunga dan daun muda menggulung (Gejala Thrips)",
                "HamaThrips", "keperakan", "perak", "menggulung", "thrips", "trips", "mahkota bunga"),
        new SymptomOption("SYM_TUNGAU_JARING", "Permukaan Bawah Daun",
                "Bintik kuning halus pada daun disertai jaring laba-laba halus di bawah daun (Gejala Tungau Merah)",
                "HamaTungauMerah", "bintik kuning", "jaring", "laba-laba", "tungau", "spider mite", "bawah daun"),
        new SymptomOption("SYM_ULAT_LUBANG", "Daun & Kuncup",
                "Daun berlubang tidak beraturan atau habis tinggal tulang daun (Gejala Ulat Grayak)",
                "HamaUlatGrayak", "berlubang", "lubang", "tulang daun", "ulat", "grayak", "kuncup"),
        new SymptomOption("SYM_GULMA_NUTRISI", "Media Tanam & Perakaran",
                "Pertumbuhan tanaman lambat dan kurus akibat persaingan rumput liar di area perakaran (Gejala Gulma)",
                "HamaGulmaRumput", "gulma", "rumput", "kurus", "lambat", "persaingan"),

        // Gejala Penyakit dari Knowledge_Tanaman_Hias_Diperluas.owl
        new SymptomOption("SYM_BERCAK_COKELAT", "Daun",
                "Bercak cokelat kehitaman melingkar (nekrosis) pada permukaan daun (Gejala Bercak Daun / Alternaria)",
                "PenyakitBercakDaun", "bercak cokelat", "kehitaman", "melingkar", "bercak daun", "bintik hitam", "alternaria"),
        new SymptomOption("SYM_BOTRYTIS_KAPANG", "Kuntum Bunga",
                "Bintik busuk berair pada kelopak bunga tertutup lapisan jamur/kapang abu-abu (Gejala Botrytis)",
                "PenyakitBotrytis", "busuk berair", "kapang abu", "jamur abu", "kelopak bunga", "botrytis", "busuk bunga"),
        new SymptomOption("SYM_BUSUK_AKAR", "Akar & Daun Bawah",
                "Tanaman layu mendadak, daun menguning dari bawah, akar berwarna hitam dan lembek (Gejala Busuk Akar / Fusarium)",
                "PenyakitBusukAkar", "layu mendadak", "menguning", "akar hitam", "akar lembek", "busuk akar", "fusarium"),
        new SymptomOption("SYM_BUSUK_BATANG", "Pangkal Batang",
                "Pangkal batang menghitam, berlendir, lembek, dan tanaman mudah roboh (Gejala Busuk Batang / Rhizoctonia)",
                "PenyakitBusukBatang", "pangkal batang", "menghitam", "berlendir", "roboh", "busuk batang", "rhizoctonia"),
        new SymptomOption("SYM_KARAT_ORANYE", "Bawah Daun",
                "Bintil-bintil tepung berwarna oranye atau cokelat karat di bagian bawah daun (Gejala Karat Daun / Puccinia)",
                "PenyakitKaratDaun", "bintil", "tepung", "oranye", "cokelat karat", "karat daun", "puccinia")
    );

    public List<SymptomOption> getAllSymptomOptions() {
        return ONTOLOGY_SYMPTOMS;
    }

    public List<DiagnosisResult> diagnose(Plant plant, List<String> selectedSymptomCodes, String freeTextNotes, String envCondition) {
        Map<String, Pest> allPests = diseaseRepository.findAllPestsMap();
        Map<String, Disease> allDiseases = diseaseRepository.findAllDiseasesMap();

        Set<String> plantPestIds = new LinkedHashSet<>();
        Set<String> plantDiseaseIds = new LinkedHashSet<>();
        if (plant != null) {
            for (Pest p : plant.getHamaList()) {
                plantPestIds.add(p.getId());
            }
            for (Disease d : plant.getPenyakitList()) {
                plantDiseaseIds.add(d.getId());
            }
        }

        Set<String> codes = new LinkedHashSet<>();
        if (selectedSymptomCodes != null) {
            for (String c : selectedSymptomCodes) {
                if (c != null && !c.trim().isEmpty()) {
                    codes.add(c.trim());
                }
            }
        }
        String notesLower = freeTextNotes != null ? freeTextNotes.trim().toLowerCase(Locale.ROOT) : "";
        String envLower = envCondition != null ? envCondition.trim().toLowerCase(Locale.ROOT) : "";

        Map<String, Integer> threatScores = new LinkedHashMap<>();
        Map<String, List<String>> matchedReasons = new LinkedHashMap<>();

        for (SymptomOption opt : ONTOLOGY_SYMPTOMS) {
            boolean matchedByCheckbox = codes.contains(opt.getCode()) || codes.contains(opt.getTargetThreatId());
            boolean matchedByText = false;
            if (!notesLower.isEmpty()) {
                for (String kw : opt.getKeywords()) {
                    if (notesLower.contains(kw.toLowerCase(Locale.ROOT))) {
                        matchedByText = true;
                        break;
                    }
                }
            }

            if (matchedByCheckbox || matchedByText) {
                String tid = opt.getTargetThreatId();
                int pts = matchedByCheckbox ? 55 : 40;
                threatScores.put(tid, threatScores.getOrDefault(tid, 0) + pts);
                matchedReasons.computeIfAbsent(tid, k -> new ArrayList<>()).add(opt.getLabel());
            }
        }

        // Environmental factor correlation based on ontology definitions
        if (!envLower.isEmpty()) {
            if (envLower.contains("lembap") || envLower.contains("basah") || envLower.contains("sering disiram") || envLower.contains("hujan")) {
                addEnvBoost(threatScores, matchedReasons, "PenyakitBusukAkar", 15, "Kondisi media terlalu basah/lembap memicu jamur Fusarium oxysporum");
                addEnvBoost(threatScores, matchedReasons, "PenyakitBotrytis", 15, "Kelembapan udara tinggi memicu spora Botrytis cinerea pada bunga");
                addEnvBoost(threatScores, matchedReasons, "PenyakitBusukBatang", 12, "Genangan air di sekitar pangkal batang memicu Rhizoctonia solani");
                addEnvBoost(threatScores, matchedReasons, "PenyakitBercakDaun", 10, "Daun yang lembap memicu jamur Alternaria sp.");
            } else if (envLower.contains("kering") || envLower.contains("panas") || envLower.contains("terik")) {
                addEnvBoost(threatScores, matchedReasons, "HamaTungauMerah", 15, "Udara panas dan kering mempercepat siklus hidup Tetranychus urticae (Tungau Merah)");
                addEnvBoost(threatScores, matchedReasons, "HamaThrips", 12, "Cuaca panas kering mendukung perkembangan populasi Thrips parvispinus");
            }
        }

        List<DiagnosisResult> results = new ArrayList<>();

        for (Map.Entry<String, Integer> entry : threatScores.entrySet()) {
            String threatId = entry.getKey();
            int rawScore = entry.getValue();
            List<String> reasons = matchedReasons.getOrDefault(threatId, new ArrayList<>());

            // Require at least one actual symptom match (not just environmental hint)
            if (rawScore < 30) {
                continue;
            }

            boolean linkedToPlant = plant == null
                    || plantPestIds.contains(threatId)
                    || plantDiseaseIds.contains(threatId);

            int finalScore = linkedToPlant ? Math.min(98, rawScore + 30) : Math.min(75, rawScore);

            if (allPests.containsKey(threatId)) {
                Pest pest = allPests.get(threatId);
                DiagnosisResult dr = new DiagnosisResult();
                dr.setThreatId(threatId);
                dr.setMatchedThreat(pest.getName());
                dr.setThreatType("Hama Tanaman (:" + threatId + ")");
                dr.setScientificName(pest.getSpecies());
                dr.setAttackedPart(pest.getAttackedPart());
                dr.setSymptoms(pest.getSymptoms());
                dr.setControl(pest.getControl());
                dr.setSeverity(pest.getSeverity());
                dr.setMatchScore(finalScore);
                dr.setDirectlyLinkedToPlant(linkedToPlant);
                dr.setMatchedSymptoms(reasons);

                String plantContext = (plant != null)
                        ? (linkedToPlant
                            ? "Dalam ontologi FloraSense, individual :" + plant.getId() + " (" + plant.getNamaLokal() + ") memiliki relasi langsung :terserangHama dengan :" + threatId + "."
                            : "Dalam ontologi FloraSense, gejala cocok dengan :" + threatId + ", meskipun hama ini bukan ancaman primer yang tercatat langsung pada :" + plant.getId() + ".")
                        : "Gejala yang dipilih sesuai dengan data properti :GejalaHama pada individual :" + threatId + ".";
                dr.setExplanation(plantContext + " Spesies penyebab: " + pest.getSpecies() + " yang menyerang " + pest.getAttackedPart() + ".");
                results.add(dr);
            } else if (allDiseases.containsKey(threatId)) {
                Disease dis = allDiseases.get(threatId);
                DiagnosisResult dr = new DiagnosisResult();
                dr.setThreatId(threatId);
                dr.setMatchedThreat(dis.getName());
                dr.setThreatType("Penyakit Patogen (:" + threatId + ")");
                dr.setScientificName(dis.getPathogen());
                dr.setAttackedPart(dis.getAttackedPart());
                dr.setSymptoms(dis.getSymptoms());
                dr.setControl(dis.getControl());
                dr.setSeverity(dis.getSeverity());
                dr.setMatchScore(finalScore);
                dr.setDirectlyLinkedToPlant(linkedToPlant);
                dr.setMatchedSymptoms(reasons);

                String plantContext = (plant != null)
                        ? (linkedToPlant
                            ? "Dalam ontologi FloraSense, individual :" + plant.getId() + " (" + plant.getNamaLokal() + ") memiliki relasi langsung :terkenaPenyakit dengan :" + threatId + "."
                            : "Dalam ontologi FloraSense, gejala cocok dengan :" + threatId + ", meskipun penyakit ini bukan ancaman primer yang tercatat langsung pada :" + plant.getId() + ".")
                        : "Gejala yang dipilih sesuai dengan data properti :GejalaPenyakit pada individual :" + threatId + ".";
                dr.setExplanation(plantContext + " Patogen penyebab: " + dis.getPathogen() + " yang menginfeksi " + dis.getAttackedPart() + ".");
                results.add(dr);
            }
        }

        results.sort((a, b) -> {
            if (a.isDirectlyLinkedToPlant() != b.isDirectlyLinkedToPlant()) {
                return a.isDirectlyLinkedToPlant() ? -1 : 1;
            }
            return Integer.compare(b.getMatchScore(), a.getMatchScore());
        });

        return results;
    }

    private void addEnvBoost(Map<String, Integer> scores, Map<String, List<String>> reasons,
                             String threatId, int boost, String reasonText) {
        if (scores.containsKey(threatId)) {
            scores.put(threatId, scores.get(threatId) + boost);
            reasons.computeIfAbsent(threatId, k -> new ArrayList<>()).add(reasonText);
        }
    }
}
