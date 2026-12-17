package com.florasense.config;

import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;
import org.apache.jena.query.Query;
import org.apache.jena.query.QueryExecution;
import org.apache.jena.query.QueryExecutionFactory;
import org.apache.jena.query.QueryFactory;
import org.apache.jena.query.ResultSet;
import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;

public class OntologyLoader {

    private static volatile Model cachedModel;

    public static Model loadOntology() {
        if (cachedModel == null) {
            synchronized (OntologyLoader.class) {
                if (cachedModel == null) {
                    Model model = ModelFactory.createDefaultModel();
                    InputStream in = OntologyLoader.class.getResourceAsStream(OntologyConfig.ONTOLOGY_PATH);
                    if (in == null) {
                        throw new RuntimeException("File ontologi tidak ditemukan di classpath: " + OntologyConfig.ONTOLOGY_PATH);
                    }
                    model.read(in, null, "RDF/XML");
                    cachedModel = model;
                }
            }
        }
        return cachedModel;
    }

    public static synchronized void reloadOntology() {
        cachedModel = null;
        loadOntology();
    }

    public static Map<String, Integer> getOntologyStatistics() {
        Model model = loadOntology();
        Map<String, Integer> stats = new LinkedHashMap<>();
        stats.put("totalStatements", (int) model.size());
        stats.put("totalClasses", countBySparql(model,
                "SELECT (COUNT(DISTINCT ?c) AS ?cnt) WHERE { ?c a <http://www.w3.org/2002/07/owl#Class> . FILTER(isIRI(?c)) }"));
        stats.put("totalIndividuals", countBySparql(model,
                "SELECT (COUNT(DISTINCT ?i) AS ?cnt) WHERE { ?i a <http://www.w3.org/2002/07/owl#NamedIndividual> . }"));
        stats.put("totalObjectProperties", countBySparql(model,
                "SELECT (COUNT(DISTINCT ?p) AS ?cnt) WHERE { ?p a <http://www.w3.org/2002/07/owl#ObjectProperty> . }"));
        stats.put("totalDatatypeProperties", countBySparql(model,
                "SELECT (COUNT(DISTINCT ?p) AS ?cnt) WHERE { ?p a <http://www.w3.org/2002/07/owl#DatatypeProperty> . }"));
        return stats;
    }

    private static int countBySparql(Model model, String sparql) {
        Query query = QueryFactory.create(sparql);
        try (QueryExecution qe = QueryExecutionFactory.create(query, model)) {
            ResultSet rs = qe.execSelect();
            if (rs.hasNext()) {
                return rs.next().getLiteral("cnt").getInt();
            }
        } catch (Exception e) {
            // fallback
        }
        return 0;
    }
}
