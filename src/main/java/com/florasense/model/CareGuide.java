package com.florasense.model;

public class CareGuide {
    private String plantId;
    private String plantName;
    private String scientificName;
    private String difficulty;

    private String watering;
    private String wateringFrequency;
    private String wateringVolume;
    private String wateringIdealTime;

    private String lighting;
    private String lightingType;
    private String lightingDuration;
    private String lightingLuxRange;

    private String temperature;
    private String temperatureRange;
    private String temperatureOptimal;

    private String humidity;
    private String humidityRange;
    private String humidityOptimal;

    private String growingMedium;
    private String mediumCharacteristics;
    private String mediumDrainage;
    private String mediumPh;
    private String mediumDurability;

    private String fertilization;
    private String fertilizerComposition;
    private String fertilizerDose;
    private String fertilizerInterval;
    private String fertilizerDescription;

    private String propagationMethod;
    private String plantingSeason;
    private String propagationDuration;

    private String altitudeLocation;
    private String supportTool;

    public CareGuide() {
    }

    public CareGuide(String watering, String lighting, String temperature, String humidity, String fertilization) {
        this.watering = watering;
        this.lighting = lighting;
        this.temperature = temperature;
        this.humidity = humidity;
        this.fertilization = fertilization;
    }

    public String getPlantId() {
        return plantId;
    }

    public void setPlantId(String plantId) {
        this.plantId = plantId;
    }

    public String getPlantName() {
        return plantName;
    }

    public void setPlantName(String plantName) {
        this.plantName = plantName;
    }

    public String getScientificName() {
        return scientificName;
    }

    public void setScientificName(String scientificName) {
        this.scientificName = scientificName;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }

    public String getWatering() {
        return watering;
    }

    public void setWatering(String watering) {
        this.watering = watering;
    }

    public String getWateringFrequency() {
        return wateringFrequency;
    }

    public void setWateringFrequency(String wateringFrequency) {
        this.wateringFrequency = wateringFrequency;
    }

    public String getWateringVolume() {
        return wateringVolume;
    }

    public void setWateringVolume(String wateringVolume) {
        this.wateringVolume = wateringVolume;
    }

    public String getWateringIdealTime() {
        return wateringIdealTime;
    }

    public void setWateringIdealTime(String wateringIdealTime) {
        this.wateringIdealTime = wateringIdealTime;
    }

    public String getLighting() {
        return lighting;
    }

    public void setLighting(String lighting) {
        this.lighting = lighting;
    }

    public String getLightingType() {
        return lightingType;
    }

    public void setLightingType(String lightingType) {
        this.lightingType = lightingType;
    }

    public String getLightingDuration() {
        return lightingDuration;
    }

    public void setLightingDuration(String lightingDuration) {
        this.lightingDuration = lightingDuration;
    }

    public String getLightingLuxRange() {
        return lightingLuxRange;
    }

    public void setLightingLuxRange(String lightingLuxRange) {
        this.lightingLuxRange = lightingLuxRange;
    }

    public String getTemperature() {
        return temperature;
    }

    public void setTemperature(String temperature) {
        this.temperature = temperature;
    }

    public String getTemperatureRange() {
        return temperatureRange;
    }

    public void setTemperatureRange(String temperatureRange) {
        this.temperatureRange = temperatureRange;
    }

    public String getTemperatureOptimal() {
        return temperatureOptimal;
    }

    public void setTemperatureOptimal(String temperatureOptimal) {
        this.temperatureOptimal = temperatureOptimal;
    }

    public String getHumidity() {
        return humidity;
    }

    public void setHumidity(String humidity) {
        this.humidity = humidity;
    }

    public String getHumidityRange() {
        return humidityRange;
    }

    public void setHumidityRange(String humidityRange) {
        this.humidityRange = humidityRange;
    }

    public String getHumidityOptimal() {
        return humidityOptimal;
    }

    public void setHumidityOptimal(String humidityOptimal) {
        this.humidityOptimal = humidityOptimal;
    }

    public String getGrowingMedium() {
        return growingMedium;
    }

    public void setGrowingMedium(String growingMedium) {
        this.growingMedium = growingMedium;
    }

    public String getMediumCharacteristics() {
        return mediumCharacteristics;
    }

    public void setMediumCharacteristics(String mediumCharacteristics) {
        this.mediumCharacteristics = mediumCharacteristics;
    }

    public String getMediumDrainage() {
        return mediumDrainage;
    }

    public void setMediumDrainage(String mediumDrainage) {
        this.mediumDrainage = mediumDrainage;
    }

    public String getMediumPh() {
        return mediumPh;
    }

    public void setMediumPh(String mediumPh) {
        this.mediumPh = mediumPh;
    }

    public String getMediumDurability() {
        return mediumDurability;
    }

    public void setMediumDurability(String mediumDurability) {
        this.mediumDurability = mediumDurability;
    }

    public String getFertilization() {
        return fertilization;
    }

    public void setFertilization(String fertilization) {
        this.fertilization = fertilization;
    }

    public String getFertilizerComposition() {
        return fertilizerComposition;
    }

    public void setFertilizerComposition(String fertilizerComposition) {
        this.fertilizerComposition = fertilizerComposition;
    }

    public String getFertilizerDose() {
        return fertilizerDose;
    }

    public void setFertilizerDose(String fertilizerDose) {
        this.fertilizerDose = fertilizerDose;
    }

    public String getFertilizerInterval() {
        return fertilizerInterval;
    }

    public void setFertilizerInterval(String fertilizerInterval) {
        this.fertilizerInterval = fertilizerInterval;
    }

    public String getFertilizerDescription() {
        return fertilizerDescription;
    }

    public void setFertilizerDescription(String fertilizerDescription) {
        this.fertilizerDescription = fertilizerDescription;
    }

    public String getPropagationMethod() {
        return propagationMethod;
    }

    public void setPropagationMethod(String propagationMethod) {
        this.propagationMethod = propagationMethod;
    }

    public String getPlantingSeason() {
        return plantingSeason;
    }

    public void setPlantingSeason(String plantingSeason) {
        this.plantingSeason = plantingSeason;
    }

    public String getPropagationDuration() {
        return propagationDuration;
    }

    public void setPropagationDuration(String propagationDuration) {
        this.propagationDuration = propagationDuration;
    }

    public String getAltitudeLocation() {
        return altitudeLocation;
    }

    public void setAltitudeLocation(String altitudeLocation) {
        this.altitudeLocation = altitudeLocation;
    }

    public String getSupportTool() {
        return supportTool;
    }

    public void setSupportTool(String supportTool) {
        this.supportTool = supportTool;
    }
}
