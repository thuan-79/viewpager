package com.example.viewpager;

public class Item {
    private String title;
    private String description;
    private int imageRes;
    private int bgColor;
    private int height;

    public Item(String title, int imageRes, int bgColor, int height) {
        this.title = title;
        this.description = description;
        this.imageRes = imageRes;
        this.bgColor = bgColor;
        this.height = height;
    }

    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public int getImageRes() { return imageRes; }
    public int getBgColor() { return bgColor; }
    public int getHeight() { return height; }
}
