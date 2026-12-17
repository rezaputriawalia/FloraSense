package com.florasense.model;

import java.util.ArrayList;
import java.util.List;

public class DiagnosisResult {
    private String threatId;
    private String matchedThreat;
    private String threatType;
    private String scientificName;
    private String attackedPart;
    private String symptoms;
    private String control;
    private String explanation;
    private String severity;
    private int matchScore;
    private boolean directlyLinkedToPlant;
    private List<String> matchedSymptoms = new ArrayList<>();

    public DiagnosisResult() {
    }

    public DiagnosisResult(String matchedThreat, String explanation, String severity) {
        this.matchedThreat = matchedThreat;
        this.explanation = explanation;
        this.severity = severity;
    }

    public String getThreatId() {
        return threatId;
    }

    public void setThreatId(String threatId) {
        this.threatId = threatId;
    }

    public String getMatchedThreat() {
        return matchedThreat;
    }

    public void setMatchedThreat(String matchedThreat) {
        this.matchedThreat = matchedThreat;
    }

    public String getThreatType() {
        return threatType;
    }

    public void setThreatType(String threatType) {
        this.threatType = threatType;
    }

    public String getScientificName() {
        return scientificName;
    }

    public void setScientificName(String scientificName) {
        this.scientificName = scientificName;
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

    public String getExplanation() {
        return explanation;
    }

    public void setExplanation(String explanation) {
        this.explanation = explanation;
    }

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }

    public int getMatchScore() {
        return matchScore;
    }

    public void setMatchScore(int matchScore) {
        this.matchScore = matchScore;
    }

    public boolean isDirectlyLinkedToPlant() {
        return directlyLinkedToPlant;
    }

    public void setDirectlyLinkedToPlant(boolean directlyLinkedToPlant) {
        this.directlyLinkedToPlant = directlyLinkedToPlant;
    }

    public List<String> getMatchedSymptoms() {
        return matchedSymptoms;
    }

    public void setMatchedSymptoms(List<String> matchedSymptoms) {
        this.matchedSymptoms = matchedSymptoms;
    }
}
