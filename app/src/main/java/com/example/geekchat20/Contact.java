package com.example.geekchat20;

public class Contact {
    private String name;
    private String signature;
    private int imageId;

    public Contact(String name, String signature, int imageId) {
        this.name = name;
        this.signature = signature;
        this.imageId = imageId;
    }

    public String getName() {
        return name;
    }

    public String getSignature() {
        return signature;
    }

    public int getImageId() {
        return imageId;
    }
}