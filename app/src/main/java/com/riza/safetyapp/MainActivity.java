package com.riza.safetyapp;

import android.Manifest;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.location.Location;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.provider.Settings;
import android.telephony.SmsManager;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import android.widget.Toast;
import android.widget.Toolbar;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.navigation.NavigationView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity implements OnMapReadyCallback {



    private FloatingActionButton fab,fab_police,fab_ambulance,fab_firestation,fab_call;
    private DrawerLayout mDrawerLayout;
    private ActionBarDrawerToggle mToggle;
    private NavigationView navigationView;
    public static final int MY_PERMISSIONS_REQUEST_LOCATION = 99;
    public static final int MY_PERMISSIONS_REQUEST_SEND_SMS = 97;
    public static final int  MY_PERMISSIONS_REQUEST_READ_CONTACTS = 98;
    private static final String TAG = "MainActivity";


    double longitude = 0;
    double latitude = 0;
    private SupportMapFragment mapFragment;
    private FusedLocationProviderClient mFusedLocationClient;
    //    private Location location;
    private LatLng latLng;
    private FloatingActionButton locationFAB;
    private GoogleMap mMap;


    private static String message = "Need Your Help.I'm in danger.Contact me ASAP!";
    private FloatingActionButton btnSOS;

    private boolean isRotate;
    private Animation fab_open,fab_close;

    private String policeNum = "100";
    private String ambulanceNum="102";
    private String firestationNum="101";

    private MediaPlayer mp;






    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mDrawerLayout = findViewById(R.id.drawer);
        mToggle = new ActionBarDrawerToggle(this, mDrawerLayout, R.string.open, R.string.close);



        mFusedLocationClient = LocationServices.getFusedLocationProviderClient(this);
        mDrawerLayout.addDrawerListener(mToggle);




        mToggle.syncState();
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        navigationView = findViewById(R.id.navigationView);

        //siren sound
//         final MediaPlayer mp=MediaPlayer.create(this,R.raw.siren);
        mp =MediaPlayer.create(this,R.raw.siren);

        //Get contact numbers from shared preferences
        SharedPreferences preferences = getSharedPreferences("Safetyapp", MODE_PRIVATE);
        final String FirstNumber = preferences.getString("firstNum", "");
        final String SecondNumber = preferences.getString("secondNum", "");
        final String ThirdNumber = preferences.getString("thirdNum", "");
        final String FourthNumber = preferences.getString("fourthNum", "");


        FloatingActionButton fab = (FloatingActionButton) findViewById(R.id.fabPhone);
        fab_police = (FloatingActionButton) findViewById(R.id.fab_police);
        fab_ambulance = (FloatingActionButton) findViewById(R.id.fab_ambulance);
        fab_firestation = (FloatingActionButton) findViewById(R.id.fab_firebirgde);
        fab_close = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.close);
        fab_open = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.open);
        fab_call=(FloatingActionButton) findViewById(R.id.fab_call);
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) { mDrawerLayout.closeDrawer(Gravity.LEFT);
                isRotate=ViewAnimation.rotateFab(view,!isRotate);
                if(isRotate){
                   fab_police.setClickable(true);
                   fab_ambulance.setClickable(true);
                   fab_firestation.setClickable(true);
                   fab_call.setClickable(true);
                   fab_police.startAnimation(fab_open);
                   fab_ambulance.startAnimation(fab_open);
                   fab_firestation.startAnimation(fab_open);
                   fab_call.startAnimation(fab_open);


                }
                else{
                    fab_police.setClickable(false);
                    fab_ambulance.setClickable(false);
                    fab_firestation.setClickable(false);
                    fab_call.setClickable(false);
                    fab_police.startAnimation(fab_close);
                    fab_ambulance.startAnimation(fab_close);
                    fab_firestation.startAnimation(fab_close);
                    fab_call.startAnimation(fab_close);

                }

            }
        });

        // fab buttons



        fab_police.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
             Toast.makeText(MainActivity.this,"Police",Toast.LENGTH_SHORT).show();
             makeCall(policeNum);
            }
        });
        fab_ambulance.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this,"Ambulance",Toast.LENGTH_SHORT).show();
                makeCall(ambulanceNum);
            }
        });
        fab_firestation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this,"Firesatation",Toast.LENGTH_SHORT).show();
                makeCall(firestationNum);
            }
        });
        fab_call.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this,"Call",Toast.LENGTH_SHORT).show();
            }
        });




        // Obtain the SupportMapFragment and get notified when the map is ready to be used.
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        mapFragment.getMapAsync(MainActivity.this);

        locationFAB = findViewById(R.id.locationBtn);

        locationFAB.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                fetchAndShowLocation(mMap);
            }
        });

        btnSOS = findViewById(R.id.sos_btn);
        btnSOS.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                SharedPreferences preferences = getSharedPreferences("SafetyApp", MODE_PRIVATE);
                String FirstNum = preferences.getString("firstNum", "");
                String SecondNum = preferences.getString("secondNum", "");
                String ThirdNum = preferences.getString("thirdNum", "");
                String FourthNum = preferences.getString("fourthNum", "");

                if(!FirstNum.isEmpty()) {
                    sendSMS(FirstNum, message);
                }if(!SecondNum.isEmpty()) {
                    sendSMS(SecondNum, message);
                }if(!ThirdNum.isEmpty()) {
                    sendSMS(ThirdNum, message);
                }if(!FourthNum.isEmpty()) {
                    sendSMS(FourthNum, message);
                }
            }
        });

        mToggle = new ActionBarDrawerToggle(this, mDrawerLayout, R.string.open,
                R.string.close) {
//            public void onDrawerClosed(View view) {
//                fab_call.setVisibility(View.VISIBLE);
//            }
//
//            public void onDrawerOpened(View drawerView) {
//                // Hide/Disable the FAB
//                fab_call.setVisibility(View.INVISIBLE);
//
//            }

            @Override
            public void onDrawerSlide(View drawerView, float offset){
                fab_call.setAlpha(offset);
            }
        };




        // navigation menu lists
        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int id = item.getItemId();
                switch (id) {

                    case R.id.navigation_profile:
                        Toast.makeText(MainActivity.this, "profile", Toast.LENGTH_SHORT).show();
                        Intent profileIntent =new Intent(MainActivity.this,Profile.class);
                        startActivity(profileIntent);
                        break;
                    case R.id.navigation_favorite:
                        Toast.makeText(MainActivity.this, "setting", Toast.LENGTH_SHORT).show();
                        Intent favIntent = new Intent(MainActivity.this,Favourite.class);
                        startActivity(favIntent);
                        break;
                    case R.id.navigation_phone:
                        Toast.makeText(MainActivity.this, "Phone", Toast.LENGTH_SHORT).show();
                        Intent phoneIntent=new Intent(MainActivity.this,Phone.class);
                        startActivity(phoneIntent);
                        break;


                    case R.id.navigation_logout:
                        Toast.makeText(MainActivity.this, "logout", Toast.LENGTH_SHORT).show();
                        SharedPreferences.Editor editor=MainActivity.this.getSharedPreferences("Safety app",MODE_PRIVATE).edit();
                        editor.clear();
                        editor.commit();
                        startActivity(new Intent(MainActivity.this,Login.class));
                        finish();
                        break;
                    default:
                        return true;
                }

                mDrawerLayout.closeDrawers();
                return true;

            }
        });



    }



    static int i=0;
    public boolean onKeyDown(int keyCode, KeyEvent event)
    {
        if(event.getKeyCode()== KeyEvent.KEYCODE_POWER){
            i++;
            if(i==2){
                Toast.makeText(this, "Power ", Toast.LENGTH_SHORT).show();
            }
        }
        return super.onKeyDown(keyCode, event);
    }







    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        switch (item.getItemId()){
            //siren sound
            case R.id.navigation_bell:
                if (mp.isPlaying()) {
                    mp.stop();
                    mp = MediaPlayer.create(this,R.raw.siren);
                }
                else {
                mp.start();
                }

        }

        if (mToggle.onOptionsItemSelected(item))
            return true;

        return super.onOptionsItemSelected(item);




    }


    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu, menu);
        return true;
    }



//    @Override
//    public boolean onKeyDown(int keyCode, KeyEvent event)
//    {
//
//        Log.e("KeyCode", "KeyCode:" + keyCode);
//        Log.e("KeyEvent", "KeyEvent" + event);
//
//        return true;
//
//    }



    @Override
    public void onStart() {
        super.onStart();
        checkLocationPermission();
        checkSMSPermission();
    }

    private void makeCall(String phoneNumber){
        Intent intent = new Intent(Intent.ACTION_CALL);
        intent.setData(Uri.parse("tel:" + phoneNumber));
        if (ActivityCompat.checkSelfPermission(MainActivity.this,
                Manifest.permission.CALL_PHONE) != PackageManager.PERMISSION_GRANTED) {
            return;
        }
        startActivity(intent);
    }


    public boolean checkLocationPermission() {
        if (ContextCompat.checkSelfPermission(this,
                Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {

            // Should we show an explanation?
            if (ActivityCompat.shouldShowRequestPermissionRationale(this,
                    Manifest.permission.ACCESS_FINE_LOCATION)) {

                // Show an explanation to the user *asynchronously* -- don't block
                // this thread waiting for the user's response! After the user
                // sees the explanation, try again to request the permission.
                new AlertDialog.Builder(this)
                        .setTitle(R.string.title_location_permission)
                        .setMessage(R.string.text_location_permission)
                        .setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialogInterface, int i) {
                                //Prompt the user once explanation has been shown
                                ActivityCompat.requestPermissions(MainActivity.this,
                                        new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                                        MY_PERMISSIONS_REQUEST_LOCATION);


                            }
                        })
                        .create()
                        .show();


            } else {
                // No explanation needed, we can request the permission.
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                        MY_PERMISSIONS_REQUEST_LOCATION);
            }
            return false;
        } else {
            return true;
        }
    }

    private void fetchAndShowLocation(GoogleMap googleMap) {
        mMap = googleMap;


        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            // TODO: Consider calling
            //    ActivityCompat#requestPermissions
            // here to request the missing permissions, and then overriding
            //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
            //                                          int[] grantResults)
            // to handle the case where the user grants the permission. See the documentation
            // for ActivityCompat#requestPermissions for more details.
            checkLocationPermission();
        }
        mFusedLocationClient.getLastLocation()
                .addOnSuccessListener(this, new OnSuccessListener<Location>() {
                    @Override
                    public void onSuccess(Location location) {
                        // Got last known location. In some rare situations this can be null.
                        if (location != null) {
                            latitude = location.getLatitude();
                            longitude = location.getLongitude();
                            latLng = new LatLng(latitude, longitude);
                            Log.i("TAG", "onMapReady: latlng: " + latLng.toString());
                            // zoom level recommended
                            // 1: World
                            // 5: Landmass/continent
                            // 10: City
                            // 15: Streets
                            // 20: Buildings
                            float zoomLevel = 15.0f; //This goes up to 21


                            // Creating a marker
                            MarkerOptions markerOptions = new MarkerOptions();

                            // Setting the position for the marker
                            markerOptions.position(latLng);
                            // Setting the title for the marker.
                            // This will be displayed on taping the marker
                            markerOptions.title("You are currently here!");
//                            googleMap.addMarker(new MarkerOptions()
//                                    .position(new LatLng(latitude, longitude))
//                                    .title("Your position")).showInfoWindow();
                            mMap.clear();
                            mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(latLng, zoomLevel));
                            mMap.addMarker(markerOptions);


                        } else {
                            Toast.makeText(getApplicationContext(), "Please enable location.", Toast.LENGTH_LONG).show();
                           openLocationSettings();

                        }
                    }
                });

    }

//    public boolean checkContactPermission{
//        if (ContextCompat.checkSelfPermission(this,
//                Manifest.permission.READ_CONTACTS)
//                != PackageManager.PERMISSION_GRANTED) {
//
//// Should we show an explanation?
//            if (ActivityCompat.shouldShowRequestPermissionRationale(this,
//                    Manifest.permission.READ_CONTACTS)) {
//
//                // Show an expanation to the user *asynchronously* -- don't block
//                // this thread waiting for the user's response! After the user
//                // sees the explanation, try again to request the permission.
//
//
//                new AlertDialog.Builder(this)
//                        .setTitle(R.string.)
//                        .setMessage(R.string.text_sms_permission)
//                        .setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() {
//                            @Override
//                            public void onClick(DialogInterface dialogInterface, int i) {
//                                //Prompt the user once explanation has been shown
//                                ActivityCompat.requestPermissions(MainActivity.this,
//                                        new String[]{Manifest.permission.READ_CONTACTS},
//                                        MY_PERMISSIONS_REQUEST_READ_CONTACTS);
//
//
//                            }
//                        })
//                        .create()
//                        .show();
//
//
//            }else {
//
//
//                ActivityCompat.requestPermissions(this,
//                        new String[]{Manifest.permission.READ_CONTACTS},
//                        MY_PERMISSIONS_REQUEST_READ_CONTACTS);
//
//            }
//
//        }
//    }


    public boolean checkSMSPermission() {
        if (ContextCompat.checkSelfPermission(this,
                Manifest.permission.SEND_SMS)
                != PackageManager.PERMISSION_GRANTED) {

            // Should we show an explanation?
            if (ActivityCompat.shouldShowRequestPermissionRationale(this,
                    Manifest.permission.SEND_SMS)) {

                // Show an explanation to the user *asynchronously* -- don't block
                // this thread waiting for the user's response! After the user
                // sees the explanation, try again to request the permission.
                new AlertDialog.Builder(this)
                        .setTitle(R.string.title_sms_permission)
                        .setMessage(R.string.text_sms_permission)
                        .setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialogInterface, int i) {
                                //Prompt the user once explanation has been shown
                                ActivityCompat.requestPermissions(MainActivity.this,
                                        new String[]{Manifest.permission.SEND_SMS},
                                        MY_PERMISSIONS_REQUEST_SEND_SMS);


                            }
                        })
                        .create()
                        .show();


            } else {
                // No explanation needed, we can request the permission.
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.SEND_SMS},
                        MY_PERMISSIONS_REQUEST_SEND_SMS);
            }
            return false;
        } else {
            return true;
        }
    }
    private void openLocationSettings() {
        Intent intent = new Intent();
        intent.setAction(Settings.ACTION_LOCATION_SOURCE_SETTINGS);
        startActivity(intent);
    }




    //message sending to favourite contact numbers
    public void sendSMS(String phoneNo, String msg) {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.SEND_SMS) != PackageManager.PERMISSION_GRANTED) {
            // TODO: Consider calling
            //    ActivityCompat#requestPermissions
            // here to request the missing permissions, and then overriding
            //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
            //                                          int[] grantResults)
            // to handle the case where the user grants the permission. See the documentation
            // for ActivityCompat#requestPermissions for more details.
            checkSMSPermission();
        }
        try {
            StringBuffer smsBody = new StringBuffer();
            smsBody.append("http://maps.google.com?q=");
            SmsManager smsManager = SmsManager.getDefault();
            msg = msg + "My Location is"+ smsBody + latitude + "," + longitude;
//            smsManager.sendTextMessage(phoneNo, null, msg, null, null);
            Toast.makeText(getApplicationContext(), "msg: " + msg, Toast.LENGTH_LONG).show();
            if (latitude == 0.0) {
                Toast.makeText(getApplicationContext(), "Currently gps has not found your location....", Toast.LENGTH_LONG).show();
            }

        else {
            Toast.makeText(getApplicationContext(), "GPS is currently off...", Toast.LENGTH_LONG).show();
        }

        } catch (Exception ex) {
            Toast.makeText(getApplicationContext(), ex.getMessage().toString(), Toast.LENGTH_LONG).show();
            ex.printStackTrace();
        }
    }






    @Override
    public void onMapReady(GoogleMap googleMap) {
        fetchAndShowLocation(googleMap);
    }
}
