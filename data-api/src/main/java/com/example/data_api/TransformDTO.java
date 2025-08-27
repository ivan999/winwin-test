package com.example.data_api;

public class TransformDTO {

    private String text;

    public TransformDTO() {
    }

    public TransformDTO(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

}
