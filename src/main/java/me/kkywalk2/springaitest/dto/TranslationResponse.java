package me.kkywalk2.springaitest.dto;

public class TranslationResponse {

    private String original;
    private String french;
    private String german;
    private String notes;

    public TranslationResponse() {
    }

    public TranslationResponse(String original, String french, String german, String notes) {
        this.original = original;
        this.french = french;
        this.german = german;
        this.notes = notes;
    }

    public String getOriginal() {
        return original;
    }

    public void setOriginal(String original) {
        this.original = original;
    }

    public String getFrench() {
        return french;
    }

    public void setFrench(String french) {
        this.french = french;
    }

    public String getGerman() {
        return german;
    }

    public void setGerman(String german) {
        this.german = german;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private String original;
        private String french;
        private String german;
        private String notes;

        public Builder original(String original) {
            this.original = original;
            return this;
        }

        public Builder french(String french) {
            this.french = french;
            return this;
        }

        public Builder german(String german) {
            this.german = german;
            return this;
        }

        public Builder notes(String notes) {
            this.notes = notes;
            return this;
        }

        public TranslationResponse build() {
            return new TranslationResponse(original, french, german, notes);
        }
    }
}
