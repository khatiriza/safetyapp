package com.riza.safetyapp;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import android.content.Intent;
import android.media.Image;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Toast;

public class Phone extends Fragment {

    private ImageButton btn_police;
    private ImageButton btn_ambulance;
    private ImageButton btn_fireStation;
    private ImageButton btn_partner;
    private ImageButton btn_fakeCall;
    private ImageButton btn_setting;

    private String policeNum = "100";




    public static Phone newInstance(){
        Phone phone = new Phone();
        return phone;
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.activity_phone,container , false);


        btn_police=view.findViewById(R.id.img_police);
        btn_ambulance=view.findViewById(R.id.img_ambulance);
        btn_fireStation=view.findViewById(R.id.img_firestation);
        btn_partner=view.findViewById(R.id.person);
        btn_fakeCall=view.findViewById(R.id.img_Fakecall);
        btn_setting=view.findViewById(R.id.img_setting);



        btn_ambulance.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            }
        });

        btn_fireStation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            }
        });
        btn_partner.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            }
        });
        btn_fakeCall.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            }
        });
        btn_setting.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            }
        });
        return view;
    }

    private void makeCall(String phoneNumber){
        Intent intent = new Intent(Intent.ACTION_DIAL);
        intent.setData(Uri.parse("tel:" + phoneNumber));
        getActivity().startActivity(intent);
    }
}
