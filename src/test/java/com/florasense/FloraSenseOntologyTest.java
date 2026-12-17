package com.florasense;

import com.florasense.config.OntologyLoader;
import com.florasense.model.CareGuide;
import com.florasense.model.DiagnosisResult;
import com.florasense.model.Plant;
import com.florasense.service.CareService;
import com.florasense.service.DiagnosisService;
import com.florasense.service.PlantService;
import com.florasense.service.SearchService;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.apache.jena.rdf.model.Model;

public class FloraSenseOntologyTest {

    private final PlantService plantService = new PlantService();
    private final SearchService searchService = new SearchService();
    private final CareService careService = new CareService();
    private final DiagnosisService diagnosisService = new DiagnosisService();

    public static void main(String[] args) {
        FloraSenseOntologyTest suite = new FloraSenseOntologyTest();
        System.out.println("=== RUNNING FLORASENSE SEMANTIC WEB VERIFICATION SUITE ===");
        suite.testOntologyLoadsAndHasTriples();
        System.out.println("[PASS] 1. testOntologyLoadsAndHasTriples");
        suite.testAll63PrimaryPlantsLoadedAndHaveValidImages();
        System.out.println("[PASS] 2. testAll63PrimaryPlantsLoadedAndHaveValidImages");
        suite.testAll63TargetPromptAliasesResolve();
        System.out.println("[PASS] 3. testAll63TargetPromptAliasesResolve");
        suite.testSemanticSearchRequiredQueries();
        System.out.println("[PASS] 4. testSemanticSearchRequiredQueries");
        suite.testCareGuideAndDiagnosisServices();
        System.out.println("[PASS] 5. testCareGuideAndDiagnosisServices");
        System.out.println("=== ALL 5 TEST SUITES PASSED SUCCESSFULLY ===");
    }

    public void testOntologyLoadsAndHasTriples() {
        Model model = OntologyLoader.loadOntology();
        assertNotNull(model, "Ontology model should not be null");
        assertTrue(model.size() > 1500, "Ontology should contain more than 1500 RDF statements");
        Map<String, Integer> stats = OntologyLoader.getOntologyStatistics();
        assertTrue(stats.get("totalClasses") >= 50, "Ontology should contain at least 50 OWL classes");
        assertTrue(stats.get("totalIndividuals") >= 140, "Ontology should contain at least 140 NamedIndividuals");
    }

    public void testAll63PrimaryPlantsLoadedAndHaveValidImages() {
        List<Plant> plants = plantService.getAllPlants();
        assertEquals(63, plants.size(), "Ontology should return exact 63 primary plant individuals");

        Path webappDir = Paths.get("src", "main", "webapp");
        for (Plant p : plants) {
            assertNotNull(p.getId(), "Plant ID must not be null");
            assertNotNull(p.getNamaLokal(), "Nama lokal must not be null for " + p.getId());
            assertTrue(!p.getNamaLokal().trim().isEmpty(), "Nama lokal must not be empty for " + p.getId());
            assertNotNull(p.getNamaIlmiah(), "Nama ilmiah must not be null for " + p.getId());
            assertNotNull(p.getKelompok(), "Kelompok must not be null for " + p.getId());
            assertNotNull(p.getImage(), "Image path must not be null for " + p.getId());
            assertTrue(!p.getImage().trim().isEmpty(), "Image path must not be empty for " + p.getId());

            Path imageFile = webappDir.resolve(p.getImage().replace('/', java.io.File.separatorChar));
            assertTrue(Files.isRegularFile(imageFile), "Image file must exist on disk for " + p.getId() + ": " + imageFile);
            try {
                assertTrue(Files.size(imageFile) > 5000, "Image file must be a non-empty valid JPEG for " + p.getId());
            } catch (Exception e) {
                throw new AssertionError("Failed checking image file size for " + p.getId(), e);
            }
        }
    }

    public void testAll63TargetPromptAliasesResolve() {
        String[] promptIds = {
            // Alpinia (4)
            "AlpiniaGalanga", "AlpiniaAnderae", "AlpiniaZerumbet", "AlpiniaPurpurata",
            // Anggrek (6)
            "AnggrekVanda", "AnggrekTebu", "AnggrekSpathoglottis", "AnggrekPhalaenopsis", "AnggrekDendrobium", "AnggrekBulan",
            // Anthurium (8)
            "Anthurium_jenmanii", "AnthuriumRegale", "AnthuriumClarinervium", "AnthuriumWarocqueanum",
            "AnthuriumHookeri", "AnthuriumCrystallinum", "AnthuriumScherzerianum", "AnthuriumAndraeanum",
            // Anyelir (4)
            "AnyelirTaman", "AnyelirMini", "AnyelirSpray", "AnyelirStandar",
            // Gerbera (3)
            "GerberaSpider", "GerberaMiniature", "GerberaStandard",
            // Gladiol (3)
            "GladiolusNanus", "GladiolusPrimulinus", "GladiolusGrandiflorus",
            // Krisan (10)
            "KrisanSingle", "KrisanSpoon", "KrisanReflex", "KrisanIncurve", "KrisanDekoratif",
            "KrisanSpider", "KrisanAnemon", "KrisanPompon", "KrisanSpray", "KrisanStandar",
            // Lili (6)
            "CallaLily", "TigerLily", "EasterLily", "TrumpetLily", "OrientalLily", "AsiaticLily",
            // Mawar Modern (7)
            "ShrubRose", "ClimbingRose", "MiniatureRose", "PolyanthaRose", "GrandifloraRose", "FloribundaRose", "HybridTeaRose",
            // Mawar Kuno (8)
            "HybridPerpetual", "BourbonRoses", "ChinaRoses", "MawarLumut", "Centifolia", "MawarGallica", "MawarDamask", "Alba",
            // Sedap Malam (4)
            "SedapMalamMini", "SedapMalamVariegata", "SedapMalamGanda", "SedapMalamTunggal"
        };
        assertEquals(63, promptIds.length, "Prompt target count must be 63");
        for (String pid : promptIds) {
            Plant found = plantService.getPlantById(pid);
            assertNotNull(found, "Plant must be resolvable by ID or alias: " + pid);
        }
    }

    public void testSemanticSearchRequiredQueries() {
        // 1. Bunga berwarna putih
        List<Plant> whiteFlowers = searchService.semanticSearch("Bunga berwarna putih");
        assertTrue(!whiteFlowers.isEmpty(), "Query 'Bunga berwarna putih' must return results");
        for (Plant p : whiteFlowers) {
            assertTrue(p.getWarna().toLowerCase().contains("putih") || p.getWarnaList().contains("Putih"),
                    "Result for 'Bunga berwarna putih' must actually have white color: " + p.getId());
        }

        // 2. Tanaman yang membutuhkan sedikit air
        List<Plant> lowWater = searchService.semanticSearch("Tanaman yang membutuhkan sedikit air");
        assertTrue(!lowWater.isEmpty(), "Query 'Tanaman yang membutuhkan sedikit air' must return results");
        for (Plant p : lowWater) {
            assertTrue("Penyiraman_Anthurium".equals(p.getPenyiramanId())
                    || "Penyiraman_Epifit".equals(p.getPenyiramanId())
                    || "Penyiraman_Umbi".equals(p.getPenyiramanId()),
                    "Low water plant should have low volume watering regime (150-300 ml): " + p.getId());
        }

        // 3. Bunga yang cocok di tempat teduh
        List<Plant> shadePlants = searchService.semanticSearch("Bunga yang cocok di tempat teduh");
        assertTrue(!shadePlants.isEmpty(), "Query 'Bunga yang cocok di tempat teduh' must return results");
        for (Plant p : shadePlants) {
            assertTrue("Cahaya_Teduh_Parsial".equals(p.getPencahayaanId()) || "Cahaya_Terang_Tanpa_Sinar".equals(p.getPencahayaanId()),
                    "Shade plant should require teduh parsial or terang tanpa sinar: " + p.getId());
        }

        // 4. Bunga yang memiliki aroma harum
        List<Plant> fragrantFlowers = searchService.semanticSearch("Bunga yang memiliki aroma harum");
        assertTrue(!fragrantFlowers.isEmpty(), "Query 'Bunga yang memiliki aroma harum' must return results");
        for (Plant p : fragrantFlowers) {
            assertTrue(p.getAroma().toLowerCase().contains("harum"),
                    "Fragrant plant must have Aroma=true: " + p.getId());
        }

        // 5. Jenis bunga mawar
        List<Plant> roses = searchService.semanticSearch("Jenis bunga mawar");
        assertEquals(15, roses.size(), "Query 'Jenis bunga mawar' must return all 15 Rose varieties (7 Modern + 8 Kuno)");

        // 6. Bunga yang rentan terhadap kutu daun
        List<Plant> aphidSusceptible = searchService.semanticSearch("Bunga yang rentan terhadap kutu daun");
        assertTrue(!aphidSusceptible.isEmpty(), "Query 'Bunga yang rentan terhadap kutu daun' must return results");
        for (Plant p : aphidSusceptible) {
            assertTrue(p.getHamaRingkas().toLowerCase().contains("kutu daun"),
                    "Plant must be linked to HamaKutuDaun: " + p.getId());
        }

        // 7. Anggrek yang memiliki warna ungu
        List<Plant> purpleOrchids = searchService.semanticSearch("Anggrek yang memiliki warna ungu");
        assertTrue(!purpleOrchids.isEmpty(), "Query 'Anggrek yang memiliki warna ungu' must return purple orchids");
        for (Plant p : purpleOrchids) {
            assertEquals("Anggrek", p.getKelompok(), "Must belong to Anggrek category: " + p.getId());
            assertTrue(p.getWarna().toLowerCase().contains("ungu") || p.getWarnaList().contains("Ungu"),
                    "Must have Ungu color: " + p.getId());
        }

        // 8. Tanaman yang membutuhkan banyak cahaya
        List<Plant> fullSun = searchService.semanticSearch("Tanaman yang membutuhkan banyak cahaya");
        assertTrue(!fullSun.isEmpty(), "Query 'Tanaman yang membutuhkan banyak cahaya' must return full-sun plants");
        for (Plant p : fullSun) {
            assertTrue("Cahaya_Matahari_Penuh".equals(p.getPencahayaanId()) || "CahayaMatahariFull".equals(p.getPencahayaanId()),
                    "Plant must require full sun: " + p.getId());
        }

        // 9. Extended Knowledge & Synonym Search Tests (colloquial, symptoms, media, propagation, size, uses)
        assertTrue(!searchService.semanticSearch("puspa pesona").isEmpty(), "Search 'puspa pesona' -> Anggrek Bulan");
        assertTrue(!searchService.semanticSearch("gelombang cinta").isEmpty(), "Search 'gelombang cinta' -> Anthurium Hookeri");
        assertTrue(!searchService.semanticSearch("kuping gajah beludru urat putih").isEmpty(), "Search 'kuping gajah beludru urat putih'");
        assertTrue(!searchService.semanticSearch("tanaman dengan media pakis cacah").isEmpty(), "Search 'tanaman dengan media pakis cacah'");
        assertTrue(!searchService.semanticSearch("bunga potong untuk buket").isEmpty(), "Search 'bunga potong untuk buket'");
        assertTrue(!searchService.semanticSearch("perbanyakan dengan stek batang").isEmpty(), "Search 'perbanyakan dengan stek batang'");
        assertTrue(!searchService.semanticSearch("tanaman hias ukuran kecil untuk pot kecil").isEmpty(), "Search 'tanaman hias ukuran kecil untuk pot kecil'");
        assertTrue(!searchService.semanticSearch("penyakit busuk akar fusarium").isEmpty(), "Search 'penyakit busuk akar fusarium'");
        assertTrue(!searchService.semanticSearch("mawar untuk parfum minyak mawar").isEmpty(), "Search 'mawar untuk parfum minyak mawar'");
        assertTrue(!searchService.semanticSearch("kecombrang honje merah").isEmpty(), "Search 'kecombrang honje merah'");
    }

    public void testCareGuideAndDiagnosisServices() {
        CareGuide guide = careService.getCareGuideForPlant("AnggrekBulan");
        assertNotNull(guide, "CareGuide for AnggrekBulan must not be null");
        assertEquals("2 kali/hari", guide.getWateringFrequency(), "Watering frequency for AnggrekBulan");
        assertEquals("200 ml", guide.getWateringVolume(), "Watering volume for AnggrekBulan");
        assertNotNull(guide.getLightingDuration(), "Lighting duration");
        assertNotNull(guide.getTemperatureRange(), "Temperature range");
        assertNotNull(guide.getHumidityRange(), "Humidity range");

        List<DiagnosisResult> diagResults = diagnosisService.diagnose(
                "AnggrekBulan",
                Arrays.asList("SYM_KUTU_KERITING", "SYM_BUSUK_AKAR"),
                "",
                "lembap_basah"
        );
        assertTrue(!diagResults.isEmpty(), "Diagnosis should return matched ontology threats");
        assertTrue(diagResults.stream().anyMatch(r -> "HamaKutuDaun".equals(r.getThreatId())),
                "Diagnosis should identify HamaKutuDaun");
        assertTrue(diagResults.stream().anyMatch(r -> "PenyakitBusukAkar".equals(r.getThreatId())),
                "Diagnosis should identify PenyakitBusukAkar");

        List<DiagnosisResult> emptyDiag = diagnosisService.diagnose("AnggrekBulan", Collections.emptyList(), "", "");
        assertTrue(emptyDiag.isEmpty(), "Empty symptoms should return empty diagnosis results");
    }

    private static void assertNotNull(Object obj, String msg) {
        if (obj == null) {
            throw new AssertionError(msg);
        }
    }

    private static void assertTrue(boolean cond, String msg) {
        if (!cond) {
            throw new AssertionError(msg);
        }
    }

    private static void assertEquals(Object expected, Object actual, String msg) {
        if (expected == null ? actual != null : !expected.equals(actual)) {
            throw new AssertionError(msg + " - expected: " + expected + ", actual: " + actual);
        }
    }
}
