package com.florasense.repository;

import com.florasense.config.OntologyConfig;
import com.florasense.config.OntologyLoader;
import com.florasense.model.CareGuide;
import com.florasense.model.Plant;
import org.apache.jena.query.Query;
import org.apache.jena.query.QueryExecution;
import org.apache.jena.query.QueryExecutionFactory;
import org.apache.jena.query.QueryFactory;
import org.apache.jena.query.QuerySolution;
import org.apache.jena.query.ResultSet;
import org.apache.jena.rdf.model.Model;

public class CareRepository {

    private static final String NS = OntologyConfig.ONTOLOGY_NAMESPACE;

    public CareGuide findCareGuideByPlant(Plant plant) {
        if (plant == null) {
            return null;
        }
        Model model = OntologyLoader.loadOntology();
        CareGuide guide = new CareGuide();
        guide.setPlantId(plant.getId());
        guide.setPlantName(plant.getNamaLokal());
        guide.setScientificName(plant.getNamaIlmiah());
        guide.setDifficulty(plant.getTingkatKesulitan());

        guide.setWatering(plant.getPenyiraman());
        guide.setLighting(plant.getPencahayaan());
        guide.setTemperature(plant.getSuhu());
        guide.setHumidity(plant.getKelembapan());
        guide.setGrowingMedium(plant.getMediaTanam());
        guide.setFertilization(plant.getPemupukan());
        guide.setPropagationMethod(plant.getMetodeBudidaya());
        guide.setAltitudeLocation(plant.getDataran());
        guide.setSupportTool(plant.getPenyangga());

        String plantUri = NS + plant.getId();

        // 1. Watering details from ontology
        populateWateringDetails(model, plantUri, guide);
        // 2. Lighting details from ontology
        populateLightingDetails(model, plantUri, guide);
        // 3. Temperature details from ontology
        populateTemperatureDetails(model, plantUri, guide);
        // 4. Humidity details from ontology
        populateHumidityDetails(model, plantUri, guide);
        // 5. Growing Medium details from ontology
        populateMediaDetails(model, plantUri, guide);
        // 6. Fertilizer details from ontology
        populateFertilizerDetails(model, plantUri, guide);
        // 7. Propagation details from ontology
        populatePropagationDetails(model, plantUri, guide);

        return guide;
    }

    private void populateWateringDetails(Model model, String plantUri, CareGuide guide) {
        String sparql =
            "PREFIX : <" + NS + ">\n" +
            "SELECT ?w ?freq ?vol ?waktu WHERE {\n" +
            "  <" + plantUri + "> :memerlukanPenyiraman ?w .\n" +
            "  OPTIONAL { ?w :FrekuensiPenyiraman ?freq }\n" +
            "  OPTIONAL { ?w :Volume ?vol }\n" +
            "  OPTIONAL { ?w :WaktuIdeal ?waktu }\n" +
            "} LIMIT 1";
        Query query = QueryFactory.create(sparql);
        try (QueryExecution qe = QueryExecutionFactory.create(query, model)) {
            ResultSet rs = qe.execSelect();
            if (rs.hasNext()) {
                QuerySolution sol = rs.next();
                guide.setWateringFrequency(lit(sol, "freq", "1-2 kali/hari"));
                guide.setWateringVolume(lit(sol, "vol", "250ml"));
                guide.setWateringIdealTime(lit(sol, "waktu", "Pagi (07:00 - 09:00)"));
                return;
            }
        }
        guide.setWateringFrequency("1-2 kali/hari");
        guide.setWateringVolume("250ml");
        guide.setWateringIdealTime("Pagi (07:00 - 09:00)");
    }

    private void populateLightingDetails(Model model, String plantUri, CareGuide guide) {
        String sparql =
            "PREFIX : <" + NS + ">\n" +
            "SELECT ?l ?dur ?min ?max ?opt ?sat WHERE {\n" +
            "  <" + plantUri + "> :memerlukanPencahayaan ?l .\n" +
            "  OPTIONAL { ?l :DurasiPencahayaan ?dur }\n" +
            "  OPTIONAL { ?l :NilaiMinimal ?min }\n" +
            "  OPTIONAL { ?l :NilaiMaksimal ?max }\n" +
            "  OPTIONAL { ?l :NilaiOptimal ?opt }\n" +
            "  OPTIONAL { ?l :Satuan ?sat }\n" +
            "} LIMIT 1";
        Query query = QueryFactory.create(sparql);
        try (QueryExecution qe = QueryExecutionFactory.create(query, model)) {
            ResultSet rs = qe.execSelect();
            if (rs.hasNext()) {
                QuerySolution sol = rs.next();
                String id = sol.getResource("l").getLocalName();
                guide.setLightingType(PlantRepository.formatIdentifier(id));
                guide.setLightingDuration(lit(sol, "dur", "6-8 Jam/hari"));
                String min = lit(sol, "min", "15000");
                String max = lit(sol, "max", "35000");
                String opt = lit(sol, "opt", "25000");
                String sat = lit(sol, "sat", "Lux");
                guide.setLightingLuxRange(min + " - " + max + " " + sat + " (Optimal: " + opt + " " + sat + ")");
                return;
            }
        }
        guide.setLightingType("Cahaya Teduh Parsial");
        guide.setLightingDuration("6-8 Jam/hari");
        guide.setLightingLuxRange("15.000 - 35.000 Lux (Optimal: 25.000 Lux)");
    }

    private void populateTemperatureDetails(Model model, String plantUri, CareGuide guide) {
        String sparql =
            "PREFIX : <" + NS + ">\n" +
            "SELECT ?s ?min ?max ?opt ?sat WHERE {\n" +
            "  <" + plantUri + "> :memerlukanSuhu ?s .\n" +
            "  OPTIONAL { ?s :NilaiMinimal ?min }\n" +
            "  OPTIONAL { ?s :NilaiMaksimal ?max }\n" +
            "  OPTIONAL { ?s :NilaiOptimal ?opt }\n" +
            "  OPTIONAL { ?s :Satuan ?sat }\n" +
            "} LIMIT 1";
        Query query = QueryFactory.create(sparql);
        try (QueryExecution qe = QueryExecutionFactory.create(query, model)) {
            ResultSet rs = qe.execSelect();
            if (rs.hasNext()) {
                QuerySolution sol = rs.next();
                String min = lit(sol, "min", "18");
                String max = lit(sol, "max", "28");
                String opt = lit(sol, "opt", "24");
                String sat = lit(sol, "sat", "°C");
                guide.setTemperatureRange(min + sat + " – " + max + sat);
                guide.setTemperatureOptimal(opt + sat);
                return;
            }
        }
        guide.setTemperatureRange("18°C – 28°C");
        guide.setTemperatureOptimal("24°C");
    }

    private void populateHumidityDetails(Model model, String plantUri, CareGuide guide) {
        String sparql =
            "PREFIX : <" + NS + ">\n" +
            "SELECT ?k ?min ?max ?opt ?sat WHERE {\n" +
            "  <" + plantUri + "> :memerlukanKelembapan ?k .\n" +
            "  OPTIONAL { ?k :NilaiMinimal ?min }\n" +
            "  OPTIONAL { ?k :NilaiMaksimal ?max }\n" +
            "  OPTIONAL { ?k :NilaiOptimal ?opt }\n" +
            "  OPTIONAL { ?k :Satuan ?sat }\n" +
            "} LIMIT 1";
        Query query = QueryFactory.create(sparql);
        try (QueryExecution qe = QueryExecutionFactory.create(query, model)) {
            ResultSet rs = qe.execSelect();
            if (rs.hasNext()) {
                QuerySolution sol = rs.next();
                String min = lit(sol, "min", "50");
                String max = lit(sol, "max", "70");
                String opt = lit(sol, "opt", "60");
                String sat = lit(sol, "sat", "%");
                guide.setHumidityRange(min + sat + " – " + max + sat);
                guide.setHumidityOptimal(opt + sat);
                return;
            }
        }
        guide.setHumidityRange("50% – 70%");
        guide.setHumidityOptimal("60%");
    }

    private void populateMediaDetails(Model model, String plantUri, CareGuide guide) {
        String sparql =
            "PREFIX : <" + NS + ">\n" +
            "SELECT ?m ?nama ?kar ?drain ?ph ?tahan WHERE {\n" +
            "  <" + plantUri + "> :menggunakanMediaTanam ?m .\n" +
            "  OPTIONAL { ?m :NamaMedia ?nama }\n" +
            "  OPTIONAL { ?m :KarakteristikBahan ?kar }\n" +
            "  OPTIONAL { ?m :KemampuanDrainase ?drain }\n" +
            "  OPTIONAL { ?m :PhOptimal ?ph }\n" +
            "  OPTIONAL { ?m :DayaTahanMedia ?tahan }\n" +
            "} LIMIT 1";
        Query query = QueryFactory.create(sparql);
        try (QueryExecution qe = QueryExecutionFactory.create(query, model)) {
            ResultSet rs = qe.execSelect();
            if (rs.hasNext()) {
                QuerySolution sol = rs.next();
                guide.setGrowingMedium(lit(sol, "nama", guide.getGrowingMedium()));
                guide.setMediumCharacteristics(lit(sol, "kar", "Porous dan kaya nutrisi organik"));
                guide.setMediumDrainage(lit(sol, "drain", "Baik / Sedang"));
                guide.setMediumPh(lit(sol, "ph", "6.0 - 6.5"));
                guide.setMediumDurability(lit(sol, "tahan", "1 Tahun"));
                return;
            }
        }
        guide.setMediumCharacteristics("Campuran tanah subur dan pasir porous");
        guide.setMediumDrainage("Sedang - Tinggi");
        guide.setMediumPh("6.5");
        guide.setMediumDurability("1 - 2 Tahun");
    }

    private void populateFertilizerDetails(Model model, String plantUri, CareGuide guide) {
        String sparql =
            "PREFIX : <" + NS + ">\n" +
            "SELECT ?p ?komp ?dosis ?intv ?desk WHERE {\n" +
            "  <" + plantUri + "> :memerlukanPemupukan ?p .\n" +
            "  OPTIONAL { ?p :JenisKomposisi ?komp }\n" +
            "  OPTIONAL { ?p :DosisPupuk ?dosis }\n" +
            "  OPTIONAL { ?p :IntervalPupuk ?intv }\n" +
            "  OPTIONAL { ?p :DeskripsiPupuk ?desk }\n" +
            "} LIMIT 1";
        Query query = QueryFactory.create(sparql);
        try (QueryExecution qe = QueryExecutionFactory.create(query, model)) {
            ResultSet rs = qe.execSelect();
            if (rs.hasNext()) {
                QuerySolution sol = rs.next();
                guide.setFertilizerComposition(lit(sol, "komp", "NPK Seimbang (16:16:16)"));
                guide.setFertilizerDose(lit(sol, "dosis", "2 gram/liter air"));
                guide.setFertilizerInterval(lit(sol, "intv", "1 kali/minggu"));
                guide.setFertilizerDescription(lit(sol, "desk", "Pemeliharaan nutrisi rutin tanaman hias"));
                return;
            }
        }
        guide.setFertilizerComposition("NPK Seimbang (16:16:16)");
        guide.setFertilizerDose("2 gram/liter air");
        guide.setFertilizerInterval("1 kali/minggu");
        guide.setFertilizerDescription("Pemeliharaan nutrisi rutin tanaman hias");
    }

    private void populatePropagationDetails(Model model, String plantUri, CareGuide guide) {
        String sparql =
            "PREFIX : <" + NS + ">\n" +
            "SELECT ?b ?musim ?lama WHERE {\n" +
            "  <" + plantUri + "> :menggunakanMetodeBudidaya ?b .\n" +
            "  OPTIONAL { ?b :MusimTanam ?musim }\n" +
            "  OPTIONAL { ?b :lamaWaktuBudidaya ?lama }\n" +
            "} LIMIT 1";
        Query query = QueryFactory.create(sparql);
        try (QueryExecution qe = QueryExecutionFactory.create(query, model)) {
            ResultSet rs = qe.execSelect();
            if (rs.hasNext()) {
                QuerySolution sol = rs.next();
                guide.setPlantingSeason(lit(sol, "musim", "Awal Musim Hujan / Sepanjang Tahun"));
                guide.setPropagationDuration(lit(sol, "lama", "1-2 Bulan"));
                return;
            }
        }
        guide.setPlantingSeason("Sepanjang Tahun");
        guide.setPropagationDuration("1-2 Bulan");
    }

    private static String lit(QuerySolution sol, String var, String def) {
        if (sol.contains(var) && sol.get(var) != null && sol.get(var).isLiteral()) {
            return sol.getLiteral(var).getLexicalForm().trim();
        }
        return def;
    }
}
