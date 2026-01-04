package me.kkywalk2.springaitest.dto;

public class TranslationExampleResponse {

    private String id;
    private String message;

    public TranslationExampleResponse() {
    }

    public TranslationExampleResponse(String id, String message) {
        this.id = id;
        this.message = message;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
