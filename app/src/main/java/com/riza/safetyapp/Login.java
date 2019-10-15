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

import okhttp3.FormBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

import static okhttp3.FormBody.*;




public class Login extends AppCompatActivity {

    private EditText usernameET;
    private EditText loginPasswordET;
    private Button loginBtn;
    private Button goToRegisterBtn;
    private static String url_Login = "https://vexing-bricks.000webhostapp.com/login_users.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //full screen
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);

        setContentView(R.layout.activity_login);

        usernameET = findViewById(R.id.username);
        loginPasswordET = findViewById(R.id.loginPassword);
        loginBtn = findViewById(R.id.loginBtn);
        goToRegisterBtn = findViewById(R.id.goToRegisterBtn);

        goToRegisterBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Login.this, Register.class);
                startActivity(intent);
                finish();
            }
        });

        loginBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = usernameET.getText().toString().trim();
                String loginPassword = loginPasswordET.getText().toString().trim();

                if (InternetConnection.isDeviceOnline(getApplicationContext())) {

                    if (username.length() == 0) {
                        usernameET.setError("Please enter your username");
                        return;
                    }
                    if (loginPassword.length() == 0) {
                        loginPasswordET.setError("Please enter your password");
                        return;
                    }

                    new LoginUser().execute(username, loginPassword);


                }
                else{
                    Toast.makeText(Login.this, "No Internet Connection", Toast.LENGTH_SHORT).show();
                }
            }
        });

    }



    public class LoginUser extends AsyncTask<String, Void, String> {

        @Override
        protected String doInBackground(String... strings) {
            String Email = strings[0];
            String Password = strings[1];

            OkHttpClient okHttpClient = new OkHttpClient();
            RequestBody formBody = new Builder()
                    .add("user_id", Email)
                    .add("user_password", Password)
                    .build();

            Request request = new Request.Builder()
                    .url(url_Login)
                    .post(formBody)
                    .build();

            Response response = null;
            try{
                response = okHttpClient.newCall(request).execute();
                if(response.isSuccessful()){
                    String result = response.body().string();
                    Log.i("TAG", "doInBackground: result: " + result);
                    if(result.equalsIgnoreCase("login")){

                        //Shared preferneces to store email so that user dont have to register again
                        SharedPreferences.Editor editor = getSharedPreferences("Safetyapp", MODE_PRIVATE).edit();
                        editor.putString("email", Email);
                        editor.apply();
                        Intent i = new Intent(Login.this,
                                MainActivity.class);
                        startActivity(i);
                        finish();
                    }else{
                        showToast("Email or Password mismatched!");
                    }
                }
            }catch (Exception e){
                e.printStackTrace();
            }
            return null;
        }
    }



    public void showToast(final String Text){
        this.runOnUiThread(new Runnable() {
            @Override
            public void run() {
                Toast.makeText(Login.this,
                        Text, Toast.LENGTH_LONG).show();
            }
        });
    }
}
