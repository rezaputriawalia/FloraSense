package com.florasense.model;

public class Disease {
    private String id;
    private String name;
    private String pathogen;
    private String attackedPart;
    private String symptoms;
    private String control;
    private String severity;

    public Disease() {
    }

    public Disease(String name, String symptoms, String severity) {
        this.name = name;
        this.symptoms = symptoms;
        this.severity = severity;
    }

    public Disease(String id, String name, String pathogen, String attackedPart, String symptoms, String control, String severity) {
        this.id = id;
        this.name = name;
        this.pathogen = pathogen;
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

    public String getPathogen() {
        return pathogen;
    }

    public void setPathogen(String pathogen) {
        this.pathogen = pathogen;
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
