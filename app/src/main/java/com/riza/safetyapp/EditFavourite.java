package com.riza.safetyapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ListView;

import java.util.ArrayList;

public class EditFavourite extends AppCompatActivity {


    EditText FirstNum, SecondNum, ThirdNum, FourthNum;
    Button btnSave,btnSelect;
    String FirstNumber = "";
    String SecondNumber = "";
    String ThirdNumber = "";
    String FourthNumber = "";

    private ListView listView;
    private CustomAdapter customAdapter;
    private ArrayList<ContactModel> contactModelArrayList;

    private ImageButton firstNumIB,secondNumIB,thirdNumIB,fourthNumIB;


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_favourite);
        FirstNum = findViewById(R.id.firstNum);
        SecondNum = findViewById(R.id.secondNum);
        ThirdNum = findViewById(R.id.thirdNum);
        FourthNum = findViewById(R.id.fourNum);
        btnSave = findViewById(R.id.btnAdd);

        firstNumIB = findViewById(R.id.firstNumIB);
        secondNumIB=findViewById(R.id.secondNumIB);
        thirdNumIB=findViewById(R.id.thirdNumIB);
        fourthNumIB=findViewById(R.id.fourthNumIB);

        firstNumIB.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(EditFavourite.this, ContactListActivity.class);
                intent.putExtra("firstNum", true);
                startActivity(intent);
            }
        });
        secondNumIB.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(EditFavourite.this, ContactListActivity.class);
                intent.putExtra("secondNum", true);
                startActivity(intent);
            }
        });
        thirdNumIB.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(EditFavourite.this, ContactListActivity.class);
                intent.putExtra("thirdNum", true);
                startActivity(intent);
            }
        });
        fourthNumIB.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(EditFavourite.this, ContactListActivity.class);
                intent.putExtra("fourthNum", true);
                startActivity(intent);
            }
        });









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
        }else if(Phone.length() == 14 && (Phone.startsWith("+977"))){
            return true;
        }else {
            return false;
        }
    }

    @Override
    protected void onResume() {
        super.onResume();

        String firstNum = "";
        String secondNum = "";
        String thirdNum = "";
        String fourthNum = "";

        firstNum = getIntent().getStringExtra("firstNum");
        secondNum = getIntent().getStringExtra("secondNum");
        thirdNum = getIntent().getStringExtra("thirdNum");
        fourthNum = getIntent().getStringExtra("fourthNum");

        FirstNum.setText(firstNum);
        SecondNum.setText(secondNum);
        ThirdNum.setText(thirdNum);
        FourthNum.setText(fourthNum);
    }
}
