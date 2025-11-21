package com.example.mobileimup;  // SESUAIKAN dengan package di activity lain

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

import java.util.ArrayList;
import java.util.List;

public class DisposalActivity extends FragmentActivity implements OnMapReadyCallback {

    private GoogleMap mMap;
    private TextView txtPlaceName, txtPlaceAddress;
    private Button btnDirection;

    // lokasi yang sedang dipilih
    private DisposalLocation selectedLocation;
    // daftar semua lokasi TPS / bank sampah
    private List<DisposalLocation> locations = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_disposal);

        txtPlaceName = findViewById(R.id.txtPlaceName);
        txtPlaceAddress = findViewById(R.id.txtPlaceAddress);
        btnDirection = findViewById(R.id.btnDirection);

        locations = getLocations();

        SupportMapFragment mapFragment =
                (SupportMapFragment) getSupportFragmentManager().findFragmentById(R.id.map);

        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }

        btnDirection.setOnClickListener(v -> {
            if (selectedLocation != null) {
                String uri = "geo:0,0?q="
                        + selectedLocation.lat + "," + selectedLocation.lng
                        + "(" + Uri.encode(selectedLocation.name) + ")";
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(uri));
                intent.setPackage("com.google.android.apps.maps");
                startActivity(intent);
            } else {
                Toast.makeText(this, "Pilih lokasi dulu di peta", Toast.LENGTH_SHORT).show();
            }
        });
    }


    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        mMap = googleMap;

        // tambahkan marker untuk setiap lokasi
        for (DisposalLocation loc : locations) {
            LatLng pos = new LatLng(loc.lat, loc.lng);
            mMap.addMarker(new MarkerOptions()
                    .position(pos)
                    .title(loc.name));
        }

        // fokus awal ke lokasi pertama
        if (!locations.isEmpty()) {
            DisposalLocation first = locations.get(0);
            LatLng firstPos = new LatLng(first.lat, first.lng);
            mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(firstPos, 13f));
        }

        // ketika marker diklik
        mMap.setOnMarkerClickListener(marker -> {
            for (DisposalLocation loc : locations) {
                if (loc.name.equals(marker.getTitle())) {
                    selectedLocation = loc;
                    txtPlaceName.setText(loc.name);
                    txtPlaceAddress.setText(loc.address);
                    break;
                }
            }
            return false; // supaya info window default Google tetap muncul
        });
    }

    // contoh data lokasi TPS / bank sampah
    private List<DisposalLocation> getLocations() {
        List<DisposalLocation> list = new ArrayList<>();

        // ini contoh, nanti ganti dengan koor beneran di kotamu
        list.add(new DisposalLocation(
                "Bank Sampah Hijau Lestari",
                "Jl. Melati No. 5, Kota X",
                -6.914744, 107.609810
        ));

        list.add(new DisposalLocation(
                "TPS Sukamaju",
                "Jl. Sukamaju No. 10, Kota X",
                -6.916000, 107.610500
        ));

        list.add(new DisposalLocation(
                "TPA Kota X",
                "Jl. Raya TPA No. 1, Kota X",
                -6.920000, 107.603000
        ));

        return list;
    }

    // inner class: model lokasi
    private static class DisposalLocation {
        String name;
        String address;
        double lat;
        double lng;

        DisposalLocation(String name, String address, double lat, double lng) {
            this.name = name;
            this.address = address;
            this.lat = lat;
            this.lng = lng;
        }
    }
}
