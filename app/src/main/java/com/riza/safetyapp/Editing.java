package com.riza.safetyapp;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.TextView;

public class Editing extends AppCompatActivity {
    TextView FirstNum,SecondNum,ThirdNum,FourthNum;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editing);
    }
}
