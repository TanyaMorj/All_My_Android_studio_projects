package com.example.kr_2_2;

public class ListItem {
    public static final int TYPE_COLOR = 0;
    public static final int TYPE_IMAGE = 1;

    private String text;
    private int type;
    private int color;

    public ListItem(String text, int type, int color) {
        this.text = text;
        this.type = type;
        this.color = color;
    }

    public String getText() {
        return text;
    }

    public int getType() {
        return type;
    }

    public int getColor() {
        return color;
    }
}