package com.riza.safetyapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.StrictMode;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class EditProfile extends AppCompatActivity {
    private EditText edtName, edtPhone, edtEmail,edtAddress;
    private Button saveBtn;
    String name, email,address, phone;
    private static String url = "https://vexing-bricks.000webhostapp.com/update_profile.php";



    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.profile_edit);
        edtName=findViewById(R.id.edtName);
        edtPhone=findViewById(R.id.edtPhone);
        edtEmail=findViewById(R.id.edtEmail);
        edtAddress=findViewById(R.id.edtAddress);
        saveBtn=findViewById(R.id.saveBtn);

//        SharedPreferences preferences = EditProfile.this.getSharedPreferences("Safetyapp", MODE_PRIVATE);
//        final String email = preferences.getString("email", "");

        name=getIntent().getStringExtra("name");
        address=getIntent().getStringExtra("address");
        phone=getIntent().getStringExtra("phone");
        email=getIntent().getStringExtra("email");

        edtName.setText(name);
        edtAddress.setText(address);
        edtPhone.setText(phone);
        edtEmail.setText(email);


        saveBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name=edtName.getText().toString().trim();
                String address=edtName.getText().toString().trim();
                String phone=edtName.getText().toString().trim();
                updateUserDetails(email,name,phone,address);
            }
        });

    }




    private void updateUserDetails(String email,String name,String phone,String address) {
        try {
            StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
            StrictMode.setThreadPolicy(policy);

            OkHttpClient client = new OkHttpClient();

            HttpUrl.Builder urlBuilder = HttpUrl.parse(url).newBuilder();
            urlBuilder.addQueryParameter("email", email);
            urlBuilder.addQueryParameter("phone", edtPhone.getText().toString().trim());
            urlBuilder.addQueryParameter("name", edtName.getText().toString().trim());
            urlBuilder.addQueryParameter("address", edtAddress.getText().toString().trim());


            String url = urlBuilder.build().toString();

            Request request = new Request.Builder()
                    .url(url)
                    .build();
            Log.d("","updateUserDetails: url: " + url);

            client.newCall(request).enqueue(new Callback() {
                @Override
                public void onFailure(Call call, IOException e) {
                    e.printStackTrace();
                }

                @Override
                public void onResponse(Call call, final Response response) throws IOException {

                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {

                            try {
                                //txtInfo.setText(response.body().string());

                                try {
                                    String data = response.body().string();
                                    if(data.equalsIgnoreCase("success")){
                                    Toast.makeText(EditProfile.this, "Error updating", Toast.LENGTH_SHORT).show();
                                    }
                                    else {
                                        Toast.makeText(EditProfile.this, "Info updated ", Toast.LENGTH_SHORT).show();
                                    }
                                    Intent intent=new Intent(EditProfile.this,Profile.class);
                                    startActivity(intent);


                                } catch (Exception e) {
                                    e.printStackTrace();
                                }


                            } catch (Exception e) {
                                e.printStackTrace();
                            }

                        }
                    });
                }

                ;
            });
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
