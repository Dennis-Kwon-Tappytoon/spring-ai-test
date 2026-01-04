package me.kkywalk2.springaitest.dto;

public class TranslationRequest {

    private String text;
    private String context;

    public TranslationRequest() {
    }

    public TranslationRequest(String text, String context) {
        this.text = text;
        this.context = context;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getContext() {
        return context;
    }

    public void setContext(String context) {
        this.context = context;
    }
}
