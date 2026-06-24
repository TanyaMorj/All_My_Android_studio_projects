package com.example.prj33.activies;

import java.io.Serializable;
import java.sql.Time;

public class Notes implements Serializable {
    private long id; // Добавьте это поле
    String name;
    String content;
    Time data;

    // Конструктор для создания новой заметки (без id)
    public Notes(String name, String content, Time data) {
        this.id = -1; // -1 означает, что заметка еще не сохранена в БД
        this.name = name;
        this.content = content;
        this.data = data;
    }

    // Конструктор для загрузки из БД (с id)
    public Notes(long id, String name, String content, Time data) {
        this.id = id;
        this.name = name;
        this.content = content;
        this.data = data;
    }

    // Геттеры и сеттеры
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public String getContent() {
        return content;
    }

    public Time getData() {
        return data;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setData(Time data) {
        this.data = data;
    }
}