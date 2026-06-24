package com.example.prj33.activies;

import android.app.Application;

import java.sql.Time;
import java.util.ArrayList;
import java.util.List;

public class MainApp extends Application {

    private final List<Notes> notes = new ArrayList<>();

    public MainApp(){
        super();
        notes.add(new Notes("first", "text1", new Time(System.currentTimeMillis())));
        notes.add(new Notes("second", "text2", new Time(System.currentTimeMillis())));
    }

    public List<Notes> getNotes()
    {
        return notes;
    }

}
