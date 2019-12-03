package com.riza.safetyapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class EditProfile extends AppCompatActivity {
    private EditText edtName, edtPhone, edtEmail;
    private Button saveBtn;


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        edtName=findViewById(R.id.name_txt);
        edtPhone=findViewById(R.id.phone_txt);
        edtEmail=findViewById(R.id.email_txt);

        saveBtn=findViewById(R.id.saveBtn);

        saveBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            }
        });

    }
}
