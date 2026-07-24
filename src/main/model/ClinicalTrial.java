package main.model;

public class ClinicalTrial {

    private String trialID;
    private String cancerType;
    private String stage;
    private int minimumAge;

    private ClinicalTrial(Builder builder) {
        this.trialID = builder.trialID;
        this.cancerType = builder.cancerType;
        this.stage = builder.stage;
        this.minimumAge = builder.minimumAge;
    }

    public String getTrialID() {
        return trialID;
    }

    public String getCancerType() {
        return cancerType;
    }

    public String getStage() {
        return stage;
    }

    public int getMinimumAge() {
        return minimumAge;
    }

    public static class Builder {

        private String trialID;
        private String cancerType;
        private String stage;
        private int minimumAge;

        public Builder setTrialID(String trialID) {
            this.trialID = trialID;
            return this;
        }

        public Builder setCancerType(String cancerType) {
            this.cancerType = cancerType;
            return this;
        }

        public Builder setStage(String stage) {
            this.stage = stage;
            return this;
        }

        public Builder setMinimumAge(int minimumAge) {
            this.minimumAge = minimumAge;
            return this;
        }

        public ClinicalTrial build() {
            return new ClinicalTrial(this);
        }
    }
}