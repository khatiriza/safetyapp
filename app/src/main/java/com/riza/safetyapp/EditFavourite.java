package com.riza.safetyapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.telephony.PhoneNumberUtils;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class EditFavourite extends AppCompatActivity {


    EditText FirstNum, SecondNum, ThirdNum, FourthNum;
    Button btnSave,btnSelect;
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



        boolean isEdit = getIntent().getBooleanExtra("isEdit", false);
        if(isEdit) {
            FirstNumber = getIntent().getStringExtra("firstNum");
            SecondNumber = getIntent().getStringExtra("secondNum");
            ThirdNumber = getIntent().getStringExtra("thirdNum");
            FourthNumber= getIntent().getStringExtra("fourthNum");
            FirstNum.setText(FirstNumber);
            SecondNum.setText(SecondNumber);
            ThirdNum.setText(ThirdNumber);
            FourthNum.setText(FourthNumber);
        }


        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FirstNumber=FirstNum.getText().toString().trim();
                SecondNumber=SecondNum.getText().toString().trim();
                ThirdNumber=ThirdNum.getText().toString().trim();
                FourthNumber=FourthNum.getText().toString().trim();

                SharedPreferences.Editor editor = EditFavourite.this.getSharedPreferences("SafetyApp", Context.MODE_PRIVATE).edit();
                if(isValidPhoneNumber(FirstNumber)){
                    editor.putString("firstNum", FirstNumber);
                }
                if(isValidPhoneNumber(SecondNumber)){
                    editor.putString("secondNum", SecondNumber);
                }
                if(isValidPhoneNumber(ThirdNumber)){
                    editor.putString("thirdNum", ThirdNumber);
                }
                if(isValidPhoneNumber(FourthNumber)){
                    editor.putString("fourthNum", FourthNumber);
                }
                editor.apply();
                Intent intent = new Intent(EditFavourite.this, Favourite.class);
                startActivity(intent);
            }
        });


    }

    public static boolean isValidPhoneNumber(String Phone) {
        if (Phone.length() == 10 && (Phone.startsWith("98") || Phone.startsWith("97"))) {
            return true;
        }
        return false;
    }
}
