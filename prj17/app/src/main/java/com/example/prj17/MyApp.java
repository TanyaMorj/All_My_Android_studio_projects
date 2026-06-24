package com.example.prj17;

import android.app.Application;

public class MyApp extends Application {
    private String xtx;
    private String txt;

    public MyApp()
    {
        super();

        this.xtx = "text1";
        this.txt = "text2";
    }

    public void Set_xtx(String xtx)
    {
        this.xtx = xtx;
    }

    public String Get_xtx()
    {
        return xtx;
    }

    public void Set_txt(String txt)
    {
        this.txt = txt;
    }

    public String Get_txt()
    {
        return txt;
    }
}
