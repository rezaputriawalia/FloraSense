package com.florasense.model;

public class Pest {
    private String id;
    private String name;
    private String species;
    private String attackedPart;
    private String symptoms;
    private String control;
    private String severity;

    public Pest() {
    }

    public Pest(String name, String description) {
        this.name = name;
        this.symptoms = description;
    }

    public Pest(String id, String name, String species, String attackedPart, String symptoms, String control, String severity) {
        this.id = id;
        this.name = name;
        this.species = species;
        this.attackedPart = attackedPart;
        this.symptoms = symptoms;
        this.control = control;
        this.severity = severity;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return symptoms;
    }

    public void setDescription(String description) {
        this.symptoms = description;
    }

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public String getAttackedPart() {
        return attackedPart;
    }

    public void setAttackedPart(String attackedPart) {
        this.attackedPart = attackedPart;
    }

    public String getSymptoms() {
        return symptoms;
    }

    public void setSymptoms(String symptoms) {
        this.symptoms = symptoms;
    }

    public String getControl() {
        return control;
    }

    public void setControl(String control) {
        this.control = control;
    }

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }
}
