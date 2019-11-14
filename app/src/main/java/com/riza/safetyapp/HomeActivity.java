package com.riza.safetyapp;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;

import android.Manifest;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.IBinder;
import android.preference.PreferenceManager;
import android.provider.Settings;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.LocationSource;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class HomeActivity extends Fragment {

    double longitude = 0;
    double latitude = 0;
    private RelativeLayout rlDisplay;
    private LinearLayout llDisplay;
    private TextView textview;
    private Button btnRetry;
    public static final int MY_PERMISSIONS_REQUEST_LOCATION = 99;
    // The BroadcastReceiver used to listen from broadcasts from the service.
//    private MyReceiver myReceiver;

    private SupportMapFragment mapFragment;
    private FusedLocationProviderClient mFusedLocationClient;
    //    private Location location;
    private LatLng latLng;
    private FloatingActionButton locationFAB;
    GoogleMap map;

//    // Tracks the bound state of the service.
//    private boolean mBound = false;
//
//
//    // A reference to the service used to get location updates.
//    private LocationUpdatesService mService = null;
//
//    // Monitors the state of the connection to the service.
//    private final ServiceConnection mServiceConnection = new ServiceConnection() {
//
//        @Override
//        public void onServiceConnected(ComponentName name, IBinder service) {
//            LocationUpdatesService.LocalBinder binder = (LocationUpdatesService.LocalBinder) service;
//            mService = binder.getService();
//            mBound = true;
//        }
//
//        @Override
//        public void onServiceDisconnected(ComponentName name) {
//            mService = null;
//            mBound = false;
//        }
//    };


    public static HomeActivity newInstance() {
        HomeActivity homeActivity = new HomeActivity();
        return homeActivity;
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
//        myReceiver = new MyReceiver();
        mFusedLocationClient = LocationServices.getFusedLocationProviderClient(getActivity());

    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.activity_home, container, false);
        rlDisplay=view.findViewById(R.id.rlDisplay);
        llDisplay=view.findViewById(R.id.llDisplay);
        textview=view.findViewById(R.id.textView);
        btnRetry=view.findViewById(R.id.btnRetry);
        //check internet connection
        checkInternet();

        btnRetry.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                checkInternet();
            }
        });

        locationFAB = view.findViewById(R.id.locationBtn);

        locationFAB.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                fetchAndShowLocation(map);
            }
        });

        mapFragment = (SupportMapFragment) getChildFragmentManager().findFragmentById(R.id.map);
        mapFragment.getMapAsync(new OnMapReadyCallback() {
            @Override
            public void onMapReady(GoogleMap googleMap) {
                fetchAndShowLocation(googleMap);
            }
        });
        return view;
    }

    private void checkInternet(){
        if(Utility.isDeviceOnline(getActivity())){
            rlDisplay.setVisibility(View.VISIBLE);
            llDisplay.setVisibility(View.GONE);

        }
        else{
            llDisplay.setVisibility(View.VISIBLE);
            rlDisplay.setVisibility(View.GONE);
        }
    }

//    @Override
//    public void onStart() {
//        super.onStart();
//
//
//        mService.requestLocationUpdates();
//
//
////                mService.removeLocationUpdates();
//
//
//        // Bind to the service. If the service is in foreground mode, this signals to the service
//        // that since this activity is in the foreground, the service can exit foreground mode.
//        getActivity().bindService(new Intent(getContext(), LocationUpdatesService.class), mServiceConnection,
//                Context.BIND_AUTO_CREATE);
//    }

//    @Override
//    public void onResume() {
//        super.onResume();
//        LocalBroadcastManager.getInstance(getContext()).registerReceiver(myReceiver,
//                new IntentFilter(LocationUpdatesService.ACTION_BROADCAST));
//    }


//    @Override
//    public void onPause() {
//        LocalBroadcastManager.getInstance(getContext()).unregisterReceiver(myReceiver);
//        super.onPause();
//    }

//    @Override
//    public void onStop() {
//        if (mBound) {
//            // Unbind from the service. This signals to the service that this activity is no longer
//            // in the foreground, and the service can respond by promoting itself to a foreground
//            // service.
//            getActivity().unbindService(mServiceConnection);
//            mBound = false;
//        }
//        super.onStop();
//    }

    private void fetchAndShowLocation(GoogleMap googleMap) {
        map = googleMap;
        mFusedLocationClient.getLastLocation()
                .addOnSuccessListener(getActivity(), new OnSuccessListener<Location>() {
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

                            map.animateCamera(CameraUpdateFactory.newLatLngZoom(latLng, zoomLevel));
                            map.addMarker(markerOptions);

                        } else {
                            Toast.makeText(getContext(), "Please enable location.", Toast.LENGTH_LONG).show();
                            openLocationSettings();
                        }
                    }
                });

    }



    private void openLocationSettings() {
        Intent intent = new Intent();
        intent.setAction(Settings.ACTION_LOCATION_SOURCE_SETTINGS);
        startActivity(intent);
    }

    /**
     * Receiver for broadcasts sent by {@link LocationUpdatesService}.
     */
    private class MyReceiver extends BroadcastReceiver {
        @Override
        public void onReceive(Context context, Intent intent) {
            Location location = intent.getParcelableExtra(LocationUpdatesService.EXTRA_LOCATION);
            if (location != null) {
                Toast.makeText(getContext(), Utils.getLocationText(location),
                        Toast.LENGTH_SHORT).show();
            }
        }
    }
//
//    @Override
//    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String s) {
//        // Update the buttons state depending on whether location updates are being requested.
//        if (s.equals(Utils.KEY_REQUESTING_LOCATION_UPDATES)) {
//            setButtonsState(sharedPreferences.getBoolean(Utils.KEY_REQUESTING_LOCATION_UPDATES,
//                    false));
//        }
//    }

}
