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

import okhttp3.internal.cache.DiskLruCache;

public class Settings extends AppCompatActivity {


    EditText FirstNum, SecondNum, ThirdNum, FourthNum;
    Button btnSave;
    String FirstNumber;
    String SecondNumber;
    String ThirdNumber;
    String FourthNumber;


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);
        FirstNum = findViewById(R.id.firstNum);
        SecondNum = findViewById(R.id.secondNum);
        ThirdNum = findViewById(R.id.thirdNum);
        FourthNum = findViewById(R.id.fourNum);
        btnSave = findViewById(R.id.btnAdd);

        SharedPreferences.Editor editor = Settings.this.getSharedPreferences("SafetyApp", Context.MODE_PRIVATE).edit();
        editor.putString("firstNum", FirstNumber);
        editor.apply();

        SharedPreferences.Editor editor1 = Settings.this.getSharedPreferences("SafetyApp", Context.MODE_PRIVATE).edit();
        editor1.putString("secondNum", SecondNumber);
        editor1.apply();

        SharedPreferences.Editor editor2 = Settings.this.getSharedPreferences("SafetyApp", Context.MODE_PRIVATE).edit();
        editor2.putString("thirdNum", ThirdNumber);
        editor2.apply();

        SharedPreferences.Editor editor3 = Settings.this.getSharedPreferences("SafetyApp", Context.MODE_PRIVATE).edit();
        editor3.putString("fourNum", FourthNumber);
        editor3.apply();

    }

}
