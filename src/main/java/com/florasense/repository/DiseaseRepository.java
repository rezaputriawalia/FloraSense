package com.florasense.repository;

import com.florasense.config.OntologyConfig;
import com.florasense.config.OntologyLoader;
import com.florasense.model.Disease;
import com.florasense.model.Pest;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.apache.jena.query.Query;
import org.apache.jena.query.QueryExecution;
import org.apache.jena.query.QueryExecutionFactory;
import org.apache.jena.query.QueryFactory;
import org.apache.jena.query.QuerySolution;
import org.apache.jena.query.ResultSet;
import org.apache.jena.rdf.model.Model;

public class DiseaseRepository {

    private static final String NS = OntologyConfig.ONTOLOGY_NAMESPACE;
    private static final String RDF_NS = OntologyConfig.RDF_NAMESPACE;
    private static final String RDFS_NS = OntologyConfig.RDFS_NAMESPACE;

    public Map<String, Pest> findAllPestsMap() {
        Model model = OntologyLoader.loadOntology();
        Map<String, Pest> map = new LinkedHashMap<>();

        String sparql =
            "PREFIX : <" + NS + ">\n" +
            "PREFIX rdf: <" + RDF_NS + ">\n" +
            "PREFIX rdfs: <" + RDFS_NS + ">\n" +
            "SELECT DISTINCT ?hama ?spesies ?bagian ?gejala ?cara ?keparahan WHERE {\n" +
            "  ?hama rdf:type/rdfs:subClassOf* :Hama .\n" +
            "  OPTIONAL { ?hama :SpesiesHama ?spesies }\n" +
            "  OPTIONAL { ?hama :BagianYangDiserang ?bagian }\n" +
            "  OPTIONAL { ?hama :GejalaHama ?gejala }\n" +
            "  OPTIONAL { ?hama :CaraPengendalianHama ?cara }\n" +
            "  OPTIONAL { ?hama :TingkatKeparahan ?keparahan }\n" +
            "}";

        Query query = QueryFactory.create(sparql);
        try (QueryExecution qe = QueryExecutionFactory.create(query, model)) {
            ResultSet rs = qe.execSelect();
            while (rs.hasNext()) {
                QuerySolution sol = rs.next();
                String uri = sol.getResource("hama").getURI();
                String id = extractLocalName(uri);
                String name = formatThreatName(id);
                String species = getLiteral(sol, "spesies", "-");
                String part = getLiteral(sol, "bagian", "Daun, Tunas & Bunga");
                String symptoms = getLiteral(sol, "gejala", "Kerusakan jaringan tanaman akibat serangan hama");
                String control = getLiteral(sol, "cara", "Sanitasi kebun dan penyemprotan insektisida nabati/selektif");
                String severity = getLiteral(sol, "keparahan", "Sedang");
                map.put(id, new Pest(id, name, species, part, symptoms, control, severity));
            }
        }
        return map;
    }

    public Map<String, Disease> findAllDiseasesMap() {
        Model model = OntologyLoader.loadOntology();
        Map<String, Disease> map = new LinkedHashMap<>();

        String sparql =
            "PREFIX : <" + NS + ">\n" +
            "PREFIX rdf: <" + RDF_NS + ">\n" +
            "PREFIX rdfs: <" + RDFS_NS + ">\n" +
            "SELECT DISTINCT ?penyakit ?patogen ?bagian ?gejala ?keparahan WHERE {\n" +
            "  ?penyakit rdf:type/rdfs:subClassOf* :Penyakit .\n" +
            "  OPTIONAL { ?penyakit :PenyebabPatogen ?patogen }\n" +
            "  OPTIONAL { ?penyakit :MenyerangBagian ?bagian }\n" +
            "  OPTIONAL { ?penyakit :GejalaPenyakit ?gejala }\n" +
            "  OPTIONAL { ?penyakit :TingkatKeparahan ?keparahan }\n" +
            "}";

        Query query = QueryFactory.create(sparql);
        try (QueryExecution qe = QueryExecutionFactory.create(query, model)) {
            ResultSet rs = qe.execSelect();
            while (rs.hasNext()) {
                QuerySolution sol = rs.next();
                String uri = sol.getResource("penyakit").getURI();
                String id = extractLocalName(uri);
                String name = formatThreatName(id);
                String pathogen = getLiteral(sol, "patogen", "-");
                String part = getLiteral(sol, "bagian", "Daun, Batang & Akar");
                String symptoms = getLiteral(sol, "gejala", "Infeksi patogen pada jaringan tanaman");
                String severity = getLiteral(sol, "keparahan", "Sedang");
                String control = defaultDiseaseControl(id, pathogen);
                map.put(id, new Disease(id, name, pathogen, part, symptoms, control, severity));
            }
        }
        return map;
    }

    public List<Pest> findAllPests() {
        return new ArrayList<>(findAllPestsMap().values());
    }

    public List<Disease> findAllDiseases() {
        return new ArrayList<>(findAllDiseasesMap().values());
    }

    private static String defaultDiseaseControl(String id, String pathogen) {
        if ("PenyakitBusukAkar".equals(id)) {
            return "Kurangi frekuensi penyiraman, perbaiki drainase media tanam, potong akar yang busuk dengan gunting steril, dan aplikasikan fungisida berbahan aktif Trichoderma atau Mankozeb.";
        }
        if ("PenyakitBusukBatang".equals(id)) {
            return "Jaga sirkulasi udara sekitar pangkal batang, hindari genangan air, isolasi tanaman terinfeksi, dan berikan fungisida sistemik/kontak pada area pangkal batang.";
        }
        if ("PenyakitBotrytis".equals(id)) {
            return "Pangkas kuntum bunga dan daun yang tertutup kapang abu-abu, kurangi kelembapan berlebih di malam hari, jangan menyiram langsung ke kelopak bunga, dan semprotkan fungisida anti-Botrytis.";
        }
        if ("PenyakitKaratDaun".equals(id)) {
            return "Pangkas dan musnahkan daun yang memiliki pustula karat oranye, kurangi kelembapan daun, jaga jarak antar tanaman, dan aplikasikan fungisida berbahan aktif Tembaga atau Triazol.";
        }
        if ("PenyakitBercakDaun".equals(id)) {
            return "Potong daun yang mengalami bercak nekrotik, hindari penyiraman dari atas tajuk pada sore/malam hari, tingkatkan paparan cahaya pagi, dan aplikasikan fungisida spektrum luas.";
        }
        return "Pangkas bagian terinfeksi (" + pathogen + "), perbaiki sanitasi dan aerasi lingkungan, serta aplikasikan fungisida sesuai dosis anjuran.";
    }

    public static String formatThreatName(String id) {
        if (id == null) return "-";
        switch (id) {
            case "HamaKutuDaun": return "Kutu Daun (Aphids)";
            case "HamaThrips": return "Hama Thrips";
            case "HamaTungauMerah": return "Tungau Merah (Spider Mite)";
            case "HamaUlatGrayak": return "Ulat Grayak";
            case "HamaGulmaRumput": return "Gulma Rumput";
            case "PenyakitBercakDaun": return "Penyakit Bercak Daun";
            case "PenyakitBotrytis": return "Penyakit Busuk Bunga (Botrytis)";
            case "PenyakitBusukAkar": return "Penyakit Busuk Akar";
            case "PenyakitBusukBatang": return "Penyakit Busuk Batang";
            case "PenyakitKaratDaun": return "Penyakit Karat Daun";
            default:
                return PlantRepository.formatIdentifier(id);
        }
    }

    private static String extractLocalName(String uri) {
        int idx = uri.lastIndexOf('#');
        return idx >= 0 ? uri.substring(idx + 1) : uri;
    }

    private static String getLiteral(QuerySolution sol, String var, String def) {
        if (sol.contains(var) && sol.get(var) != null && sol.get(var).isLiteral()) {
            return sol.getLiteral(var).getLexicalForm().trim();
        }
        return def;
    }
}
