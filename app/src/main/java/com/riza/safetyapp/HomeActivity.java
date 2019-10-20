package com.riza.safetyapp;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.tasks.OnSuccessListener;

public class HomeActivity extends Fragment {

    double longitude = 0;
    double latitude = 0;
    private SupportMapFragment mapFragment;
    private FusedLocationProviderClient mFusedLocationClient;
    //    private Location location;
    private LatLng latLng;

    public static HomeActivity newInstance(){
        HomeActivity homeActivity = new HomeActivity();
        return homeActivity;
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mFusedLocationClient = LocationServices.getFusedLocationProviderClient(getActivity());


    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.activity_home, container, false);

        mapFragment = (SupportMapFragment) getChildFragmentManager().findFragmentById(R.id.map);
        mapFragment.getMapAsync(new OnMapReadyCallback() {
            @Override
            public void onMapReady(GoogleMap googleMap) {
                fetchAndShowLocation(googleMap);
            }
        });
        return view;
    }

    private void fetchAndShowLocation(GoogleMap googleMap) {
        final GoogleMap map = googleMap;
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
}
