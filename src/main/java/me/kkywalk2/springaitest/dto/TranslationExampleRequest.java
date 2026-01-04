package me.kkywalk2.springaitest.dto;

public class TranslationExampleRequest {

    private String english;
    private String french;
    private String german;
    private String tone;
    private String context;

    public TranslationExampleRequest() {
    }

    public TranslationExampleRequest(String english, String french, String german, String tone, String context) {
        this.english = english;
        this.french = french;
        this.german = german;
        this.tone = tone;
        this.context = context;
    }

    public String getEnglish() {
        return english;
    }

    public void setEnglish(String english) {
        this.english = english;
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

    public String getTone() {
        return tone;
    }

    public void setTone(String tone) {
        this.tone = tone;
    }

    public String getContext() {
        return context;
    }

    public void setContext(String context) {
        this.context = context;
    }
}
