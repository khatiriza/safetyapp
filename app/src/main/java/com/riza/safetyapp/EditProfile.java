package com.riza.safetyapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.StrictMode;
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
    private EditText edtName, edtPhone, edtEmail;
    private Button saveBtn;
    private static String url = "https://vexing-bricks.000webhostapp.com/read_user.php";
    View view;



    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        edtName=findViewById(R.id.name_txt);
        edtPhone=findViewById(R.id.phone_txt);
        edtEmail=findViewById(R.id.email_txt);
        saveBtn=findViewById(R.id.saveBtn);

        SharedPreferences preferences = EditProfile.this.getSharedPreferences("Safetyapp", MODE_PRIVATE);
        final String email = preferences.getString("email", "");


        saveBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                updateUser(email);
                Intent intent = new Intent(EditProfile.this, Profile.class);
                startActivity(intent);

            }
        });

    }




    private void updateUser(final String email) {
        try {
            StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
            StrictMode.setThreadPolicy(policy);

            OkHttpClient client = new OkHttpClient();

            HttpUrl.Builder urlBuilder = HttpUrl.parse(url).newBuilder();
            urlBuilder.addQueryParameter("email", email);
            urlBuilder.addQueryParameter("phone", edtPhone.getText().toString().trim());
            urlBuilder.addQueryParameter("name", edtName.getText().toString().trim());


            String url = urlBuilder.build().toString();

            Request request = new Request.Builder()
                    .url(url)
                    .build();

            client.newCall(request).enqueue(new Callback() {
                @Override
                public void onFailure(Call call, IOException e) {
                    e.printStackTrace();
                }

                @Override
                public void onResponse(Call call, final Response response) throws IOException {

                    EditProfile.this.runOnUiThread(new Runnable() {
                        @Override
                        public void run() {

                            try {
                                //txtInfo.setText(response.body().string());

                                try {
                                    String data = response.body().string();

                                    Toast.makeText(EditProfile.this, "Info updated", Toast.LENGTH_SHORT).show();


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
