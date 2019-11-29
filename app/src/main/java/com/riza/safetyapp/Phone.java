package com.riza.safetyapp;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.Toast;

public class Phone extends AppCompatActivity {

    private Button btn_police,btn_ambulance,btn_fireStation,btn_fakeCall;



    private String policeNum = "100";
    private String ambulanceNum="102";
    private String firestationNum="101";




    public static Phone newInstance(){
        Phone phone = new Phone();
        return phone;
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_phone);
        btn_police=findViewById(R.id.img_police);
        btn_ambulance=findViewById(R.id.img_ambulance);
        btn_fireStation=findViewById(R.id.img_fireStation);
        btn_fakeCall=findViewById(R.id.img_fakeCall);

        System.out.println("on create view method");

        btn_police.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                makeCall(policeNum);
                Toast.makeText(Phone.this, "Police", Toast.LENGTH_SHORT).show();
            }
        });







        btn_ambulance.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                makeCall(ambulanceNum);
                Toast.makeText(Phone.this, "Ambulance", Toast.LENGTH_SHORT).show();

            }
        });

        btn_fireStation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                makeCall(firestationNum);
                Toast.makeText(Phone.this,"Fire Brigade",Toast.LENGTH_SHORT).show();

            }
        });

        btn_fakeCall.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent fakeIntent= new Intent(Phone.this,FakeCall.class);
                startActivity(fakeIntent);

            }
        });

    }


    private void makeCall(String phoneNumber){
        Intent intent = new Intent(Intent.ACTION_CALL);
        intent.setData(Uri.parse("tel:" + phoneNumber));
        if (ActivityCompat.checkSelfPermission(Phone.this,
                Manifest.permission.CALL_PHONE) != PackageManager.PERMISSION_GRANTED) {
            return;
        }
        startActivity(intent);
    }


}



