package main.model;

public class ClinicalTrial {

    private String trialID;
    private String cancerType;

    public ClinicalTrial(String trialID, String cancerType) {
        this.trialID = trialID;
        this.cancerType = cancerType;
    }
}