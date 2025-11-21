package com.example.mobileimup;   // GANTI sesuai package kamu di atas Activity lain

public class RecyclingVideo {
    String title;
    String description;
    String url;
    int thumbnailRes;

    public RecyclingVideo(String title, String description, String url, int thumbnailRes) {
        this.title = title;
        this.description = description;
        this.url = url;
        this.thumbnailRes = thumbnailRes;
    }
}
