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

public class Favourite extends AppCompatActivity {

    private TextView FirstContact, SecondContact,ThirdContact, FourthContact,FavTv;
    private Button favBtn,addFavBtn,choose_contact;
    private RelativeLayout noFabRL;
    private LinearLayout favLL;
    String FirstNum;
    String SecondNum;
    String ThirdNum;
    String FourthNum;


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
                Intent intent = new Intent(Favourite.this, EditFavourite.class);
                intent.putExtra("isEdit", false);
                startActivity(intent);
            }
        });

        favBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                        Intent intent = new Intent(Favourite.this, EditFavourite.class);
                        intent.putExtra("firstNum", FirstNum);
                        intent.putExtra("secondNum", SecondNum);
                        intent.putExtra("thirdNum", ThirdNum);
                        intent.putExtra("fourthNum", FourthNum);
                        intent.putExtra("isEdit", true);
                        startActivity(intent);

            }
        });
//        choose_contact.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
////                Intent intent=new Intent(Favourite.this, )
//            }
//        });




    }


    private void fetchFavContacts(){

        SharedPreferences preferences = getSharedPreferences("SafetyApp", MODE_PRIVATE);
        FirstNum = preferences.getString("firstNum", "");
        SecondNum = preferences.getString("secondNum", "");
        ThirdNum = preferences.getString("thirdNum", "");
        FourthNum = preferences.getString("fourthNum", "");


//          Toast.makeText(this, "" + firstNum + " " + secondNum, Toast.LENGTH_SHORT).show();


        if(FirstNum.isEmpty() && SecondNum.isEmpty() && ThirdNum.isEmpty() && FourthNum.isEmpty()){

            noFabRL.setVisibility(View.VISIBLE);
            favLL.setVisibility(View.GONE);
        } else {
            noFabRL.setVisibility(View.GONE);
            favLL.setVisibility(View.VISIBLE);
            FirstContact.setText(FirstNum);
            SecondContact.setText(SecondNum);
            ThirdContact.setText(ThirdNum);
            FourthContact.setText(FourthNum);


        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        fetchFavContacts();
    }
}
