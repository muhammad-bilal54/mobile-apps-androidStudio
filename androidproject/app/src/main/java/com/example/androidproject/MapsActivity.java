package com.example.androidproject;

import androidx.fragment.app.FragmentActivity;
import android.os.Bundle;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.example.androidproject.databinding.ActivityMapsBinding;

public class MapsActivity extends FragmentActivity implements OnMapReadyCallback {

    private GoogleMap mMap;
    private ActivityMapsBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMapsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Obtain the SupportMapFragment and get notified when the map is ready to be used.
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);
    }

    /**
     * Manipulates the map once available.
     * This callback is triggered when the map is ready to be used.
     * This is where we can add markers or lines, add listeners or move the camera. In this case,
     * we add markers for labs near Islamabad and Rawalpindi, Pakistan.
     * If Google Play services is not installed on the device, the user will be prompted to install
     * it inside the SupportMapFragment. This method will only be triggered once the user has
     * installed Google Play services and returned to the app.
     */
    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;

        // Define lab locations near Islamabad
        LatLng lab1Isb = new LatLng(33.71065304934954, 73.05875778461618); // Example coordinates for a lab in Islamabad
        LatLng lab2Isb = new LatLng(33.710175744903026, 73.05790279927403); // Example coordinates for another lab in Islamabad
        LatLng lab3Isb = new LatLng(33.709947547634684, 73.05790561858842); // Example coordinates for another lab in Islamabad

        // Define lab locations near Rawalpindi
        LatLng lab1Rwp = new LatLng(33.62789553711746, 73.07009766958782); // Example coordinates for a lab in Rawalpindi
        LatLng lab2Rwp = new LatLng(33.62771236377501, 73.06995017820546); // Example coordinates for another lab in Rawalpindi
        LatLng lab3Rwp = new LatLng(33.63117381276085, 73.06177496781207); // Example coordinates for another lab in Rawalpindi

        // Add markers for each lab in Islamabad with test information
        mMap.addMarker(new MarkerOptions()
                .position(lab1Isb)
                .title("Excel Lab")
                .snippet("Available tests: Blood Test, COVID-19 Test"));
        mMap.addMarker(new MarkerOptions()
                .position(lab2Isb)
                .title("islamabad Health care Lab ")
                .snippet("Available tests: Urine Test, X-Ray"));
        mMap.addMarker(new MarkerOptions()
                .position(lab3Isb)
                .title("Pure Health Lab")
                .snippet("Available tests: MRI, CT Scan"));

        // Add markers for each lab in Rawalpindi with test information
        mMap.addMarker(new MarkerOptions()
                .position(lab1Rwp)
                .title("City Lab")
                .snippet("Available tests: Blood Test, ECG"));
        mMap.addMarker(new MarkerOptions()
                .position(lab2Rwp)
                .title("Lab 2 in Rawalpindi")
                .snippet("Available tests: COVID-19 Test, Ultrasound"));
        mMap.addMarker(new MarkerOptions()
                .position(lab3Rwp)
                .title("Lab 3 in Rawalpindi")
                .snippet("Available tests: Dental X-Ray, Mammogram"));

        // Move the camera to a central location between Islamabad and Rawalpindi
        LatLng centralLocation = new LatLng(33.6844, 73.0479); // Adjust this if necessary
        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(centralLocation, 11));
    }
}
