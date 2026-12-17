package com.florasense.repository;

import com.florasense.config.OntologyConfig;
import com.florasense.config.OntologyLoader;
import com.florasense.model.Disease;
import com.florasense.model.Pest;
import com.florasense.model.Plant;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.jena.query.Query;
import org.apache.jena.query.QueryExecution;
import org.apache.jena.query.QueryExecutionFactory;
import org.apache.jena.query.QueryFactory;
import org.apache.jena.query.QuerySolution;
import org.apache.jena.query.ResultSet;
import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.RDFNode;

public class PlantRepository {

    private static final String NS = OntologyConfig.ONTOLOGY_NAMESPACE;
    private static final String RDF_NS = OntologyConfig.RDF_NAMESPACE;
    private static final String RDFS_NS = OntologyConfig.RDFS_NAMESPACE;
    private static final String OWL_NS = OntologyConfig.OWL_NAMESPACE;

    private static final AtomicBoolean IMAGES_SYNCHRONIZED = new AtomicBoolean(false);
    private static volatile List<Plant> cachedAllPlants;

    // Comprehensive full-text & semantic knowledge corpus per plant ID (built from OWL + rich Indonesian/English botanical thesaurus)
    private static final Map<String, String> PLANT_SEARCH_CORPUS = new ConcurrentHashMap<>();

    // Canonical mapping from OWL individual ID to its category display name, katalog folder, and source image path
    private static final Map<String, ImageMapping> IMAGE_MAP = new LinkedHashMap<>();
    // Alias IDs (e.g., prompt ID vs OWL ID) so both URLs/lookups resolve cleanly
    private static final Map<String, String> ID_ALIASES = new HashMap<>();

    // Extra rich botanical synonyms & knowledge keywords per individual ID
    private static final Map<String, String> EXTRA_PLANT_KNOWLEDGE = new HashMap<>();

    public static class ImageMapping {
        public final String owlId;
        public final String categoryLabel;
        public final String katalogPath;
        public final String legacyImagesPath;

        public ImageMapping(String owlId, String categoryLabel, String katalogPath, String legacyImagesPath) {
            this.owlId = owlId;
            this.categoryLabel = categoryLabel;
            this.katalogPath = katalogPath;
            this.legacyImagesPath = legacyImagesPath;
        }
    }

    static {
        // 1. Alpinia (4)
        registerImage("AlpiniaGalanga", "Alpinia", "assets/images/katalog/alpinia/AlpiniaGalanga.jpg", "images/Alpinia/AlpiniaGalanga.jpg");
        registerImage("AlpiniaSanderae", "Alpinia", "assets/images/katalog/alpinia/AlpiniaSanderae.jpg", "images/Alpinia/AlpiniaAnderae.jpg", "AlpiniaAnderae");
        registerImage("AlpiniaZerumbet", "Alpinia", "assets/images/katalog/alpinia/AlpiniaZerumbet.jpg", "images/Alpinia/AlpiniaZerumbet.jpg");
        registerImage("AlpiniaPurpurata", "Alpinia", "assets/images/katalog/alpinia/AlpiniaPurpurata.jpg", "images/Alpinia/AlpiniaPurpurata.jpg");

        // 2. Anggrek (6)
        registerImage("AnggrekVanda", "Anggrek", "assets/images/katalog/anggrek/AnggrekVanda.jpg", "images/Anggrek/AnggrekVanda.jpg");
        registerImage("AnggrekTebu", "Anggrek", "assets/images/katalog/anggrek/AnggrekTebu.jpg", "images/Anggrek/AnggrekTebu.jpg");
        registerImage("AnggrekSpathoglottis", "Anggrek", "assets/images/katalog/anggrek/AnggrekSpathoglottis.jpg", "images/Anggrek/AnggrekSpathoglottis.jpg");
        registerImage("AnggrekPhalaenopsis", "Anggrek", "assets/images/katalog/anggrek/AnggrekPhalaenopsis.jpg", "images/Anggrek/AnggrekBulan.jpg");
        registerImage("AnggrekDendrobium", "Anggrek", "assets/images/katalog/anggrek/AnggrekDendrobium.jpg", "images/Anggrek/AnggrekDendrobium.jpeg");
        registerImage("AnggrekBulan", "Anggrek", "assets/images/katalog/anggrek/AnggrekBulan.jpg", "images/Anggrek/AnggrekPhalaenopsis.jpg");

        // 3. Anthurium (8)
        registerImage("AnthuriumJenmanii", "Anthurium", "assets/images/katalog/anthurium/Anthurium_jenmanii.jpg", "images/Anthurium/Anthurium_jenmanii.jpeg", "Anthurium_jenmanii");
        registerImage("AnthuriumRegale", "Anthurium", "assets/images/katalog/anthurium/AnthuriumRegale.jpg", "images/Anthurium/AnthuriumRegale.jpeg");
        registerImage("AnthuriumClarinervium", "Anthurium", "assets/images/katalog/anthurium/AnthuriumClarinervium.jpg", "images/Anthurium/AnthuriumClarinervium.jpeg");
        registerImage("AnthuriumWarocqueanum", "Anthurium", "assets/images/katalog/anthurium/AnthuriumWarocqueanum.jpg", "images/Anthurium/AnthuriumWarocqueanum.jpeg");
        registerImage("AnthuriumHookeri", "Anthurium", "assets/images/katalog/anthurium/AnthuriumHookeri.jpg", "images/Anthurium/AnthuriumHookeri.jpeg");
        registerImage("AnthuriumCrystallinum", "Anthurium", "assets/images/katalog/anthurium/AnthuriumCrystallinum.jpg", "images/Anthurium/AnthuriumCrystallinum.jpeg");
        registerImage("AnthuriumScherzerianum", "Anthurium", "assets/images/katalog/anthurium/AnthuriumScherzerianum.jpg", "images/Anthurium/AnthuriumScherzerianum.jpeg");
        registerImage("AnthuriumAndraeanum", "Anthurium", "assets/images/katalog/anthurium/AnthuriumAndraeanum.jpg", "images/Anthurium/AnthuriumAndraeanum.jpeg");

        // 4. Anyelir (4)
        registerImage("AnyelirTaman", "Anyelir", "assets/images/katalog/anyelir/AnyelirTaman.jpg", "images/Anyelir/AnyelirTaman.jpeg");
        registerImage("AnyelirMini", "Anyelir", "assets/images/katalog/anyelir/AnyelirMini.jpg", "images/Anyelir/AnyelirMini.jpeg");
        registerImage("AnyelirSpray", "Anyelir", "assets/images/katalog/anyelir/AnyelirSpray.jpg", "images/Anyelir/AnyelirSpray.jpeg");
        registerImage("AnyelirStandar", "Anyelir", "assets/images/katalog/anyelir/AnyelirStandar.jpg", "images/Anyelir/AnyelirStandar.jpeg");

        // 5. Gerbera (3)
        registerImage("GerberaSpider", "Gerbera", "assets/images/katalog/gerbera/GerberaSpider.jpg", "images/Gerbera/GerberaSpider.jpeg");
        registerImage("GerberaMiniature", "Gerbera", "assets/images/katalog/gerbera/GerberaMiniature.jpg", "images/Gerbera/GerberaMiniature.jpeg");
        registerImage("GerberaStandard", "Gerbera", "assets/images/katalog/gerbera/GerberaStandard.jpg", "images/Gerbera/GerberaStandard.jpeg", "GerberaStandar");

        // 6. Gladiol (3)
        registerImage("GladiolusNanus", "Gladiol", "assets/images/katalog/gladiol/GladiolusNanus.jpg", "images/Gladiol/GladiolusNanus.jpeg");
        registerImage("GladiolusPrimulinus", "Gladiol", "assets/images/katalog/gladiol/GladiolusPrimulinus.jpg", "images/Gladiol/GladiolusPrimulinus.jpeg");
        registerImage("GladiolusGrandiflorus", "Gladiol", "assets/images/katalog/gladiol/GladiolusGrandiflorus.jpg", "images/Gladiol/GladiolusGrandiflorus.jpeg");

        // 7. Krisan (10)
        registerImage("KrisanSingle", "Krisan", "assets/images/katalog/krisan/KrisanSingle.jpg", "images/Krisan/KrisanSingle.jpeg");
        registerImage("KrisanSpoon", "Krisan", "assets/images/katalog/krisan/KrisanSpoon.jpg", "images/Krisan/KrisanSpoon.jpeg");
        registerImage("KrisanReflex", "Krisan", "assets/images/katalog/krisan/KrisanReflex.jpg", "images/Krisan/KrisanReflex.jpeg");
        registerImage("KrisanIncurve", "Krisan", "assets/images/katalog/krisan/KrisanIncurve.jpg", "images/Krisan/KrisanIncurve.jpeg");
        registerImage("KrisanDekoratif", "Krisan", "assets/images/katalog/krisan/KrisanDekoratif.jpg", "images/Krisan/KrisanDekoratif.jpeg");
        registerImage("KrisanSpider", "Krisan", "assets/images/katalog/krisan/KrisanSpider.jpg", "images/Krisan/KrisanSpider.jpeg");
        registerImage("KrisanAnemon", "Krisan", "assets/images/katalog/krisan/KrisanAnemon.jpg", "images/Krisan/KrisanAnemon.jpeg");
        registerImage("KrisanPompon", "Krisan", "assets/images/katalog/krisan/KrisanPompon.jpg", "images/Krisan/KrisanPompon.jpeg");
        registerImage("KrisanSpray", "Krisan", "assets/images/katalog/krisan/KrisanSpray.jpg", "images/Krisan/KrisanSpray.jpeg");
        registerImage("KrisanStandar", "Krisan", "assets/images/katalog/krisan/KrisanStandar.jpg", "images/Krisan/KrisanStandar.jpeg");

        // 8. Lili (6)
        registerImage("CallaLily", "Lili", "assets/images/katalog/lily/CallaLily.jpg", "images/Lili/CallaLily.jpeg");
        registerImage("TigerLily", "Lili", "assets/images/katalog/lily/TigerLily.jpg", "images/Lili/TigerLily.jpeg");
        registerImage("EasterLily", "Lili", "assets/images/katalog/lily/EasterLily.jpg", "images/Lili/EasterLily.jpeg");
        registerImage("TrumpetLily", "Lili", "assets/images/katalog/lily/TrumpetLily.jpg", "images/Lili/TrumpetLily.jpeg");
        registerImage("OrientalLily", "Lili", "assets/images/katalog/lily/OrientalLily.jpg", "images/Lili/OrientalLily.jpeg");
        registerImage("AsiaticLily", "Lili", "assets/images/katalog/lily/AsiaticLily.jpg", "images/Lili/AsiaticLily.jpeg");

        // 9. Mawar Modern (7)
        registerImage("ShrubRose", "Mawar Modern", "assets/images/katalog/mawar/ShrubRose.jpg", "images/Mawar_Modern/ShrubRose.jpeg");
        registerImage("ClimbingRose", "Mawar Modern", "assets/images/katalog/mawar/ClimbingRose.jpg", "images/Mawar_Modern/ClimbingRose.jpeg");
        registerImage("MiniatureRose", "Mawar Modern", "assets/images/katalog/mawar/MiniatureRose.jpg", "images/Mawar_Modern/MiniatureRose.jpeg");
        registerImage("PolyanthaRose", "Mawar Modern", "assets/images/katalog/mawar/PolyanthaRose.jpg", "images/Mawar_Modern/PolyanthaRose.jpeg");
        registerImage("GrandifloraRose", "Mawar Modern", "assets/images/katalog/mawar/GrandifloraRose.jpg", "images/Mawar_Modern/GrandifloraRose.jpeg");
        registerImage("FloribundaRose", "Mawar Modern", "assets/images/katalog/mawar/FloribundaRose.jpg", "images/Mawar_Modern/FloribundaRose.jpeg");
        registerImage("HybridTeaRose", "Mawar Modern", "assets/images/katalog/mawar/HybridTeaRose.jpg", "images/Mawar_Modern/HybridTeaRose.jpeg");

        // 10. Mawar Kuno (8)
        registerImage("HybridPerpetual", "Mawar Kuno", "assets/images/katalog/mawar/HybridPerpetual.jpg", "images/Mawar_Kuno/HybridPerpetual.jpeg");
        registerImage("BourbonRose", "Mawar Kuno", "assets/images/katalog/mawar/BourbonRoses.jpg", "images/Mawar_Kuno/BourbonRoses.jpeg", "BourbonRoses");
        registerImage("ChinaRose", "Mawar Kuno", "assets/images/katalog/mawar/ChinaRoses.jpg", "images/Mawar_Kuno/ChinaRoses.jpeg", "ChinaRoses");
        registerImage("MossRose", "Mawar Kuno", "assets/images/katalog/mawar/MawarLumut.jpg", "images/Mawar_Kuno/MawarLumut.jpeg", "MawarLumut");
        registerImage("CentifoliaRose", "Mawar Kuno", "assets/images/katalog/mawar/Centifolia.jpg", "images/Mawar_Kuno/Centifolia.jpeg", "Centifolia");
        registerImage("GallicaRose", "Mawar Kuno", "assets/images/katalog/mawar/MawarGallica.jpg", "images/Mawar_Kuno/MawarGallica.jpeg", "MawarGallica");
        registerImage("DamaskRose", "Mawar Kuno", "assets/images/katalog/mawar/MawarDamask.jpg", "images/Mawar_Kuno/MawarDamask.jpeg", "MawarDamask");
        registerImage("AlbaRose", "Mawar Kuno", "assets/images/katalog/mawar/Alba.jpg", "images/Mawar_Kuno/Alba.jpeg", "Alba");

        // 11. Sedap Malam (4)
        registerImage("SedapMalamMini", "Sedap Malam", "assets/images/katalog/sedap_malam/SedapMalamMini.jpg", "images/Sedap_Malam/SedapMalamMini.jpeg");
        registerImage("SedapMalamVariegata", "Sedap Malam", "assets/images/katalog/sedap_malam/SedapMalamVariegata.jpg", "images/Sedap_Malam/SedapMalamVariegata.jpeg");
        registerImage("SedapMalamGanda", "Sedap Malam", "assets/images/katalog/sedap_malam/SedapMalamGanda.jpg", "images/Sedap_Malam/SedapMalamGanda.jpeg");
        registerImage("SedapMalamTunggal", "Sedap Malam", "assets/images/katalog/sedap_malam/SedapMalamTunggal.jpg", "images/Sedap_Malam/SedapMalamTunggal.jpeg");

        // Populate extra botanical knowledge & colloquial Indonesian/English vocabulary per plant
        initExtraPlantKnowledge();
    }

    private static void initExtraPlantKnowledge() {
        // Alpinia
        EXTRA_PLANT_KNOWLEDGE.put("AlpiniaGalanga", "lengkuas laos galangal rimpang rempah temu-temuan jahe-jahean zingiberaceae tinggi 1-2 meter malai putih kehijauan tanaman rimpang");
        EXTRA_PLANT_KNOWLEDGE.put("AlpiniaSanderae", "alpinia sanderae alpinia anderae sanderiana jahe belang lengkuas belang daun garis perak putih hijau variegata variegated ginger foliage");
        EXTRA_PLANT_KNOWLEDGE.put("AlpiniaZerumbet", "jahe cangkang shell ginger bunga kerang menggantung daun variegata kuning hijau harum rimpang tropis");
        EXTRA_PLANT_KNOWLEDGE.put("AlpiniaPurpurata", "bunga honje kecombrang hias red ginger jahe merah kerucut merah menyala tropis pagar taman");

        // Anggrek
        EXTRA_PLANT_KNOWLEDGE.put("AnggrekBulan", "puspa pesona bunga nasional indonesia moon orchid moth orchid phalaenopsis amabilis kupu-kupu putih bersih epifit pakis tempel pohon");
        EXTRA_PLANT_KNOWLEDGE.put("AnggrekPhalaenopsis", "phalaenopsis hibrida anggrek bulan hibrida corak polkadot kuning merah ungu lipstick belang epifit indoor meja");
        EXTRA_PLANT_KNOWLEDGE.put("AnggrekDendrobium", "dendro dendrobium anggrek batang beruas pseudobulb tangkai panjang tahan lama potong ungu putih kuning mudah dirawat");
        EXTRA_PLANT_KNOWLEDGE.put("AnggrekVanda", "vanda anggrek gantung akar gantung udara biru ungu totol matahari penuh kelembapan tinggi");
        EXTRA_PLANT_KNOWLEDGE.put("AnggrekTebu", "anggrek macan anggrek harimau anggrek raksasa terbesar di dunia grammatophyllum speciosum tiger orchid giant orchid kuning bintik cokelat batang seperti tebu");
        EXTRA_PLANT_KNOWLEDGE.put("AnggrekSpathoglottis", "anggrek tanah anggrek kebun spathoglottis plicata ground orchid terestrial daun berlipat plicate ungu magenta sangat mudah");

        // Anthurium
        EXTRA_PLANT_KNOWLEDGE.put("AnthuriumAndraeanum", "anthurium bunga kuping gajah bunga flamingo flower tailflower seludang spatha merah mengilap spadiks kuning potong");
        EXTRA_PLANT_KNOWLEDGE.put("AnthuriumScherzerianum", "anthurium flamingo ekor babi pigtail anthurium spadiks melingkar spiral keriting oranye merah hati");
        EXTRA_PLANT_KNOWLEDGE.put("AnthuriumClarinervium", "kuping gajah daun beludru velvet cardboard anthurium bentuk hati cordate tulang daun urat putih perak kontras");
        EXTRA_PLANT_KNOWLEDGE.put("AnthuriumCrystallinum", "kuping gajah kristal crystal anthurium urat daun berkilau mengilap hijau tua");
        EXTRA_PLANT_KNOWLEDGE.put("AnthuriumMagnificum", "kuping gajah besar");
        EXTRA_PLANT_KNOWLEDGE.put("AnthuriumRegale", "anthurium regale raja anthurium kuping gajah raksasa jumbo daun besar urat tegas mewah");
        EXTRA_PLANT_KNOWLEDGE.put("AnthuriumWarocqueanum", "ratu anthurium queen anthurium kuping gajah lidah daun panjang menjuntai beludru gelap");
        EXTRA_PLANT_KNOWLEDGE.put("AnthuriumHookeri", "gelombang cinta anthurium sarang burung bird nest anthurium roset daun bergelombang tepi keriting populer");
        EXTRA_PLANT_KNOWLEDGE.put("AnthuriumJenmanii", "anthurium jenmanii anthurium jemani jenmani kobra mangkok daun tebal kaku roset tegas koleksi");

        // Anyelir
        EXTRA_PLANT_KNOWLEDGE.put("AnyelirStandar", "anyelir potong standard carnation dianthus caryophyllus satu bunga besar per tangkai kelopak bergerigi buket");
        EXTRA_PLANT_KNOWLEDGE.put("AnyelirSpray", "anyelir ranting anyelir cabang spray carnation banyak kuntum bunga per tangkai bicolor polos bercorak");
        EXTRA_PLANT_KNOWLEDGE.put("AnyelirMini", "anyelir kerdil anyelir mini dwarf carnation dianthus chinensis pendek pot kecil border taman");
        EXTRA_PLANT_KNOWLEDGE.put("AnyelirTaman", "sweet william anyelir taman dianthus barbatus gugusan bunga padat bergerombol wangi manis");

        // Gerbera
        EXTRA_PLANT_KNOWLEDGE.put("GerberaStandard", "gerbera besar gerbera standar hebras herbras transvaal daisy asteraceae bunga potong kelopak lebar simetris");
        EXTRA_PLANT_KNOWLEDGE.put("GerberaMiniature", "gerbera mini gerbera kecil germini hebras mini pot meja tangkai pendek kelopak padat");
        EXTRA_PLANT_KNOWLEDGE.put("GerberaSpider", "gerbera laba-laba spider gerbera kelopak panjang ramping tipis melengkung unik modern");

        // Gladiol
        EXTRA_PLANT_KNOWLEDGE.put("GladiolusGrandiflorus", "gladiol besar gladiolus hybridus sword lily bunga pedang daun pedang ensiform tangkai tinggi bertumpuk ajir bambu");
        EXTRA_PLANT_KNOWLEDGE.put("GladiolusNanus", "gladiol mini gladiol kerdil dwarf gladiolus butterfly gladiolus pendek kompak tahan angin");
        EXTRA_PLANT_KNOWLEDGE.put("GladiolusPrimulinus", "gladiol tudung primulinus hooded gladiolus kelopak atas melengkung menutupi putik kuning lembut");

        // Krisan
        EXTRA_PLANT_KNOWLEDGE.put("KrisanStandar", "krisan besar krisan standar seruni tunggal satu bunga besar per tangkai disbud chrysanthemum morifolium");
        EXTRA_PLANT_KNOWLEDGE.put("KrisanSpray", "krisan ranting krisan spray seruni cabang banyak bunga per tangkai buket");
        EXTRA_PLANT_KNOWLEDGE.put("KrisanDekoratif", "krisan hias krisan dekoratif decorative mum kelopak penuh berlapis padat populer");
        EXTRA_PLANT_KNOWLEDGE.put("KrisanPompon", "krisan kancing krisan bola krisan bulat pompon mum button mum mungil padat");
        EXTRA_PLANT_KNOWLEDGE.put("KrisanSpider", "krisan laba-laba spider mum kelopak pipa panjang menjuntai ujung melengkung");
        EXTRA_PLANT_KNOWLEDGE.put("KrisanAnemon", "krisan bantalan anemone mum pusat bunga menonjol seperti bantalan cushion");
        EXTRA_PLANT_KNOWLEDGE.put("KrisanSingle", "krisan tunggal single mum mirip bunga aster daisy pusat kuning terbuka");
        EXTRA_PLANT_KNOWLEDGE.put("KrisanSpoon", "krisan sendok spoon mum ujung kelopak melebar cekung seperti sendok");
        EXTRA_PLANT_KNOWLEDGE.put("KrisanIncurve", "krisan bola incurve mum kelopak melengkung menutup ke arah dalam");
        EXTRA_PLANT_KNOWLEDGE.put("KrisanReflex", "krisan melengkung luar reflex mum kelopak melengkung jatuh ke arah luar");

        // Lili
        EXTRA_PLANT_KNOWLEDGE.put("CallaLily", "cala lily calla lily bunga kala arum lily zantedeschia aethiopica corong putih anggun pernikahan");
        EXTRA_PLANT_KNOWLEDGE.put("EasterLily", "lily paskah lili paskah easter lily lilium longiflorum terompet putih bersih simbol kemurnian harum");
        EXTRA_PLANT_KNOWLEDGE.put("TrumpetLily", "lily terompet lili terompet trumpet lily aurelian terompet panjang menggantung wangi kuat");
        EXTRA_PLANT_KNOWLEDGE.put("OrientalLily", "lily harum lili oriental stargazer casablanca bunga besar bintang berbintik wangi semerbak");
        EXTRA_PLANT_KNOWLEDGE.put("AsiaticLily", "lily asia lili asiatic bunga menghadap atas warna cerah oranye merah kuning tidak beraroma mudah tumbuh");
        EXTRA_PLANT_KNOWLEDGE.put("TigerLily", "lily macan lili harimau tiger lily lilium lancifolium oranye bintik totol hitam kelopak melengkung ke belakang");

        // Mawar Modern
        EXTRA_PLANT_KNOWLEDGE.put("HybridTeaRose", "mawar potong mawar teh hibrida hybrid tea rose tangkai panjang kuncup runcing tinggi satu bunga besar buket valentine");
        EXTRA_PLANT_KNOWLEDGE.put("FloribundaRose", "mawar floribunda bunga bergerombol cluster lebat berbunga terus menerus taman");
        EXTRA_PLANT_KNOWLEDGE.put("GrandifloraRose", "mawar grandiflora silangan hybrid tea dan floribunda semak tinggi bunga besar bergerombol");
        EXTRA_PLANT_KNOWLEDGE.put("MiniatureRose", "mawar mini mawar kerdil miniature rose baby rose mungil pot kecil meja balkon");
        EXTRA_PLANT_KNOWLEDGE.put("ClimbingRose", "mawar rambat mawar merambat climbing rose rambler pergola pagar dinding gapura lengkung");
        EXTRA_PLANT_KNOWLEDGE.put("ShrubRose", "mawar semak mawar perdu shrub rose lanskap semak rimbun kokoh tahan penyakit mudah dirawat");
        EXTRA_PLANT_KNOWLEDGE.put("PolyanthaRose", "mawar polyantha bunga kecil sangat lebat bergerombol semak pendek pembatas taman");

        // Mawar Kuno
        EXTRA_PLANT_KNOWLEDGE.put("DamaskRose", "mawar damask rosa damascena mawar damaskus minyak mawar air mawar rose water parfum aroma paling wangi kuat");
        EXTRA_PLANT_KNOWLEDGE.put("CentifoliaRose", "mawar kubis mawar seratus kelopak cabbage rose provence rose rosa centifolia kelopak sangat tebal bulat");
        EXTRA_PLANT_KNOWLEDGE.put("GallicaRose", "mawar gallica mawar perancis french rose apothecary rose rosa gallica mawar eropa tertua merah ungu tua");
        EXTRA_PLANT_KNOWLEDGE.put("AlbaRose", "mawar putih kuno white rose of york rosa alba daun hijau kebiruan tahan dingin");
        EXTRA_PLANT_KNOWLEDGE.put("MossRose", "mawar lumut moss rose rosa muscosa kuncup dan tangkai tertutup bulu kelenjar seperti lumut harum");
        EXTRA_PLANT_KNOWLEDGE.put("ChinaRose", "mawar cina mawar tiongkok bengal rose rosa chinensis berbunga berulang sepanjang tahun tahan panas");
        EXTRA_PLANT_KNOWLEDGE.put("BourbonRose", "mawar bourbon rosa borboniana pulau reunion bunga cangkir penuh harum berbunga berulang");
        EXTRA_PLANT_KNOWLEDGE.put("HybridPerpetual", "mawar abadi hybrid perpetual rose nenek moyang mawar modern era victoria semak besar semi-remontant");

        // Sedap Malam
        EXTRA_PLANT_KNOWLEDGE.put("SedapMalamTunggal", "sedap malam biasa sedap malam tunggal single tuberose polianthes tuberosa wangi malam hari ekstrak parfum");
        EXTRA_PLANT_KNOWLEDGE.put("SedapMalamGanda", "sedap malam kelopak ganda double tuberose the pearl kelopak berlapis tebal bunga potong dekorasi");
        EXTRA_PLANT_KNOWLEDGE.put("SedapMalamMini", "sedap malam kerdil sedap malam mini dwarf tuberose tangkai pendek pot");
        EXTRA_PLANT_KNOWLEDGE.put("SedapMalamVariegata", "sedap malam variegata sedap malam daun belang garis putih krem hias daun dan bunga");
    }

    private static void registerImage(String owlId, String categoryLabel, String katalogPath, String legacyImagesPath, String... aliases) {
        IMAGE_MAP.put(owlId, new ImageMapping(owlId, categoryLabel, katalogPath, legacyImagesPath));
        ID_ALIASES.put(owlId.toLowerCase(Locale.ROOT), owlId);
        for (String alias : aliases) {
            ID_ALIASES.put(alias.toLowerCase(Locale.ROOT), owlId);
        }
    }

    public static Map<String, ImageMapping> getImageMappings() {
        return Collections.unmodifiableMap(IMAGE_MAP);
    }

    public static String resolveCanonicalId(String id) {
        if (id == null) {
            return null;
        }
        String trimmed = id.trim();
        String canonical = ID_ALIASES.get(trimmed.toLowerCase(Locale.ROOT));
        return canonical != null ? canonical : trimmed;
    }

    private static Path resolveExistingImageFile(Path webappRoot, String relPath) {
        Path p = webappRoot.resolve(relPath.replace('/', java.io.File.separatorChar));
        if (Files.isRegularFile(p)) {
            return p;
        }
        if (relPath.endsWith(".jpg")) {
            Path alt = webappRoot.resolve(relPath.substring(0, relPath.length() - 4).replace('/', java.io.File.separatorChar) + ".jpeg");
            if (Files.isRegularFile(alt)) return alt;
        } else if (relPath.endsWith(".jpeg")) {
            Path alt = webappRoot.resolve(relPath.substring(0, relPath.length() - 5).replace('/', java.io.File.separatorChar) + ".jpg");
            if (Files.isRegularFile(alt)) return alt;
        }
        return p;
    }

    public static void ensureCatalogImagesSynchronized() {
        if (IMAGES_SYNCHRONIZED.compareAndSet(false, true)) {
            try {
                Path webappRoot = Paths.get("src", "main", "webapp");
                if (!Files.isDirectory(webappRoot)) {
                    return;
                }
                for (ImageMapping mapping : IMAGE_MAP.values()) {
                    Path src = resolveExistingImageFile(webappRoot, mapping.legacyImagesPath);
                    Path dst = webappRoot.resolve(mapping.katalogPath.replace('/', java.io.File.separatorChar));
                    if (Files.isRegularFile(src)) {
                        Path parent = dst.getParent();
                        if (parent != null && !Files.exists(parent)) {
                            Files.createDirectories(parent);
                        }
                        if (!Files.exists(dst) || Files.size(dst) == 0) {
                            Files.copy(src, dst, StandardCopyOption.REPLACE_EXISTING);
                        }
                    }
                }
                Path defaultSrc = resolveExistingImageFile(webappRoot, "images/Anggrek/AnggrekPhalaenopsis.jpg");
                Path defaultDst = webappRoot.resolve(Paths.get("assets", "images", "katalog", "default.jpg"));
                if (Files.isRegularFile(defaultSrc) && (!Files.exists(defaultDst) || Files.size(defaultDst) == 0)) {
                    Files.copy(defaultSrc, defaultDst, StandardCopyOption.REPLACE_EXISTING);
                }
            } catch (Exception ignored) {
            }
        }
    }

    private static String resolveActiveImagePath(ImageMapping mapping) {
        if (mapping == null) {
            return "images/Anggrek/AnggrekPhalaenopsis.jpg";
        }
        Path webappRoot = Paths.get("src", "main", "webapp");
        if (Files.isDirectory(webappRoot)) {
            Path katalogFile = webappRoot.resolve(mapping.katalogPath.replace('/', java.io.File.separatorChar));
            if (Files.isRegularFile(katalogFile)) {
                try {
                    if (Files.size(katalogFile) > 0) {
                        return mapping.katalogPath;
                    }
                } catch (Exception ignored) {
                }
            }
            Path legacyFile = webappRoot.resolve(mapping.legacyImagesPath.replace('/', java.io.File.separatorChar));
            if (!Files.isRegularFile(legacyFile)) {
                if (mapping.legacyImagesPath.endsWith(".jpg")) {
                    String alt = mapping.legacyImagesPath.substring(0, mapping.legacyImagesPath.length() - 4) + ".jpeg";
                    if (Files.isRegularFile(webappRoot.resolve(alt.replace('/', java.io.File.separatorChar)))) {
                        return alt;
                    }
                } else if (mapping.legacyImagesPath.endsWith(".jpeg")) {
                    String alt = mapping.legacyImagesPath.substring(0, mapping.legacyImagesPath.length() - 5) + ".jpg";
                    if (Files.isRegularFile(webappRoot.resolve(alt.replace('/', java.io.File.separatorChar)))) {
                        return alt;
                    }
                }
            }
        }
        return mapping.legacyImagesPath;
    }

    public List<Plant> findAll() {
        if (cachedAllPlants != null) {
            return new ArrayList<>(cachedAllPlants);
        }
        synchronized (PlantRepository.class) {
            if (cachedAllPlants != null) {
                return new ArrayList<>(cachedAllPlants);
            }
            ensureCatalogImagesSynchronized();
            Model model = OntologyLoader.loadOntology();
            List<Plant> plants = loadAllPrimaryPlantsFromOntology(model);
            cachedAllPlants = Collections.unmodifiableList(plants);
            return new ArrayList<>(cachedAllPlants);
        }
    }

    private List<Plant> loadAllPrimaryPlantsFromOntology(Model model) {
        String sparql =
            "PREFIX : <" + NS + ">\n" +
            "PREFIX rdf: <" + RDF_NS + ">\n" +
            "PREFIX rdfs: <" + RDFS_NS + ">\n" +
            "PREFIX owl: <" + OWL_NS + ">\n" +
            "SELECT DISTINCT ?plant WHERE {\n" +
            "  ?plant a owl:NamedIndividual .\n" +
            "  ?plant rdf:type ?cls .\n" +
            "  ?cls rdfs:subClassOf* :JenisTanamanHias .\n" +
            "  ?plant :NamaLokal ?namaLokal .\n" +
            "  FILTER NOT EXISTS { ?plant :varianDari ?parent }\n" +
            "}";

        List<String> plantUris = new ArrayList<>();
        Query query = QueryFactory.create(sparql);
        try (QueryExecution qe = QueryExecutionFactory.create(query, model)) {
            ResultSet rs = qe.execSelect();
            while (rs.hasNext()) {
                QuerySolution sol = rs.next();
                RDFNode node = sol.get("plant");
                if (node != null && node.isResource()) {
                    plantUris.add(node.asResource().getURI());
                }
            }
        }

        DiseaseRepository diseaseRepo = new DiseaseRepository();
        Map<String, Pest> allPests = diseaseRepo.findAllPestsMap();
        Map<String, Disease> allDiseases = diseaseRepo.findAllDiseasesMap();

        // Preload all ontology individuals' literal properties & labels so we can index 100% of linked knowledge
        Map<String, String> linkedEntityKnowledge = loadAllEntityKnowledgeMap(model);

        List<Plant> result = new ArrayList<>();
        for (String uri : plantUris) {
            Plant p = buildPlantFromOntology(model, uri, allPests, allDiseases, linkedEntityKnowledge);
            if (p != null) {
                result.add(p);
            }
        }

        result.sort(Comparator.comparing(Plant::getKelompok, Comparator.nullsLast(String::compareToIgnoreCase))
                .thenComparing(Plant::getNamaLokal, Comparator.nullsLast(String::compareToIgnoreCase)));
        return result;
    }

    /**
     * Builds a map of every NamedIndividual/Resource localName in the ontology to all of its literal values
     * (including altLabel, prefLabel, symptoms, control methods, fertilizer doses, media drainage, altitude, etc.).
     */
    private Map<String, String> loadAllEntityKnowledgeMap(Model model) {
        Map<String, StringBuilder> map = new HashMap<>();
        String sparql = "SELECT ?s ?p ?o WHERE { ?s ?p ?o . FILTER(isIRI(?s) && isLiteral(?o)) }";
        Query query = QueryFactory.create(sparql);
        try (QueryExecution qe = QueryExecutionFactory.create(query, model)) {
            ResultSet rs = qe.execSelect();
            while (rs.hasNext()) {
                QuerySolution sol = rs.next();
                String sId = extractLocalName(sol.getResource("s").getURI());
                String val = sol.getLiteral("o").getLexicalForm().trim();
                if (!sId.isEmpty() && !val.isEmpty()) {
                    map.computeIfAbsent(sId, k -> new StringBuilder())
                       .append(' ').append(val);
                }
            }
        } catch (Exception ignored) {
        }
        Map<String, String> out = new HashMap<>();
        for (Map.Entry<String, StringBuilder> e : map.entrySet()) {
            out.put(e.getKey(), e.getValue().toString().toLowerCase(Locale.ROOT));
        }
        return out;
    }

    private Plant buildPlantFromOntology(Model model, String plantUri,
                                         Map<String, Pest> allPests,
                                         Map<String, Disease> allDiseases,
                                         Map<String, String> linkedEntityKnowledge) {
        String localId = extractLocalName(plantUri);
        Plant plant = new Plant();
        plant.setId(localId);

        Map<String, List<String>> dataProps = new LinkedHashMap<>();
        Map<String, List<String>> objProps = new LinkedHashMap<>();

        String sparql =
            "SELECT ?p ?o WHERE {\n" +
            "  <" + plantUri + "> ?p ?o .\n" +
            "}";

        Query query = QueryFactory.create(sparql);
        try (QueryExecution qe = QueryExecutionFactory.create(query, model)) {
            ResultSet rs = qe.execSelect();
            while (rs.hasNext()) {
                QuerySolution sol = rs.next();
                String propUri = sol.getResource("p").getURI();
                String propName = extractLocalName(propUri);
                RDFNode obj = sol.get("o");
                if (obj.isLiteral()) {
                    dataProps.computeIfAbsent(propName, k -> new ArrayList<>()).add(obj.asLiteral().getLexicalForm().trim());
                } else if (obj.isResource()) {
                    objProps.computeIfAbsent(propName, k -> new ArrayList<>()).add(extractLocalName(obj.asResource().getURI()));
                }
            }
        }

        plant.setNamaLokal(firstOrDefault(dataProps.get("NamaLokal"), localId));
        plant.setNamaIlmiah(firstOrDefault(dataProps.get("NamaIlmiah"), "-"));
        plant.setDeskripsi(firstOrDefault(dataProps.get("Dekripsi"),
                firstOrDefault(dataProps.get("Deskripsi"), "Tanaman hias dalam basis pengetahuan ontologi FloraSense.")));
        plant.setTinggi(firstOrDefault(dataProps.get("Tinggi"), "-"));

        String rawAroma = firstOrDefault(dataProps.get("Aroma"), "false");
        if ("true".equalsIgnoreCase(rawAroma) || "ya".equalsIgnoreCase(rawAroma) || "harum".equalsIgnoreCase(rawAroma)) {
            plant.setAroma("Harum / Beraroma");
        } else {
            plant.setAroma("Tidak Beraroma");
        }

        plant.setKategori(firstOrDefault(dataProps.get("KategoriHias"), "Hias Bunga"));
        plant.setKeluargaTanaman(firstOrDefault(dataProps.get("KeluargaTanaman"), "-"));
        plant.setBentukDaun(firstOrDefault(dataProps.get("BentukDaun"), "-"));
        plant.setTingkatKesulitan(firstOrDefault(dataProps.get("TingkatKesulitan"), "Sedang"));
        plant.setUmurBerbunga(firstOrDefault(dataProps.get("UmurBerbunga"), "-"));

        // Special botanical characteristics
        List<String> specialChars = new ArrayList<>();
        addIfPresent(specialChars, "Bentuk Bunga Krisan", dataProps.get("BentukBungaKrisan"));
        addIfPresent(specialChars, "Tipe Kelopak Gerbera", dataProps.get("TipeKelopakGerbera"));
        addIfPresent(specialChars, "Tekstur Daun", dataProps.get("TeksturDaun"));
        addIfPresent(specialChars, "Kelompok Mawar", dataProps.get("KelompokKlasifikasiMawar"));
        plant.setKarakteristikKhusus(specialChars.isEmpty() ? plant.getBentukDaun() : String.join(" • ", specialChars));

        // Synonyms from prefLabel and altLabel in ontology namespace + variant labels
        Set<String> displaySynonyms = new LinkedHashSet<>();
        Set<String> allSearchSynonyms = new LinkedHashSet<>();
        if (dataProps.containsKey("prefLabel")) {
            displaySynonyms.addAll(dataProps.get("prefLabel"));
            allSearchSynonyms.addAll(dataProps.get("prefLabel"));
        }
        if (dataProps.containsKey("altLabel")) {
            for (String alt : dataProps.get("altLabel")) {
                allSearchSynonyms.add(alt);
                if (alt.length() <= 60) {
                    displaySynonyms.add(alt);
                }
            }
        }

        // Also pull variant info via owl:sameAs or :varianDari
        Set<String> variantColors = new LinkedHashSet<>();
        Set<String> variantNames = new LinkedHashSet<>();
        queryVariants(model, plantUri, variantNames, variantColors, displaySynonyms, allSearchSynonyms);
        plant.setSinonim(displaySynonyms.isEmpty() ? plant.getNamaLokal() : String.join(", ", displaySynonyms));
        plant.setVarianRingkas(variantNames.isEmpty() ? "Standar Spesies" : String.join(", ", variantNames));

        // Colors from :memilikiWarna object property and :Warna data property
        Set<String> colorTokens = new LinkedHashSet<>();
        List<String> objColors = objProps.getOrDefault("memilikiWarna", Collections.emptyList());
        for (String c : objColors) {
            colorTokens.add(formatIdentifier(c));
        }
        String rawWarnaText = firstOrDefault(dataProps.get("Warna"), "");
        for (String vc : variantColors) {
            if (rawWarnaText.isEmpty()) {
                rawWarnaText = vc;
            }
            extractKnownColors(vc, colorTokens);
        }
        extractKnownColors(rawWarnaText, colorTokens);
        if (colorTokens.isEmpty() && !rawWarnaText.isEmpty()) {
            colorTokens.add(rawWarnaText);
        }
        plant.setWarnaList(new ArrayList<>(colorTokens));
        if (!rawWarnaText.isEmpty() && rawWarnaText.length() <= 90) {
            plant.setWarna(rawWarnaText);
        } else if (!colorTokens.isEmpty()) {
            plant.setWarna(String.join(", ", colorTokens));
        } else {
            plant.setWarna("Hijau / Alami");
        }

        // Resolve Class & Kelompok (11 canonical categories)
        List<String> rdfTypes = objProps.getOrDefault("type", Collections.emptyList());
        String subClassId = localId;
        for (String t : rdfTypes) {
            if (!"NamedIndividual".equals(t) && !"Thing".equals(t)) {
                subClassId = t;
                break;
            }
        }
        plant.setSubKelas(subClassId);

        ImageMapping imgMapping = IMAGE_MAP.get(localId);
        if (imgMapping != null) {
            plant.setKelompok(imgMapping.categoryLabel);
            plant.setImage(resolveActiveImagePath(imgMapping));
        } else {
            plant.setKelompok(resolveCategoryFromOntologyClass(model, subClassId));
            plant.setImage("images/Anggrek/AnggrekPhalaenopsis.jpg");
        }

        // Environmental & Care object properties
        String lightId = firstOrDefault(objProps.get("memerlukanPencahayaan"), "Cahaya_Teduh_Parsial");
        plant.setPencahayaanId(lightId);
        plant.setPencahayaan(formatLightingLabel(lightId));

        String waterId = firstOrDefault(objProps.get("memerlukanPenyiraman"),
                firstOrDefault(objProps.get("memerlukanAktivitasPerawatan"), "Penyiraman_Tanah"));
        plant.setPenyiramanId(waterId);
        plant.setPenyiraman(formatWateringLabel(waterId));

        String humId = firstOrDefault(objProps.get("memerlukanKelembapan"), "Sedang_Taman");
        plant.setKelembapan(formatHumidityLabel(humId));

        String tempId = firstOrDefault(objProps.get("memerlukanSuhu"), "Suhu_Sejuk_Stabil");
        plant.setSuhu(formatTemperatureLabel(tempId));

        String mediaId = firstOrDefault(objProps.get("menggunakanMediaTanam"), "MediaTanahLiatPasir");
        plant.setMediaTanam(formatMediaLabel(mediaId));

        String pupukId = firstOrDefault(objProps.get("memerlukanPemupukan"), "Pupuk_NPK_Seimbang");
        plant.setPemupukan(formatFertilizerLabel(pupukId));

        String budidayaId = firstOrDefault(objProps.get("menggunakanMetodeBudidaya"), "BudidayaStek");
        plant.setMetodeBudidaya(formatPropagationLabel(budidayaId));

        String dataranId = firstOrDefault(objProps.get("tumbuhPadaDataran"), "DataranBogor");
        plant.setDataran(formatDataranLabel(dataranId));

        String penyanggaId = firstOrDefault(objProps.get("memerlukanPenyangga"), "");
        plant.setPenyangga(penyanggaId.isEmpty() ? "Tidak wajib penyangga khusus" : formatIdentifier(penyanggaId));

        // Pests & Diseases
        Set<String> pestIds = new LinkedHashSet<>();
        pestIds.addAll(objProps.getOrDefault("terserangHama", Collections.emptyList()));
        for (String ancaman : objProps.getOrDefault("mengalamiAncaman", Collections.emptyList())) {
            if (ancaman.startsWith("Hama")) {
                pestIds.add(ancaman);
            }
        }
        List<Pest> plantPests = new ArrayList<>();
        List<String> pestNames = new ArrayList<>();
        for (String pid : pestIds) {
            Pest pest = allPests.get(pid);
            if (pest != null) {
                plantPests.add(pest);
                pestNames.add(pest.getName());
            } else {
                String formatted = formatIdentifier(pid);
                plantPests.add(new Pest(pid, formatted, "-", "Daun & Batang", "Serangan hama pada tanaman", "Pengendalian terpadu", "Sedang"));
                pestNames.add(formatted);
            }
        }
        plant.setHamaList(plantPests);
        plant.setHamaRingkas(pestNames.isEmpty() ? "Tidak ada data hama spesifik" : String.join(", ", pestNames));

        Set<String> diseaseIds = new LinkedHashSet<>();
        diseaseIds.addAll(objProps.getOrDefault("terkenaPenyakit", Collections.emptyList()));
        for (String ancaman : objProps.getOrDefault("mengalamiAncaman", Collections.emptyList())) {
            if (ancaman.startsWith("Penyakit")) {
                diseaseIds.add(ancaman);
            }
        }
        List<Disease> plantDiseases = new ArrayList<>();
        List<String> diseaseNames = new ArrayList<>();
        for (String did : diseaseIds) {
            Disease dis = allDiseases.get(did);
            if (dis != null) {
                plantDiseases.add(dis);
                diseaseNames.add(dis.getName());
            } else {
                String formatted = formatIdentifier(did);
                plantDiseases.add(new Disease(did, formatted, "-", "Jaringan Tanaman", "Gejala infeksi patogen", "Sanitasi & Fungisida", "Sedang"));
                diseaseNames.add(formatted);
            }
        }
        plant.setPenyakitList(plantDiseases);
        plant.setPenyakitRingkas(diseaseNames.isEmpty() ? "Tidak ada data penyakit spesifik" : String.join(", ", diseaseNames));

        List<String> polIds = objProps.getOrDefault("terdampakPencemaran", Collections.emptyList());
        List<String> polNames = new ArrayList<>();
        for (String pol : polIds) {
            polNames.add(formatIdentifier(pol));
        }
        plant.setPencemaranRingkas(polNames.isEmpty() ? "-" : String.join(", ", polNames));

        // Build full-text knowledge corpus for this plant combining all direct properties, linked individuals' properties, and extra botanical thesaurus
        StringBuilder corpus = new StringBuilder();
        corpus.append(localId).append(' ')
              .append(formatIdentifier(localId)).append(' ')
              .append(plant.getNamaLokal()).append(' ')
              .append(plant.getNamaIlmiah()).append(' ')
              .append(plant.getKelompok()).append(' ')
              .append(plant.getSubKelas()).append(' ')
              .append(plant.getKategori()).append(' ')
              .append(plant.getKeluargaTanaman()).append(' ')
              .append(plant.getDeskripsi()).append(' ')
              .append(plant.getWarna()).append(' ')
              .append(String.join(" ", plant.getWarnaList())).append(' ')
              .append(plant.getTinggi()).append(' ')
              .append(plant.getAroma()).append(' ')
              .append(plant.getBentukDaun()).append(' ')
              .append(plant.getKarakteristikKhusus()).append(' ')
              .append(plant.getTingkatKesulitan()).append(' ')
              .append(plant.getUmurBerbunga()).append(' ')
              .append(String.join(" ", allSearchSynonyms)).append(' ')
              .append(String.join(" ", variantNames)).append(' ')
              .append(String.join(" ", variantColors)).append(' ')
              .append(plant.getPencahayaan()).append(' ')
              .append(plant.getPenyiraman()).append(' ')
              .append(plant.getKelembapan()).append(' ')
              .append(plant.getSuhu()).append(' ')
              .append(plant.getMediaTanam()).append(' ')
              .append(plant.getPemupukan()).append(' ')
              .append(plant.getMetodeBudidaya()).append(' ')
              .append(plant.getDataran()).append(' ')
              .append(plant.getPenyangga()).append(' ')
              .append(plant.getHamaRingkas()).append(' ')
              .append(plant.getPenyakitRingkas()).append(' ')
              .append(plant.getPencemaranRingkas()).append(' ');

        // Append all literal knowledge from linked OWL entities (Hama, Penyakit, MediaTanam, Pemupukan, Budidaya, Pencahayaan, Penyiraman, Dataran, Penyangga, Warna)
        for (List<String> targetList : objProps.values()) {
            for (String targetId : targetList) {
                corpus.append(targetId).append(' ').append(formatIdentifier(targetId)).append(' ');
                String targetKnowledge = linkedEntityKnowledge.get(targetId);
                if (targetKnowledge != null) {
                    corpus.append(targetKnowledge).append(' ');
                }
            }
        }
        // Append extra curated synonyms & botanical knowledge
        String extra = EXTRA_PLANT_KNOWLEDGE.get(localId);
        if (extra != null) {
            corpus.append(extra).append(' ');
        }

        PLANT_SEARCH_CORPUS.put(localId, corpus.toString().toLowerCase(Locale.ROOT));
        return plant;
    }

    private void queryVariants(Model model, String plantUri, Set<String> variantNames, Set<String> variantColors,
                               Set<String> displaySynonyms, Set<String> allSearchSynonyms) {
        String sparql =
            "PREFIX : <" + NS + ">\n" +
            "PREFIX owl: <" + OWL_NS + ">\n" +
            "SELECT ?var ?p ?o WHERE {\n" +
            "  { <" + plantUri + "> owl:sameAs ?var } UNION { ?var :varianDari <" + plantUri + "> }\n" +
            "  OPTIONAL { ?var ?p ?o }\n" +
            "}";
        Query query = QueryFactory.create(sparql);
        try (QueryExecution qe = QueryExecutionFactory.create(query, model)) {
            ResultSet rs = qe.execSelect();
            while (rs.hasNext()) {
                QuerySolution sol = rs.next();
                RDFNode varNode = sol.get("var");
                if (varNode != null && varNode.isResource()) {
                    variantNames.add(formatIdentifier(extractLocalName(varNode.asResource().getURI())));
                }
                RDFNode pNode = sol.get("p");
                RDFNode oNode = sol.get("o");
                if (pNode != null && oNode != null) {
                    String pName = extractLocalName(pNode.asResource().getURI());
                    if ("Warna".equals(pName) && oNode.isLiteral()) {
                        variantColors.add(oNode.asLiteral().getLexicalForm());
                    } else if (("prefLabel".equals(pName) || "altLabel".equals(pName)) && oNode.isLiteral()) {
                        String lbl = oNode.asLiteral().getLexicalForm().trim();
                        allSearchSynonyms.add(lbl);
                        if (lbl.length() <= 60) {
                            displaySynonyms.add(lbl);
                        }
                    } else if ("memilikiWarna".equals(pName) && oNode.isResource()) {
                        variantColors.add(extractLocalName(oNode.asResource().getURI()));
                    }
                }
            }
        } catch (Exception ignored) {
        }
    }

    private String resolveCategoryFromOntologyClass(Model model, String classId) {
        String sparql =
            "PREFIX : <" + NS + ">\n" +
            "PREFIX rdfs: <" + RDFS_NS + ">\n" +
            "SELECT ?sup WHERE {\n" +
            "  :" + classId + " rdfs:subClassOf* ?sup .\n" +
            "}";
        Query query = QueryFactory.create(sparql);
        try (QueryExecution qe = QueryExecutionFactory.create(query, model)) {
            ResultSet rs = qe.execSelect();
            while (rs.hasNext()) {
                String sup = extractLocalName(rs.next().getResource("sup").getURI());
                if ("MawarModern".equals(sup)) return "Mawar Modern";
                if ("MawarKuno".equals(sup)) return "Mawar Kuno";
                if ("Sedap_Malam".equals(sup)) return "Sedap Malam";
                if ("Alpinia".equals(sup) || "Anggrek".equals(sup) || "Anthurium".equals(sup)
                        || "Anyelir".equals(sup) || "Gerbera".equals(sup) || "Gladiol".equals(sup)
                        || "Krisan".equals(sup) || "Lili".equals(sup)) {
                    return sup;
                }
            }
        } catch (Exception ignored) {
        }
        return "Tanaman Hias";
    }

    private static void extractKnownColors(String text, Set<String> out) {
        if (text == null || text.isEmpty()) return;
        String lower = text.toLowerCase(Locale.ROOT);
        if (lower.contains("putih") || lower.contains("white") || lower.contains("ivory") || lower.contains("gading") || lower.contains("salju")) out.add("Putih");
        if (lower.contains("merah") && !lower.contains("merah muda") || lower.contains("red") || lower.contains("crimson") || lower.contains("maroon") || lower.contains("burgundy")) {
            if (lower.contains("merah") || lower.contains("red") || lower.contains("crimson") || lower.contains("maroon")) out.add("Merah");
        }
        if (lower.contains("pink") || lower.contains("merah muda") || lower.contains("rose") || lower.contains("fuchsia") || lower.contains("salmon") || lower.contains("magenta")) out.add("Pink");
        if (lower.contains("kuning") || lower.contains("yellow") || lower.contains("emas") || lower.contains("gold") || lower.contains("lemon")) out.add("Kuning");
        if (lower.contains("ungu") || lower.contains("purple") || lower.contains("violet") || lower.contains("lavender") || lower.contains("magenta") || lower.contains("lilac")) out.add("Ungu");
        if (lower.contains("oranye") || lower.contains("jingga") || lower.contains("orange") || lower.contains("apricot") || lower.contains("coral") || lower.contains("terracotta")) out.add("Oranye");
        if (lower.contains("hijau") || lower.contains("green") || lower.contains("lime")) out.add("Hijau");
        if (lower.contains("krem") || lower.contains("cream")) out.add("Krem");
        if (lower.contains("biru") || lower.contains("blue")) out.add("Biru");
    }

    public Plant findById(String id) {
        if (id == null || id.trim().isEmpty()) {
            return null;
        }
        String canonicalId = resolveCanonicalId(id);
        for (Plant p : findAll()) {
            if (p.getId().equalsIgnoreCase(canonicalId) || p.getId().equalsIgnoreCase(id.trim())) {
                return p;
            }
        }
        return null;
    }

    public List<Plant> findByCategory(String category) {
        if (category == null || category.trim().isEmpty() || "Semua".equalsIgnoreCase(category.trim())) {
            return findAll();
        }
        String cat = category.trim().toLowerCase(Locale.ROOT);
        List<Plant> results = new ArrayList<>();
        for (Plant p : findAll()) {
            if (matchesCategory(p, cat)) {
                results.add(p);
            }
        }
        return results;
    }

    private boolean matchesCategory(Plant p, String catLower) {
        if (p.getKelompok() != null && p.getKelompok().toLowerCase(Locale.ROOT).equals(catLower)) {
            return true;
        }
        if (p.getKelompok() != null && p.getKelompok().toLowerCase(Locale.ROOT).contains(catLower)) {
            return true;
        }
        if (("lily".equals(catLower) || "lili".equals(catLower)) && "Lili".equalsIgnoreCase(p.getKelompok())) {
            return true;
        }
        if ("mawar".equals(catLower) && p.getKelompok() != null && p.getKelompok().toLowerCase(Locale.ROOT).startsWith("mawar")) {
            return true;
        }
        if ("sedap_malam".equals(catLower) && "Sedap Malam".equalsIgnoreCase(p.getKelompok())) {
            return true;
        }
        if ("mawar_modern".equals(catLower) && "Mawar Modern".equalsIgnoreCase(p.getKelompok())) {
            return true;
        }
        if ("mawar_kuno".equals(catLower) && "Mawar Kuno".equalsIgnoreCase(p.getKelompok())) {
            return true;
        }
        if ("anthurium_bunga".equals(catLower) && "Anthurium".equalsIgnoreCase(p.getKelompok())
                && ("AnthuriumAndraeanum".equals(p.getId()) || "AnthuriumScherzerianum".equals(p.getId()))) {
            return true;
        }
        if ("anthurium_daun".equals(catLower) && "Anthurium".equalsIgnoreCase(p.getKelompok())
                && !"AnthuriumAndraeanum".equals(p.getId()) && !"AnthuriumScherzerianum".equals(p.getId())) {
            return true;
        }
        if (p.getKategori() != null && p.getKategori().toLowerCase(Locale.ROOT).contains(catLower)) {
            return true;
        }
        return false;
    }

    public List<Plant> findRelatedPlants(Plant current, int limit) {
        if (current == null) {
            return Collections.emptyList();
        }
        List<Plant> sameGroup = new ArrayList<>();
        List<Plant> sameCategory = new ArrayList<>();
        for (Plant p : findAll()) {
            if (p.getId().equalsIgnoreCase(current.getId())) {
                continue;
            }
            if (p.getKelompok() != null && p.getKelompok().equalsIgnoreCase(current.getKelompok())) {
                sameGroup.add(p);
            } else if (p.getKategori() != null && p.getKategori().equalsIgnoreCase(current.getKategori())) {
                sameCategory.add(p);
            }
        }
        List<Plant> combined = new ArrayList<>(sameGroup);
        for (Plant p : sameCategory) {
            if (combined.size() >= limit) break;
            combined.add(p);
        }
        return combined.size() > limit ? combined.subList(0, limit) : combined;
    }

    public List<String> getAllCategories() {
        return Arrays.asList(
            "Alpinia",
            "Anggrek",
            "Anthurium",
            "Anyelir",
            "Gerbera",
            "Gladiol",
            "Krisan",
            "Lili",
            "Mawar Modern",
            "Mawar Kuno",
            "Sedap Malam"
        );
    }

    /**
     * Multi-criteria filter supporting search keyword, category/genus, flower color,
     * lighting requirement, watering requirement, difficulty level, and sorting.
     */
    public List<Plant> filterPlants(String keyword, String category, String warna,
                                    String pencahayaan, String penyiraman, String kesulitan, String sort) {
        List<Plant> base = (keyword != null && !keyword.trim().isEmpty())
                ? search(keyword)
                : findAll();

        List<Plant> filtered = new ArrayList<>();
        for (Plant p : base) {
            if (category != null && !category.trim().isEmpty() && !"Semua".equalsIgnoreCase(category.trim())) {
                if (!matchesCategory(p, category.trim().toLowerCase(Locale.ROOT))) {
                    continue;
                }
            }
            if (warna != null && !warna.trim().isEmpty()) {
                String wLower = warna.trim().toLowerCase(Locale.ROOT);
                boolean colorMatch = false;
                for (String cw : p.getWarnaList()) {
                    if (cw.toLowerCase(Locale.ROOT).contains(wLower)) {
                        colorMatch = true;
                        break;
                    }
                }
                if (!colorMatch && p.getWarna() != null && p.getWarna().toLowerCase(Locale.ROOT).contains(wLower)) {
                    colorMatch = true;
                }
                if (!colorMatch) continue;
            }
            if (pencahayaan != null && !pencahayaan.trim().isEmpty()) {
                String lLower = pencahayaan.trim().toLowerCase(Locale.ROOT);
                String pLight = (p.getPencahayaan() + " " + p.getPencahayaanId()).toLowerCase(Locale.ROOT);
                if (lLower.contains("penuh") || lLower.contains("full") || lLower.contains("banyak")) {
                    if (!pLight.contains("penuh") && !pLight.contains("full")) continue;
                } else if (lLower.contains("tanpa_sinar") || lLower.contains("tidak langsung") || lLower.contains("redup")) {
                    if (!pLight.contains("tanpa_sinar") && !pLight.contains("tidak langsung")) continue;
                } else if (lLower.contains("teduh") || lLower.contains("parsial")) {
                    if (!pLight.contains("teduh") && !pLight.contains("tanpa_sinar")) continue;
                } else if (!pLight.contains(lLower)) {
                    continue;
                }
            }
            if (penyiraman != null && !penyiraman.trim().isEmpty()) {
                String wReq = penyiraman.trim().toLowerCase(Locale.ROOT);
                String pWater = (p.getPenyiraman() + " " + p.getPenyiramanId()).toLowerCase(Locale.ROOT);
                if (wReq.contains("sedikit") || wReq.contains("hemat") || wReq.contains("1x") || wReq.contains("1 kali")) {
                    if (!isLowWaterPlant(p)) continue;
                } else if (wReq.contains("banyak") || wReq.contains("2x") || wReq.contains("2 kali") || wReq.contains("intensif")) {
                    if (!isHighWaterPlant(p)) continue;
                } else if (!pWater.contains(wReq)) {
                    continue;
                }
            }
            if (kesulitan != null && !kesulitan.trim().isEmpty()) {
                String kLower = kesulitan.trim().toLowerCase(Locale.ROOT);
                String pDiff = p.getTingkatKesulitan() != null ? p.getTingkatKesulitan().toLowerCase(Locale.ROOT) : "";
                if (!pDiff.contains(kLower)) {
                    continue;
                }
            }
            filtered.add(p);
        }

        if (sort != null && !sort.trim().isEmpty()) {
            switch (sort.trim().toLowerCase(Locale.ROOT)) {
                case "name_asc":
                case "az":
                    filtered.sort(Comparator.comparing(Plant::getNamaLokal, Comparator.nullsLast(String::compareToIgnoreCase)));
                    break;
                case "name_desc":
                case "za":
                    filtered.sort(Comparator.comparing(Plant::getNamaLokal, Comparator.nullsLast(String::compareToIgnoreCase)).reversed());
                    break;
                case "scientific":
                    filtered.sort(Comparator.comparing(Plant::getNamaIlmiah, Comparator.nullsLast(String::compareToIgnoreCase)));
                    break;
                case "category":
                    filtered.sort(Comparator.comparing(Plant::getKelompok, Comparator.nullsLast(String::compareToIgnoreCase))
                            .thenComparing(Plant::getNamaLokal, Comparator.nullsLast(String::compareToIgnoreCase)));
                    break;
                default:
                    break;
            }
        }
        return filtered;
    }

    private boolean isLowWaterPlant(Plant p) {
        String wid = p.getPenyiramanId() != null ? p.getPenyiramanId() : "";
        // Penyiraman_Anthurium (150 ml), Penyiraman_Epifit (200 ml), Penyiraman_Umbi (300 ml)
        return "Penyiraman_Anthurium".equalsIgnoreCase(wid)
                || "Penyiraman_Epifit".equalsIgnoreCase(wid)
                || "Penyiraman_Umbi".equalsIgnoreCase(wid);
    }

    private boolean isHighWaterPlant(Plant p) {
        String wid = p.getPenyiramanId() != null ? p.getPenyiramanId() : "";
        // Penyiraman_Tanah (500 ml) & Penyiraman_Terestrial (400 ml)
        return "Penyiraman_Tanah".equalsIgnoreCase(wid) || "Penyiraman_Terestrial".equalsIgnoreCase(wid);
    }

    /**
     * Comprehensive Semantic Web Search Engine powered by ontology facets + full knowledge graph index:
     * - Local Name (:NamaLokal), Scientific Name (:NamaIlmiah), Family (:KeluargaTanaman)
     * - All OWL Synonyms (:prefLabel & :altLabel on plants, variants, pests, diseases, care activities, media, fertilizers)
     * - Flower & Foliage Color (:memilikiWarna, :Warna, variant colors, multicolor/bicolor/corak)
     * - Lighting Needs (:memerlukanPencahayaan, duration, Lux range, full sun / partial shade / indirect light / short day)
     * - Watering Needs (:memerlukanPenyiraman, frequency, volume ml, ideal time, low water / high water)
     * - Temperature (:memerlukanSuhu, °C range, dingin / sejuk / hangat / panas)
     * - Humidity (:memerlukanKelembapan, % range, lembap tinggi / sedang / kering)
     * - Growing Medium (:menggunakanMediaTanam, pakis / arang / sekam / sabut kelapa / tanah pasir, pH, drainase)
     * - Fertilization (:memerlukanPemupukan, NPK generatif / vegetatif / seimbang / POC / pupuk kandang)
     * - Propagation Method (:menggunakanMetodeBudidaya, stek / pisah rumpun / umbi / biji / cangkok / kultur jaringan)
     * - Altitude & Habitat (:tumbuhPadaDataran, Bogor / Bandung / Lembang / Jakarta, dataran tinggi / rendah, mdpl)
     * - Support Tool (:memerlukanPenyangga, ajir bambu / kawat ram / parang kayu)
     * - Pests, Diseases, Symptoms, Pathogens, & Pollution (:terserangHama, :terkenaPenyakit, :terdampakPencemaran)
     * - Botanical Morphology, Size, Aesthetic Category (:KategoriHias, :BentukDaun, :Tinggi, :Aroma, :TingkatKesulitan, :UmurBerbunga)
     */
    public List<Plant> search(String rawQuery) {
        if (rawQuery == null || rawQuery.trim().isEmpty()) {
            return findAll();
        }
        String q = normalizeQueryText(rawQuery);
        List<Plant> allPlants = findAll();

        // 1. Detect structured semantic facets in the query
        String requiredGenus = detectGenusFacet(q);
        String requiredColor = detectColorFacet(q);
        String requiredLight = detectLightFacet(q);
        String requiredWater = detectWaterFacet(q);
        Boolean requiredAroma = detectAromaFacet(q);
        String requiredThreat = detectThreatFacet(q);
        String requiredDifficulty = detectDifficultyFacet(q);
        String requiredPropagation = detectPropagationFacet(q);
        String requiredMedia = detectMediaFacet(q);
        String requiredTemperature = detectTemperatureFacet(q);
        String requiredHumidity = detectHumidityFacet(q);
        String requiredFertilizer = detectFertilizerFacet(q);
        String requiredAltitude = detectAltitudeFacet(q);
        String requiredSupport = detectSupportFacet(q);
        String requiredAestheticCategory = detectAestheticCategoryFacet(q);
        String requiredSize = detectSizeFacet(q);

        boolean hasStructuredFacet = requiredGenus != null || requiredColor != null || requiredLight != null
                || requiredWater != null || requiredAroma != null || requiredThreat != null
                || requiredDifficulty != null || requiredPropagation != null || requiredMedia != null
                || requiredTemperature != null || requiredHumidity != null || requiredFertilizer != null
                || requiredAltitude != null || requiredSupport != null || requiredAestheticCategory != null
                || requiredSize != null;

        // Remaining specific tokens (not covered by stopwords or detected facets)
        List<String> residualTokens = extractResidualTokens(q);

        List<ScoredPlant> scoredResults = new ArrayList<>();

        for (Plant p : allPlants) {
            int score = 0;

            // Enforce ALL detected structured semantic facets (Logical AND for multi-facet queries!)
            if (requiredGenus != null) {
                if (!matchesCategory(p, requiredGenus) && !safeLower(p.getKeluargaTanaman()).contains(requiredGenus)) {
                    continue;
                }
                score += 35;
            }

            if (requiredColor != null) {
                if (!plantHasColor(p, requiredColor)) {
                    continue;
                }
                score += 35;
            }

            if (requiredLight != null) {
                if (!plantMatchesLight(p, requiredLight)) {
                    continue;
                }
                score += 30;
            }

            if (requiredWater != null) {
                if (!plantMatchesWater(p, requiredWater)) {
                    continue;
                }
                score += 30;
            }

            if (requiredAroma != null) {
                boolean isFragrant = p.getAroma() != null && p.getAroma().toLowerCase(Locale.ROOT).contains("harum");
                if (requiredAroma != isFragrant) {
                    continue;
                }
                score += 30;
            }

            if (requiredThreat != null) {
                if (!plantHasThreat(p, requiredThreat)) {
                    continue;
                }
                score += 35;
            }

            if (requiredDifficulty != null) {
                String diff = safeLower(p.getTingkatKesulitan());
                if ("sangat mudah".equals(requiredDifficulty)) {
                    if (!diff.contains("sangat mudah")) continue;
                } else if (!diff.contains(requiredDifficulty)) {
                    continue;
                }
                score += 25;
            }

            if (requiredPropagation != null) {
                if (!safeLower(p.getMetodeBudidaya()).contains(requiredPropagation)) {
                    continue;
                }
                score += 25;
            }

            if (requiredMedia != null) {
                if (!safeLower(p.getMediaTanam()).contains(requiredMedia)) {
                    continue;
                }
                score += 25;
            }

            if (requiredTemperature != null) {
                if (!safeLower(p.getSuhu()).contains(requiredTemperature)) {
                    continue;
                }
                score += 25;
            }

            if (requiredHumidity != null) {
                if (!safeLower(p.getKelembapan()).contains(requiredHumidity)) {
                    continue;
                }
                score += 25;
            }

            if (requiredFertilizer != null) {
                if (!safeLower(p.getPemupukan()).contains(requiredFertilizer)) {
                    continue;
                }
                score += 25;
            }

            if (requiredAltitude != null) {
                if (!plantMatchesAltitude(p, requiredAltitude)) {
                    continue;
                }
                score += 25;
            }

            if (requiredSupport != null) {
                if (!plantMatchesSupport(p, requiredSupport)) {
                    continue;
                }
                score += 25;
            }

            if (requiredAestheticCategory != null) {
                if (!plantMatchesAestheticCategory(p, requiredAestheticCategory)) {
                    continue;
                }
                score += 25;
            }

            if (requiredSize != null) {
                if (!plantMatchesSize(p, requiredSize)) {
                    continue;
                }
                score += 25;
            }

            // Direct & full-corpus matching
            String idLower = p.getId().toLowerCase(Locale.ROOT);
            String lokalLower = safeLower(p.getNamaLokal());
            String ilmiahLower = safeLower(p.getNamaIlmiah());
            String sinonimLower = safeLower(p.getSinonim());
            String deskripsiLower = safeLower(p.getDeskripsi());
            String kelompokLower = safeLower(p.getKelompok());
            String kategoriLower = safeLower(p.getKategori());
            String keluargaLower = safeLower(p.getKeluargaTanaman());
            String karakteristikLower = safeLower(p.getKarakteristikKhusus()) + " " + safeLower(p.getBentukDaun());
            String fullCorpus = PLANT_SEARCH_CORPUS.getOrDefault(p.getId(), "");

            if (idLower.equals(q) || lokalLower.equals(q) || ilmiahLower.equals(q)) {
                score += 120;
            } else if (lokalLower.contains(q) || ilmiahLower.contains(q) || idLower.contains(q)) {
                score += 75;
            } else if (sinonimLower.contains(q)) {
                score += 55;
            } else if (deskripsiLower.contains(q) || karakteristikLower.contains(q)) {
                score += 35;
            } else if (fullCorpus.contains(q)) {
                score += 25;
            }

            // Evaluate residual tokens against the complete knowledge corpus & expanded synonym thesaurus
            if (!residualTokens.isEmpty()) {
                int matchedTokens = 0;
                for (String token : residualTokens) {
                    int tokenScore = scoreTokenAgainstPlant(token, idLower, lokalLower, ilmiahLower, sinonimLower,
                            kelompokLower, kategoriLower, keluargaLower, deskripsiLower, karakteristikLower, fullCorpus);
                    if (tokenScore > 0) {
                        matchedTokens++;
                        score += tokenScore;
                    }
                }
                if (!hasStructuredFacet && matchedTokens == 0) {
                    continue;
                }
                if (hasStructuredFacet && matchedTokens < residualTokens.size()) {
                    continue;
                }
            }

            if (score > 0) {
                scoredResults.add(new ScoredPlant(p, score));
            }
        }

        // Fallback: if strict multi-facet + residual returned empty, perform a soft token overlap search across the full knowledge corpus
        if (scoredResults.isEmpty() && !q.isEmpty()) {
            String[] allWords = q.split("\\s+");
            for (Plant p : allPlants) {
                String fullCorpus = PLANT_SEARCH_CORPUS.getOrDefault(p.getId(), "");
                int softScore = 0;
                int hits = 0;
                for (String w : allWords) {
                    if (w.length() < 2 || BASIC_CONNECTOR_WORDS.contains(w)) continue;
                    for (String syn : expandTokenSynonyms(w)) {
                        if (fullCorpus.contains(syn)) {
                            softScore += 15;
                            hits++;
                            break;
                        }
                    }
                }
                if (hits > 0 && softScore > 0) {
                    scoredResults.add(new ScoredPlant(p, softScore));
                }
            }
        }

        scoredResults.sort((a, b) -> {
            int cmp = Integer.compare(b.score, a.score);
            if (cmp != 0) return cmp;
            return a.plant.getNamaLokal().compareToIgnoreCase(b.plant.getNamaLokal());
        });

        List<Plant> finalPlants = new ArrayList<>();
        for (ScoredPlant sp : scoredResults) {
            finalPlants.add(sp.plant);
        }
        return finalPlants;
    }

    private int scoreTokenAgainstPlant(String token, String idLower, String lokalLower, String ilmiahLower,
                                       String sinonimLower, String kelompokLower, String kategoriLower,
                                       String keluargaLower, String deskripsiLower, String karakteristikLower,
                                       String fullCorpus) {
        List<String> expanded = expandTokenSynonyms(token);
        int best = 0;
        for (String term : expanded) {
            int s = 0;
            if (lokalLower.contains(term) || idLower.contains(term)) s = Math.max(s, 30);
            else if (ilmiahLower.contains(term)) s = Math.max(s, 30);
            else if (sinonimLower.contains(term)) s = Math.max(s, 25);
            else if (kelompokLower.contains(term) || kategoriLower.contains(term) || keluargaLower.contains(term)) s = Math.max(s, 20);
            else if (deskripsiLower.contains(term) || karakteristikLower.contains(term)) s = Math.max(s, 16);
            else if (fullCorpus.contains(term)) s = Math.max(s, 12);
            best = Math.max(best, s);
        }
        return best;
    }

    private static final Map<String, List<String>> TOKEN_THESAURUS = new HashMap<>();
    static {
        // Common Indonesian / English / Botanical synonyms
        registerTokenSynonyms("anggrek", "orchid", "orchidaceae", "phalaenopsis", "dendrobium", "vanda", "grammatophyllum", "spathoglottis");
        registerTokenSynonyms("mawar", "rose", "roses", "rosa", "rosaceae");
        registerTokenSynonyms("krisan", "seruni", "chrysanthemum", "mum", "mums", "aster");
        registerTokenSynonyms("lili", "lily", "lilium", "liliaceae", "bakung", "cala", "calla", "zantedeschia");
        registerTokenSynonyms("anthurium", "kuping gajah", "araceae", "jemani", "jenmanii", "gelombang cinta", "flamingo");
        registerTokenSynonyms("alpinia", "lengkuas", "laos", "honje", "kecombrang", "jahe", "ginger", "zingiberaceae");
        registerTokenSynonyms("anyelir", "carnation", "dianthus", "caryophyllaceae", "sweet william");
        registerTokenSynonyms("gerbera", "hebras", "herbras", "daisy", "transvaal");
        registerTokenSynonyms("gladiol", "gladiolus", "iridaceae", "pedang");
        registerTokenSynonyms("sedap malam", "tuberose", "polianthes", "amaryllidaceae", "harum malam");
        registerTokenSynonyms("belang", "variegata", "variegated", "bercorak", "bicolor", "dua warna", "polkadot", "totol", "bintik", "motif");
        registerTokenSynonyms("harum", "wangi", "beraroma", "aromatik", "fragrant", "parfum", "semerbak");
        registerTokenSynonyms("mini", "kecil", "kerdil", "mungil", "pendek", "dwarf", "miniature");
        registerTokenSynonyms("besar", "raksasa", "jumbo", "giant", "tinggi", "grandiflorus");
        registerTokenSynonyms("rambat", "merambat", "climbing", "pagar", "dinding", "pergola", "kanopi");
        registerTokenSynonyms("gantung", "akar gantung", "menggantung", "epifit", "tempel");
        registerTokenSynonyms("potong", "buket", "karang bunga", "vas", "dekorasi", "pernikahan");
        registerTokenSynonyms("beludru", "velvet", "urat putih", "urat perak", "kristal", "mengilap", "mengkilap");
        registerTokenSynonyms("laba-laba", "spider", "sendok", "spoon", "bola", "pompon", "kancing", "terompet", "corong", "cangkang", "kerang", "kubis");
        registerTokenSynonyms("kutu", "kutu daun", "aphid", "aphids", "phis");
        registerTokenSynonyms("trips", "thrips", "keperakan");
        registerTokenSynonyms("tungau", "tungau merah", "mite", "spider mite", "jaring");
        registerTokenSynonyms("ulat", "ulat grayak", "spodoptera", "berlubang");
        registerTokenSynonyms("gulma", "rumput", "axonopus");
        registerTokenSynonyms("jamur", "fungi", "kapang", "botrytis", "fusarium", "rhizoctonia", "alternaria", "puccinia");
        registerTokenSynonyms("pupuk", "npk", "kompos", "kandang", "poc", "organik", "nutrisi", "fosfor", "kalium", "nitrogen");
        registerTokenSynonyms("media", "pakis", "arang", "sekam", "cocopeat", "sabut", "pasir", "tanah", "porous", "drainase");
    }

    private static void registerTokenSynonyms(String... terms) {
        List<String> list = Arrays.asList(terms);
        for (String t : terms) {
            TOKEN_THESAURUS.put(t.toLowerCase(Locale.ROOT), list);
        }
    }

    private List<String> expandTokenSynonyms(String token) {
        List<String> syns = TOKEN_THESAURUS.get(token);
        if (syns != null) {
            return syns;
        }
        return Collections.singletonList(token);
    }

    private String normalizeQueryText(String raw) {
        String s = raw.trim().toLowerCase(Locale.ROOT);
        // Common Indonesian colloquial normalizations
        s = s.replace(" enggak ", " tidak ")
             .replace(" gak ", " tidak ")
             .replace(" ga ", " tidak ")
             .replace(" nggak ", " tidak ")
             .replace(" tak ", " tidak ")
             .replace(" bgt ", " sangat ")
             .replace(" banget ", " sangat ")
             .replace(" yg ", " yang ")
             .replace(" dgn ", " dengan ")
             .replace(" utk ", " untuk ")
             .replace(" krn ", " karena ");
        return s;
    }

    private static class ScoredPlant {
        final Plant plant;
        final int score;

        ScoredPlant(Plant plant, int score) {
            this.plant = plant;
            this.score = score;
        }
    }

    private String detectGenusFacet(String q) {
        if (q.contains("mawar kuno") || q.contains("mawar klasik") || q.contains("old garden rose") || q.contains("antique rose")) return "mawar kuno";
        if (q.contains("mawar modern") || q.contains("modern rose")) return "mawar modern";
        if (q.contains("mawar") || q.contains("rosa ") || q.equals("rosa") || q.contains("rosaceae")) return "mawar";
        if (q.contains("anggrek") || q.contains("orchid") || q.contains("orchidaceae")) return "anggrek";
        if (q.contains("anthurium bunga") || q.contains("kuping gajah bunga") || q.contains("flamingo flower")) return "anthurium_bunga";
        if (q.contains("anthurium daun") || q.contains("kuping gajah daun")) return "anthurium_daun";
        if (q.contains("anthurium") || q.contains("kuping gajah") || q.contains("gelombang cinta") || q.contains("jemani") || q.contains("jenmanii") || q.contains("araceae")) return "anthurium";
        if (q.contains("alpinia") || q.contains("lengkuas") || q.contains("laos") || q.contains("honje") || q.contains("kecombrang") || q.contains("jahe cangkang") || q.contains("jahe belang") || q.contains("jahe merah") || q.contains("zingiberaceae")) return "alpinia";
        if (q.contains("anyelir") || q.contains("carnation") || q.contains("dianthus") || q.contains("sweet william") || q.contains("caryophyllaceae")) return "anyelir";
        if (q.contains("gerbera") || q.contains("hebras") || q.contains("herbras") || q.contains("transvaal daisy")) return "gerbera";
        if (q.contains("gladiol") || q.contains("gladiolus") || q.contains("iridaceae") || q.contains("sword lily")) return "gladiol";
        if (q.contains("krisan") || q.contains("seruni") || q.contains("chrysanthemum") || q.contains("asteraceae")) {
            if (q.contains("krisan") || q.contains("seruni") || q.contains("chrysanthemum")) return "krisan";
        }
        if (q.contains("lili") || q.contains("lily") || q.contains("lilium") || q.contains("liliaceae") || q.contains("zantedeschia") || q.contains("bunga kala")) return "lili";
        if (q.contains("sedap malam") || q.contains("tuberose") || q.contains("polianthes") || q.contains("amaryllidaceae")) return "sedap malam";
        return null;
    }

    private String detectColorFacet(String q) {
        if (q.contains("merah muda") || q.contains("pink") || q.contains("fuchsia") || q.contains("salmon") || q.contains("coral") || q.contains("peach")) return "Pink";
        if (q.contains("putih") || q.contains("white") || q.contains("ivory") || q.contains("gading") || q.contains("salju")) return "Putih";
        if (q.contains("merah") || q.contains("red") || q.contains("crimson") || q.contains("maroon") || q.contains("burgundy") || q.contains("merah darah") || q.contains("merah menyala") || q.contains("merah tua")) return "Merah";
        if (q.contains("kuning") || q.contains("yellow") || q.contains("emas") || q.contains("gold") || q.contains("lemon")) return "Kuning";
        if (q.contains("ungu") || q.contains("purple") || q.contains("violet") || q.contains("lavender") || q.contains("lilac") || q.contains("magenta")) return "Ungu";
        if (q.contains("oranye") || q.contains("jingga") || q.contains("orange") || q.contains("apricot") || q.contains("terracotta")) return "Oranye";
        if (q.contains("hijau") || q.contains("green") || q.contains("lime") || q.contains("chartreuse") || q.contains("perak")) return "Hijau";
        if (q.contains("krem") || q.contains("cream")) return "Krem";
        if (q.contains("biru") || q.contains("blue")) return "Biru";
        return null;
    }

    private String detectLightFacet(String q) {
        if (q.contains("tanpa sinar") || q.contains("cahaya tidak langsung") || q.contains("indirect light")
                || q.contains("dalam ruangan") || q.contains("indoor") || q.contains("dekat jendela")
                || q.contains("5000 lux") || q.contains("10000 lux")) {
            return "TANPA_SINAR";
        }
        if (q.contains("tempat teduh") || q.contains("teduh") || q.contains("naungan")
                || q.contains("redup") || q.contains("minim cahaya") || q.contains("sedikit cahaya")
                || q.contains("semi teduh") || q.contains("setengah teduh") || q.contains("partial shade")
                || q.contains("matahari pagi")) {
            return "TEDUH";
        }
        if (q.contains("banyak cahaya") || q.contains("matahari penuh") || q.contains("cahaya penuh")
                || q.contains("sinar langsung") || q.contains("sinar matahari langsung")
                || q.contains("terik") || q.contains("full sun") || q.contains("outdoor panas")
                || q.contains("butuh banyak matahari") || q.contains("cahaya tinggi")) {
            return "PENUH";
        }
        if (q.contains("hari pendek") || q.contains("fotoperiode") || q.contains("short day")) {
            return "HARI_PENDEK";
        }
        return null;
    }

    private String detectWaterFacet(String q) {
        if (q.contains("sedikit air") || q.contains("hemat air") || q.contains("jarang disiram")
                || q.contains("tahan kering") || q.contains("tidak butuh banyak air") || q.contains("150 ml")
                || q.contains("200 ml") || q.contains("penyiraman epifit") || q.contains("penyiraman anthurium")) {
            return "SEDIKIT";
        }
        if (q.contains("banyak air") || q.contains("sering disiram") || q.contains("air banyak")
                || q.contains("penyiraman intensif") || q.contains("500 ml") || q.contains("400 ml")
                || q.contains("penyiraman tanah") || q.contains("penyiraman terestrial")) {
            return "BANYAK";
        }
        return null;
    }

    private Boolean detectAromaFacet(String q) {
        if (q.contains("tidak harum") || q.contains("tidak beraroma") || q.contains("tanpa aroma") || q.contains("tidak wangi")) {
            return Boolean.FALSE;
        }
        if (q.contains("aroma harum") || q.contains("harum") || q.contains("wangi") || q.contains("beraroma")
                || q.contains("aromatik") || q.contains("semerbak") || q.contains("parfum") || q.contains("fragrant")) {
            return Boolean.TRUE;
        }
        return null;
    }

    private String detectThreatFacet(String q) {
        if (q.contains("kutu daun") || q.contains("aphid") || q.contains("aphis") || q.contains("gossypii")
                || q.contains("daun keriting") || q.contains("embun madu") || q.contains("daun lengket")) return "HamaKutuDaun";
        if (q.contains("thrips") || q.contains("trips") || q.contains("parvispinus")
                || q.contains("bercak keperakan") || q.contains("garis keperakan")) return "HamaThrips";
        if (q.contains("tungau merah") || q.contains("tungau") || q.contains("spider mite") || q.contains("tetranychus")
                || q.contains("jaring halus") || q.contains("jaring laba-laba") || q.contains("bintik kuning")) return "HamaTungauMerah";
        if (q.contains("ulat grayak") || q.contains("ulat") || q.contains("spodoptera") || q.contains("armyworm")
                || q.contains("daun berlubang") || q.contains("habis tinggal tulang daun")) return "HamaUlatGrayak";
        if (q.contains("gulma") || q.contains("rumput liar") || q.contains("axonopus") || q.contains("tanaman pengganggu")) return "HamaGulmaRumput";
        if (q.contains("bercak daun") || q.contains("bintik daun") || q.contains("alternaria") || q.contains("leaf spot")
                || q.contains("bercak cokelat") || q.contains("nekrosis")) return "PenyakitBercakDaun";
        if (q.contains("botrytis") || q.contains("busuk bunga") || q.contains("kapang abu") || q.contains("jamur abu")
                || q.contains("gray mold") || q.contains("cinerea")) return "PenyakitBotrytis";
        if (q.contains("busuk akar") || q.contains("fusarium") || q.contains("oxysporum") || q.contains("root rot")
                || q.contains("akar hitam") || q.contains("akar lembek") || q.contains("layu mendadak")) return "PenyakitBusukAkar";
        if (q.contains("busuk batang") || q.contains("rhizoctonia") || q.contains("solani") || q.contains("stem rot")
                || q.contains("pangkal batang menghitam") || q.contains("batang berlendir")) return "PenyakitBusukBatang";
        if (q.contains("karat daun") || q.contains("puccinia") || q.contains("rust disease") || q.contains("bintil oranye")
                || q.contains("tepung oranye") || q.contains("jamur karat")) return "PenyakitKaratDaun";
        if (q.contains("mikroplastik") || q.contains("pencemaran plastik")) return "PencemaranMikroplastik";
        if (q.contains("logam berat") || q.contains("timbal") || q.contains("kadmium")) return "PencemaranLogamBerat";
        if (q.contains("residu pestisida") || q.contains("sisa pestisida")) return "PencemaranResiduPestisida";
        return null;
    }

    private String detectDifficultyFacet(String q) {
        if (q.contains("sangat mudah") || q.contains("paling mudah")) return "sangat mudah";
        if (q.contains("mudah dirawat") || q.contains("perawatan mudah") || q.contains("pemula")
                || q.contains("gampang dirawat") || q.contains("anti gagal") || q.contains("tahan banting")) return "mudah";
        if (q.contains("sulit dirawat") || q.contains("perawatan sulit") || q.contains("tingkat sulit")
                || q.contains("butuh keahlian") || q.contains("kolektor")) return "sulit";
        if (q.contains("kesulitan sedang") || q.contains("tingkat sedang")) return "sedang";
        return null;
    }

    private String detectPropagationFacet(String q) {
        if (q.contains("stek") || q.contains("setek") || q.contains("cutting") || q.contains("potong batang")) return "stek";
        if (q.contains("umbi") || q.contains("bulb") || q.contains("tuber")) return "umbi";
        if (q.contains("pisah rumpun") || q.contains("anakan") || q.contains("division") || q.contains("memisahkan rumpun")) return "pisah rumpun";
        if (q.contains("kultur jaringan") || q.contains("in vitro") || q.contains("in-vitro") || q.contains("tissue culture")) return "kultur jaringan";
        if (q.contains("semai biji") || q.contains("dari biji") || q.contains("benih") || q.contains("generatif")) return "biji";
        if (q.contains("cangkok") || q.contains("marcotting") || q.contains("air layering")) return "cangkok";
        return null;
    }

    private String detectMediaFacet(String q) {
        if (q.contains("pakis") || q.contains("cacahan pakis")) return "pakis";
        if (q.contains("arang kayu") || q.contains("media arang")) return "arang";
        if (q.contains("sekam bakar") || q.contains("arang sekam") || q.contains("media sekam")) return "sekam";
        if (q.contains("sabut kelapa") || q.contains("cocopeat") || q.contains("coco peat") || q.contains("cocofiber")) return "sabut kelapa";
        if (q.contains("tanah liat") || q.contains("tanah berpasir") || q.contains("campuran tanah")) return "tanah";
        return null;
    }

    private String detectTemperatureFacet(String q) {
        if (q.contains("suhu dingin") || q.contains("udara dingin") || q.contains("15 derajat") || q.contains("15°c")) return "dingin";
        if (q.contains("suhu sejuk") || q.contains("udara sejuk") || q.contains("18°c") || q.contains("24°c")) return "sejuk";
        if (q.contains("suhu hangat") || q.contains("iklim tropis") || q.contains("28°c")) return "hangat";
        if (q.contains("suhu panas") || q.contains("tahan panas") || q.contains("cuaca panas")) return "panas";
        return null;
    }

    private String detectHumidityFacet(String q) {
        if (q.contains("kelembapan tinggi") || q.contains("udara lembap") || q.contains("sangat lembap") || q.contains("70%") || q.contains("80%")) return "tinggi";
        if (q.contains("kelembapan sedang")) return "sedang";
        if (q.contains("kelembapan rendah") || q.contains("udara kering")) return "rendah";
        return null;
    }

    private String detectFertilizerFacet(String q) {
        if (q.contains("npk generatif") || q.contains("pupuk bunga") || q.contains("booster bunga") || q.contains("tinggi fosfor")) return "generatif";
        if (q.contains("npk vegetatif") || q.contains("pupuk daun") || q.contains("tinggi nitrogen")) return "vegetatif";
        if (q.contains("npk seimbang") || q.contains("16:16:16") || q.contains("16-16-16")) return "seimbang";
        if (q.contains("pupuk organik cair") || q.contains("pupuk cair") || q.contains(" poc ")) return "organik cair";
        if (q.contains("pupuk kandang") || q.contains("kompos")) return "kandang";
        return null;
    }

    private String detectAltitudeFacet(String q) {
        if (q.contains("lembang") || q.contains("1200 mdpl") || q.contains("1800 mdpl")) return "lembang";
        if (q.contains("bandung") || q.contains("700 mdpl")) return "bandung";
        if (q.contains("bogor") || q.contains("200 mdpl") || q.contains("400 mdpl")) return "bogor";
        if (q.contains("jakarta") || q.contains("pantai") || q.contains("pesisir")) return "jakarta";
        if (q.contains("dataran tinggi") || q.contains("pegunungan")) return "dataran_tinggi";
        if (q.contains("dataran rendah")) return "dataran_rendah";
        return null;
    }

    private String detectSupportFacet(String q) {
        if (q.contains("ajir bambu") || q.contains("penyangga bambu") || q.contains("tongkat bambu")) return "ajir";
        if (q.contains("kawat ram") || q.contains("penyangga kawat") || q.contains("teralis")) return "kawat";
        if (q.contains("parang kayu") || q.contains("penyangga kayu")) return "kayu";
        if (q.contains("butuh penyangga") || q.contains("memerlukan penyangga")) return "any_support";
        return null;
    }

    private String detectAestheticCategoryFacet(String q) {
        if (q.contains("bunga potong") || q.contains("cut flower") || q.contains("untuk buket") || q.contains("rangkaian bunga")) return "potong";
        if (q.contains("hias daun") || q.contains("tanaman daun") || q.contains("foliage")) return "daun";
        if (q.contains("hias pagar") || q.contains("hias dinding") || q.contains("tanaman rambat")) return "pagar";
        if (q.contains("hias taman") || q.contains("tanaman taman") || q.contains("outdoor")) return "taman";
        if (q.contains("hias gantung") || q.contains("tanaman gantung")) return "gantung";
        return null;
    }

    private String detectSizeFacet(String q) {
        if (q.contains("ukuran kecil") || q.contains("berukuran kecil") || q.contains("tanaman mini")
                || q.contains("tanaman mungil") || q.contains("tanaman kerdil") || q.contains("pot kecil")) {
            return "SMALL";
        }
        if (q.contains("ukuran besar") || q.contains("berukuran besar") || q.contains("tanaman tinggi")
                || q.contains("tanaman raksasa") || q.contains("tanaman jumbo")) {
            return "LARGE";
        }
        return null;
    }

    private boolean plantHasColor(Plant p, String color) {
        for (String c : p.getWarnaList()) {
            if (c.equalsIgnoreCase(color)) {
                return true;
            }
        }
        return p.getWarna() != null && p.getWarna().toLowerCase(Locale.ROOT).contains(color.toLowerCase(Locale.ROOT));
    }

    private boolean plantMatchesLight(Plant p, String lightFacet) {
        String lid = p.getPencahayaanId() != null ? p.getPencahayaanId() : "";
        if ("TANPA_SINAR".equals(lightFacet)) {
            return "Cahaya_Terang_Tanpa_Sinar".equalsIgnoreCase(lid) || "Cahaya_Teduh_Parsial".equalsIgnoreCase(lid);
        }
        if ("TEDUH".equals(lightFacet)) {
            return "Cahaya_Teduh_Parsial".equalsIgnoreCase(lid) || "Cahaya_Terang_Tanpa_Sinar".equalsIgnoreCase(lid);
        }
        if ("PENUH".equals(lightFacet)) {
            return "Cahaya_Matahari_Penuh".equalsIgnoreCase(lid) || "CahayaMatahariFull".equalsIgnoreCase(lid);
        }
        if ("HARI_PENDEK".equals(lightFacet)) {
            return "Cahaya_Hari_Pendek".equalsIgnoreCase(lid);
        }
        return false;
    }

    private boolean plantMatchesWater(Plant p, String waterFacet) {
        if ("SEDIKIT".equals(waterFacet)) {
            return isLowWaterPlant(p);
        }
        if ("BANYAK".equals(waterFacet)) {
            return isHighWaterPlant(p);
        }
        return false;
    }

    private boolean plantHasThreat(Plant p, String threatId) {
        for (Pest pest : p.getHamaList()) {
            if (threatId.equalsIgnoreCase(pest.getId())) {
                return true;
            }
        }
        for (Disease dis : p.getPenyakitList()) {
            if (threatId.equalsIgnoreCase(dis.getId())) {
                return true;
            }
        }
        if (p.getPencemaranRingkas() != null) {
            String polNorm = p.getPencemaranRingkas().replace(" ", "").toLowerCase(Locale.ROOT);
            if (polNorm.contains(threatId.toLowerCase(Locale.ROOT))) {
                return true;
            }
        }
        return false;
    }

    private boolean plantMatchesAltitude(Plant p, String altFacet) {
        String dat = safeLower(p.getDataran());
        String suhu = safeLower(p.getSuhu());
        if ("dataran_tinggi".equals(altFacet)) {
            return dat.contains("lembang") || dat.contains("bandung") || suhu.contains("dingin") || suhu.contains("sejuk");
        }
        if ("dataran_rendah".equals(altFacet)) {
            return dat.contains("bogor") || dat.contains("jakarta") || suhu.contains("hangat") || suhu.contains("panas");
        }
        return dat.contains(altFacet);
    }

    private boolean plantMatchesSupport(Plant p, String supFacet) {
        String sup = safeLower(p.getPenyangga());
        if ("any_support".equals(supFacet)) {
            return !sup.contains("tidak wajib") || "ClimbingRose".equals(p.getId());
        }
        return sup.contains(supFacet) || ("kawat".equals(supFacet) && "ClimbingRose".equals(p.getId()));
    }

    private boolean plantMatchesAestheticCategory(Plant p, String catFacet) {
        String kat = safeLower(p.getKategori());
        if ("potong".equals(catFacet)) return kat.contains("potong");
        if ("daun".equals(catFacet)) return kat.contains("daun");
        if ("pagar".equals(catFacet)) return kat.contains("pagar") || kat.contains("dinding") || "ClimbingRose".equals(p.getId());
        if ("taman".equals(catFacet)) return kat.contains("taman");
        if ("gantung".equals(catFacet)) return kat.contains("gantung") || "AnggrekVanda".equals(p.getId());
        return kat.contains(catFacet);
    }

    private boolean plantMatchesSize(Plant p, String sizeFacet) {
        String corpus = PLANT_SEARCH_CORPUS.getOrDefault(p.getId(), "");
        String tinggi = safeLower(p.getTinggi());
        if ("SMALL".equals(sizeFacet)) {
            return corpus.contains("mini") || corpus.contains("kerdil") || tinggi.contains("15-") || tinggi.contains("20-30") || tinggi.contains("20-40");
        }
        if ("LARGE".equals(sizeFacet)) {
            return corpus.contains("raksasa") || corpus.contains("besar") || tinggi.contains("meter") || tinggi.contains("100-") || tinggi.contains("120-") || tinggi.contains("90-150");
        }
        return true;
    }

    private static final Set<String> BASIC_CONNECTOR_WORDS = new LinkedHashSet<>(Arrays.asList(
        "bunga", "tanaman", "hias", "yang", "memiliki", "dengan", "berwarna", "warna",
        "membutuhkan", "butuh", "perlu", "cocok", "di", "tempat", "pada", "untuk",
        "jenis", "kategori", "kelompok", "rentan", "terhadap", "terserang", "terkena",
        "dan", "atau", "dari", "ke", "dalam", "adalah", "itu", "ini", "cari", "tolong",
        "tampilkan", "daftar", "semua", "apa", "saja", "punya", "ada", "bisa", "tumbuh"
    ));

    private static final Set<String> STOP_WORDS = new LinkedHashSet<>(Arrays.asList(
        "bunga", "tanaman", "hias", "yang", "memiliki", "dengan", "berwarna", "warna",
        "membutuhkan", "butuh", "perlu", "cocok", "di", "tempat", "pada", "untuk",
        "jenis", "kategori", "kelompok", "rentan", "terhadap", "terserang", "terkena",
        "hama", "penyakit", "dan", "atau", "dari", "ke", "dalam", "adalah", "banyak",
        "sedikit", "air", "cahaya", "sinar", "matahari", "penuh", "teduh", "parsial",
        "langsung", "tidak", "aroma", "harum", "wangi", "beraroma", "kutu", "daun",
        "akar", "batang", "busuk", "bercak", "karat", "tungau", "ulat", "grayak",
        "thrips", "trips", "botrytis", "gulma", "rumput", "putih", "merah", "muda",
        "pink", "kuning", "ungu", "oranye", "jingga", "hijau", "krem", "biru",
        "mawar", "anggrek", "anthurium", "alpinia", "anyelir", "gerbera", "gladiol",
        "krisan", "lili", "lily", "sedap", "malam", "modern", "kuno", "klasik",
        "mudah", "sulit", "dirawat", "perawatan", "pemula", "stek", "setek", "umbi",
        "pisah", "rumpun", "kultur", "jaringan", "biji", "benih", "cangkok",
        "pakis", "arang", "sekam", "sabut", "kelapa", "tanah", "liat", "pasir",
        "suhu", "dingin", "sejuk", "hangat", "panas", "kelembapan", "lembap", "kering",
        "tinggi", "rendah", "sedang", "dataran", "bogor", "bandung", "lembang", "jakarta",
        "pupuk", "npk", "generatif", "vegetatif", "seimbang", "organik", "cair", "kandang",
        "ajir", "bambu", "kawat", "ram", "parang", "kayu", "penyangga",
        "ukuran", "berukuran", "kecil", "besar", "pot", "taman", "potong", "pagar", "dinding",
        "gantung", "ruangan", "indoor", "outdoor", "naungan", "redup", "terik", "hemat",
        "jarang", "sering", "disiram", "penyiraman", "pencahayaan", "sangat", "paling",
        "cari", "tolong", "tampilkan", "daftar", "semua", "apa", "saja", "punya", "ada",
        "bisa", "tumbuh", "iklim", "tropis", "udara", "cuaca", "musim", "hujan"
    ));

    private List<String> extractResidualTokens(String q) {
        String cleaned = q.replaceAll("[^a-z0-9\\s_-]", " ");
        String[] parts = cleaned.split("\\s+");
        List<String> residual = new ArrayList<>();
        for (String part : parts) {
            if (part.length() < 2) continue;
            if (!STOP_WORDS.contains(part)) {
                residual.add(part);
            }
        }
        return residual;
    }

    private static String extractLocalName(String uri) {
        if (uri == null) return "";
        int hash = uri.lastIndexOf('#');
        if (hash >= 0 && hash < uri.length() - 1) {
            return uri.substring(hash + 1);
        }
        int slash = uri.lastIndexOf('/');
        if (slash >= 0 && slash < uri.length() - 1) {
            return uri.substring(slash + 1);
        }
        return uri;
    }

    private static String firstOrDefault(List<String> list, String def) {
        return (list != null && !list.isEmpty() && list.get(0) != null && !list.get(0).isEmpty())
                ? list.get(0) : def;
    }

    private static void addIfPresent(List<String> target, String label, List<String> values) {
        if (values != null && !values.isEmpty() && !values.get(0).isEmpty()) {
            target.add(label + ": " + values.get(0));
        }
    }

    private static String safeLower(String s) {
        return s != null ? s.toLowerCase(Locale.ROOT) : "";
    }

    public static String formatIdentifier(String id) {
        if (id == null || id.isEmpty()) return "-";
        String s = id.replace('_', ' ');
        s = s.replaceAll("([a-z])([A-Z])", "$1 $2");
        return s.trim();
    }

    public static String formatLightingLabel(String lightId) {
        if (lightId == null) return "Teduh Parsial (6-8 Jam/hari, 15.000-35.000 Lux)";
        switch (lightId) {
            case "Cahaya_Matahari_Penuh":
            case "CahayaMatahariFull":
                return "Matahari Penuh / Sinar Langsung (8-12 Jam/hari, 30.000-65.000 Lux)";
            case "Cahaya_Teduh_Parsial":
                return "Teduh Parsial / Naungan Ringan (6-8 Jam/hari, 15.000-35.000 Lux)";
            case "Cahaya_Terang_Tanpa_Sinar":
                return "Terang Tanpa Sinar Langsung (10-12 Jam/hari, 5.000-15.000 Lux)";
            case "Cahaya_Hari_Pendek":
                return "Fotoperiode Hari Pendek (maks. 11 Jam Terang, 20.000-45.000 Lux)";
            default:
                return formatIdentifier(lightId);
        }
    }

    public static String formatWateringLabel(String waterId) {
        if (waterId == null) return "Penyiraman Media Tanah (1 kali/hari, 500 ml, Pagi hari)";
        switch (waterId) {
            case "Penyiraman_Epifit":
                return "Penyiraman Epifit Hemat Air (2 kali/hari, 200 ml, Pagi dan sore)";
            case "Penyiraman_Anthurium":
                return "Penyiraman Anthurium Lembap Porous (2 kali/hari, 150 ml, Pagi dan sore)";
            case "Penyiraman_Terestrial":
                return "Penyiraman Terestrial Terukur (1 kali/hari, 400 ml, Pagi hari)";
            case "Penyiraman_Umbi":
                return "Penyiraman Tanaman Umbi (1 kali/hari, 300 ml, Sore hari)";
            case "Penyiraman_Tanah":
                return "Penyiraman Media Tanah (1 kali/hari, 500 ml, Pagi hari)";
            default:
                return formatIdentifier(waterId);
        }
    }

    public static String formatHumidityLabel(String humId) {
        if (humId == null) return "Kelembapan Sedang (50% - 70%, Optimal 60%)";
        switch (humId) {
            case "Tinggi_Epifit":
                return "Kelembapan Tinggi Epifit (70% - 90%, Optimal 80%)";
            case "Rendah_Kering":
                return "Kelembapan Rendah (30% - 50%, Optimal 40%)";
            case "Sedang_Taman":
                return "Kelembapan Sedang Taman (50% - 70%, Optimal 60%)";
            default:
                return formatIdentifier(humId);
        }
    }

    public static String formatTemperatureLabel(String tempId) {
        if (tempId == null) return "Suhu Sejuk Stabil (18°C - 28°C, Optimal 24°C)";
        switch (tempId) {
            case "Suhu_Dingin_Krisan":
                return "Suhu Dingin Sejuk (15°C - 25°C, Optimal 20°C)";
            case "Suhu_Hangat_Tropis":
                return "Suhu Hangat Tropis (20°C - 35°C, Optimal 28°C)";
            case "Suhu_Panas_DataranRendah":
                return "Suhu Panas Dataran Rendah (24°C - 38°C, Optimal 30°C)";
            case "Suhu_Sejuk_Stabil":
                return "Suhu Sejuk Stabil (18°C - 28°C, Optimal 24°C)";
            default:
                return formatIdentifier(tempId);
        }
    }

    public static String formatMediaLabel(String mediaId) {
        if (mediaId == null) return "Campuran Tanah Liat & Pasir (pH 6.5, Drainase Sedang)";
        switch (mediaId) {
            case "MediaPakisCacah":
                return "Pakis Cacah (Serat batang pakis steril, Drainase Tinggi, pH 6.0)";
            case "MediaArangKayu":
                return "Arang Kayu (Porous, anti-jamur, Drainase Sangat Tinggi, pH 7.0)";
            case "MediaSabutKelapa":
                return "Sabut Kelapa / Cocopeat (Menahan air, kaya kalium, pH 5.8)";
            case "MediaSekamBakar":
                return "Sekam Bakar (Porous, steril, kaya silika, Drainase Tinggi, pH 6.5)";
            case "MediaTanahLiatPasir":
                return "Campuran Tanah Liat & Pasir (Kaya mineral, Drainase Sedang, pH 6.5)";
            default:
                return formatIdentifier(mediaId);
        }
    }

    public static String formatFertilizerLabel(String pupukId) {
        if (pupukId == null) return "Pupuk NPK Seimbang 16-16-16 (2 gram/liter air, 1 kali/minggu)";
        switch (pupukId) {
            case "Pupuk_NPK_Generatif":
                return "Pupuk NPK Generatif Tinggi P & K (2 gram/liter air, 2 minggu sekali — memacu bunga)";
            case "Pupuk_NPK_Vegetatif":
                return "Pupuk NPK Vegetatif Tinggi Nitrogen (2 gram/liter air, 2 minggu sekali — pertumbuhan daun & tunas)";
            case "Pupuk_NPK_Seimbang":
                return "Pupuk NPK Seimbang 16:16:16 (2 gram/liter air, 1 kali/minggu — nutrisi rutin)";
            case "Pupuk_Cair_Organik":
                return "Pupuk Organik Cair / POC (5 ml/liter air, 1 kali/minggu)";
            case "Pupuk_Kandang":
                return "Pupuk Kandang Fermentasi (200 gram/pot, 1 bulan sekali)";
            default:
                return formatIdentifier(pupukId);
        }
    }

    public static String formatPropagationLabel(String budidayaId) {
        if (budidayaId == null) return "Stek Batang";
        switch (budidayaId) {
            case "BudidayaStek":
                return "Stek Batang (Vegetatif, estimasi 1-2 Bulan)";
            case "BudidayaPisahRumpun":
                return "Pemisahan Rumpun / Anakan (Vegetatif, estimasi 1-2 Bulan)";
            case "BudidayaUmbi":
                return "Penanaman Umbi (Vegetatif, estimasi 2-3 Bulan)";
            case "BudidayaBiji":
                return "Penyemaian Biji (Generatif, estimasi 3-4 Bulan)";
            case "BudidayaCangkok":
                return "Cangkok Batang (Vegetatif, estimasi 1-2 Bulan)";
            case "BudidayaKulturJaringan":
                return "Kultur Jaringan / In-Vitro (Vegetatif, estimasi 6-12 Bulan)";
            default:
                return formatIdentifier(budidayaId);
        }
    }

    public static String formatDataranLabel(String dataranId) {
        if (dataranId == null) return "Dataran Bogor (200-400 mdpl, Lembap 24-32°C)";
        switch (dataranId) {
            case "DataranLembang":
                return "Dataran Tinggi Lembang (1.200-1.800 mdpl, Dingin 15-22°C)";
            case "DataranBandung":
                return "Dataran Tinggi Bandung (700-1.200 mdpl, Sejuk 18-25°C)";
            case "DataranJakarta":
                return "Dataran Rendah Jakarta (0-100 mdpl, Panas Lembap 28-35°C)";
            case "DataranBogor":
                return "Dataran Bogor (200-400 mdpl, Lembap 24-32°C)";
            default:
                return formatIdentifier(dataranId);
        }
    }
}
