package com.riza.safetyapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager;

public class SplashActivity extends AppCompatActivity {
    private static int SPLASH_TIME_OFF=3000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_splash);

        SharedPreferences preferences = getSharedPreferences("Safetyapp", MODE_PRIVATE);
        final String email = preferences.getString("email", "");
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                if(TextUtils.isEmpty(email)) {
                    Intent intent = new Intent(SplashActivity.this, Register.class);
                    startActivity(intent);
                    finish();
                } else{
                    startActivity(new Intent(SplashActivity.this, MainActivity.class));
                    finish();
                }

            }
        },SPLASH_TIME_OFF);

    }
}
