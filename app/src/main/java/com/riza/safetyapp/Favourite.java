package com.riza.safetyapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

public class Favourite extends AppCompatActivity {

    private TextView FirstContact, SecondContact,ThirdContact, FourthContact,FavTv;
    private Button favBtn,addFavBtn;
    private RelativeLayout noFabRL;
    private LinearLayout favLL;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favourite);
        noFabRL = findViewById(R.id.noFavRL);
        favLL = findViewById(R.id.favLL);
        FirstContact=findViewById(R.id.number1);
        SecondContact=findViewById(R.id.number2);
        ThirdContact=findViewById(R.id.number3);
        FourthContact=findViewById(R.id.number4);
        favBtn=findViewById(R.id.favBtn);
        FavTv=findViewById(R.id.noFavTV);
        addFavBtn=findViewById(R.id.addFavBtn);

        fetchFavContacts();
        addFavBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(Favourite.this, Settings.class));
            }
        });

        favBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(Favourite.this,Settings.class));

            }
        });


    }


    private void fetchFavContacts(){

        SharedPreferences preferences = getSharedPreferences("SafetyApp", MODE_PRIVATE);
        final String firstNum = preferences.getString("firstNum", "");
        final String secondNum = preferences.getString("secondNum", "");
        final String thirdNum = preferences.getString("thirdNum", "");
        final String fourthNum = preferences.getString("fourthNum", "");

        FirstContact.setText(firstNum);
        SecondContact.setText(secondNum);
        ThirdContact.setText(thirdNum);
        FourthContact.setText(fourthNum);


//          Toast.makeText(this, "" + firstNum + " " + secondNum, Toast.LENGTH_SHORT).show();


        if(firstNum.isEmpty() && secondNum.isEmpty() && thirdNum.isEmpty() && fourthNum.isEmpty()){

            noFabRL.setVisibility(View.VISIBLE);
            favLL.setVisibility(View.GONE);


        } else {
            noFabRL.setVisibility(View.GONE);
            favLL.setVisibility(View.VISIBLE);
        }
    }
}
