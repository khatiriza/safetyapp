package com.riza.safetyapp;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class Editing extends AppCompatActivity {
    TextView FirstNum,SecondNum,ThirdNum,FourthNum;
    Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editing);
        FirstNum=findViewById(R.id.firstNum);
        SecondNum=findViewById(R.id.secondNum);
        ThirdNum=findViewById(R.id.thirdNum);
        FourthNum=findViewById(R.id.fourNum);
        btnSave=findViewById(R.id.btnSave);

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
            }
        });
    }
}
