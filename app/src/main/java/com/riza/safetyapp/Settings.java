package com.riza.safetyapp;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import okhttp3.internal.cache.DiskLruCache;

public class Settings extends AppCompatActivity {


    EditText FirstNum, SecondNum, ThirdNum, FourthNum;
    Button btnSave;
    String FirstNumber = "";
    String SecondNumber = "";
    String ThirdNumber = "";
    String FourthNumber = "";


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);
        FirstNum = findViewById(R.id.firstNum);
        SecondNum = findViewById(R.id.secondNum);
        ThirdNum = findViewById(R.id.thirdNum);
        FourthNum = findViewById(R.id.fourNum);
        btnSave = findViewById(R.id.btnAdd);

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FirstNumber=FirstNum.getText().toString().trim();
                SecondNumber=SecondNum.getText().toString().trim();
                ThirdNumber=ThirdNum.getText().toString().trim();
                FourthNumber=FourthNum.getText().toString().trim();

//                if (FirstNumber.isEmpty() || !SecondNumber.isEmpty()|| !ThirdNumber.isEmpty() || !FourthNumber.isEmpty()){
//                    storeNumOnShredPrefs();
//                }
//                else{
//                    Toast.makeText(Settings.this, "Please enter contact number!", Toast.LENGTH_SHORT).show();
//                }
                storeNumOnShredPrefs();


            }
        });

    }


    private void storeNumOnShredPrefs(){
        SharedPreferences.Editor editor = Settings.this.getSharedPreferences("SafetyApp", Context.MODE_PRIVATE).edit();
        editor.putString("firstNum", FirstNumber);

        editor.putString("secondNum", SecondNumber);

        editor.putString("thirdNum", ThirdNumber);

        editor.putString("fourthNum", FourthNumber);
        editor.apply();

     Toast.makeText(this, "" + FirstNumber + " " + SecondNumber, Toast.LENGTH_SHORT).show();

    }

}
