package com.example.prj12.activities;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.Nullable;

import com.example.prj12.R;

public class Passive_All extends Main_All{
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.passive_all);
    }

    public void back_clk_2(View view)
    {
        finish();
    }
}
