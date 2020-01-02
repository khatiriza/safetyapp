package com.riza.safetyapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class Register extends AppCompatActivity {

    private Button registerBtn;
    private EditText name;
    private EditText email;
    private EditText mobileNumber;
    private EditText password;
    private EditText address;
    private Button loginBtn;
    private static String url_Register = "https://vexing-bricks.000webhostapp.com/register_user.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);

        setContentView(R.layout.activity_register);
        name = findViewById(R.id.name);
        email = findViewById(R.id.email);
        mobileNumber = findViewById(R.id.mobileNumber);
        password = findViewById(R.id.password);
        address=findViewById(R.id.address);

        registerBtn = findViewById(R.id.registerBtn);
        registerBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String Name = name.getText().toString().trim();
                String Email = email.getText().toString().trim();
                String Password = password.getText().toString().trim();
                String Mobile = mobileNumber.getText().toString().trim();
                String Address = address.getText().toString().trim();


                //Internet Connection class is online or not
                if(InternetConnection.isDeviceOnline(getApplicationContext())){
                    //checkiung validation
                    if (Name.length() == 0){
                        name.setError("Enter your name");
                        return;
                    }
                    else if (address.length()==0){
                        password.setError("Enter your address");
                        return;

                    }
                    else if (Mobile.length()==0){
                        mobileNumber.setError("Enter your email");
                        return;
                    }
                    else if (Password.length()==0){
                        password.setError("Enter your password");
                        return;

                    }


                    else{
                        new RegisterUser().execute(Name, Address,Email, Mobile, Password);
                    }} else{
                    Toast.makeText(Register.this, "No Internet connection", Toast.LENGTH_SHORT).show();
                }




            }
        });

        loginBtn=findViewById(R.id.loginBtn);
        loginBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Register.this, Login.class);
                startActivity(intent);
                finish();
            }
        });

    }

    public class RegisterUser extends AsyncTask<String, Void, String>{

        @Override
        protected String doInBackground(String... strings) {
            String Name = strings[0];
            String Address = strings[1];
            String Email = strings[2];
            String Phone = strings[3];
            String Password = strings[4];

            String finalURL = url_Register + "?user_name=" + Name +
                    "&user_address=" + Address +
                    "&user_id=" + Email +
                    "&user_phone=" + Phone +
                    "&user_password=" + Password;

            Log.i("", "doInBackground: finalUrl:  " + finalURL);

            try {
                OkHttpClient okHttpClient = new OkHttpClient();
                Request request = new Request.Builder()
                        .url(finalURL)
                        .get()
                        .build();
                Response response = null;

                try {
                    response = okHttpClient.newCall(request).execute();
                    if (response.isSuccessful()) {
                        String result = response.body().string();

                        if (result.equalsIgnoreCase("User registered successfully")) {
                            //Shared preferneces to store email so that user dont have to register again
                            SharedPreferences.Editor editor = getSharedPreferences("Safetyapp", MODE_PRIVATE).edit();
                            editor.putString("email", Email);
                            editor.apply();
                            showToast("Register successful");
                            Intent i = new Intent(Register.this,
                                    Login.class);
                            startActivity(i);
                            finish();
                        } else if (result.equalsIgnoreCase("User already exists")) {
                            showToast("User already exists");
                        } else {
                            showToast("oop! please try again");
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }catch (Exception e){
                e.printStackTrace();
            }

            return null;
        }
    }


    public void showToast(final String Text) {
        this.runOnUiThread(new Runnable() {
            @Override
            public void run() {
                Toast.makeText(Register.this,
                        Text, Toast.LENGTH_LONG).show();
            }
        });
    }


}

