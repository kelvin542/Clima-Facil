package com.seuapp.climafacil.ui.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.seuapp.climafacil.R;

public class MapFragment extends Fragment implements OnMapReadyCallback {

    private GoogleMap mMap;

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_map, container, false);

        SupportMapFragment mapFragment = new SupportMapFragment();
        getChildFragmentManager().beginTransaction()
                .replace(R.id.map_container, mapFragment)
                .commitNow();
        mapFragment.getMapAsync(this);
        return v;
    }

    @Override public void onMapReady(@NonNull GoogleMap googleMap) {
        mMap = googleMap;
        String city = requireActivity().getSharedPreferences("prefs", getContext().MODE_PRIVATE)
                .getString("last_city", "Curitiba, PR");
        float lat = requireActivity().getSharedPreferences("prefs", getContext().MODE_PRIVATE)
                .getFloat("last_lat", -25.4284f);
        float lng = requireActivity().getSharedPreferences("prefs", getContext().MODE_PRIVATE)
                .getFloat("last_lng", -49.2733f);

        LatLng pos = new LatLng(lat, lng);
        mMap.clear();
        mMap.addMarker(new MarkerOptions().position(pos).title(city));
        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(pos, 11f));
    }
}
