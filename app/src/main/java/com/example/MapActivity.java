package com.example;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.MarkerOptions;
import java.util.Arrays;
import java.util.List;

public class MapActivity extends AppCompatActivity implements OnMapReadyCallback {

    private GoogleMap mMap;
    private double userLat = 35.8256;
    private double userLng = 10.6084;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_map);

        userLat = getIntent().getDoubleExtra(IntentKeys.WS_USER_LAT, 35.8256);
        userLng = getIntent().getDoubleExtra(IntentKeys.WS_USER_LNG, 10.6084);

        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;

        LatLng userLocation = new LatLng(userLat, userLng);
        mMap.addMarker(new MarkerOptions()
                .position(userLocation)
                .title("Votre position")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_AZURE)));

        List<ExpertMapItem> experts = Arrays.asList(
            new ExpertMapItem("Mohamed Ben Salah (Café)", new LatLng(35.8245, 10.6346), true),
            new ExpertMapItem("Karim Trabelsi (Serrurier)", new LatLng(35.8312, 10.6123), false),
            new ExpertMapItem("Amine Gharbi (Plombier)", new LatLng(35.8150, 10.6400), true),
            new ExpertMapItem("Sami Mejri (Telecom)", new LatLng(35.8400, 10.5900), false),
            new ExpertMapItem("Lotfi Jaziri (Électricien)", new LatLng(35.8200, 10.6200), true),
            new ExpertMapItem("Nizar Khelifi (Climaticien)", new LatLng(35.8500, 10.5800), false),
            new ExpertMapItem("Tarek Chebbi (Vitrier)", new LatLng(35.8100, 10.6500), true),
            new ExpertMapItem("Riadh Bouazizi (Plombier)", new LatLng(35.8350, 10.6050), true),
            new ExpertMapItem("Hatem Mrad (Électricien)", new LatLng(35.8050, 10.6600), false),
            new ExpertMapItem("Sondes Riahi (Serrurier)", new LatLng(35.8450, 10.5950), true),
            new ExpertMapItem("Moez Guesmi (Climaticien)", new LatLng(35.7950, 10.6700), true),
            new ExpertMapItem("Leila Trabelsi (Café)", new LatLng(35.8600, 10.5700), true)
        );

        LatLngBounds.Builder boundsBuilder = new LatLngBounds.Builder();
        boundsBuilder.include(userLocation);

        for (ExpertMapItem exp : experts) {
            float markerColor = exp.disponible ? BitmapDescriptorFactory.HUE_GREEN : BitmapDescriptorFactory.HUE_RED;
            mMap.addMarker(new MarkerOptions()
                    .position(exp.latLng)
                    .title(exp.name)
                    .snippet(exp.disponible ? "Disponible" : "Indisponible")
                    .icon(BitmapDescriptorFactory.defaultMarker(markerColor)));
            boundsBuilder.include(exp.latLng);
        }

        try {
            LatLngBounds bounds = boundsBuilder.build();
            mMap.animateCamera(CameraUpdateFactory.newLatLngBounds(bounds, 100));
        } catch (Exception e) {
            mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(userLocation, 12f));
        }

        mMap.setOnInfoWindowClickListener(marker -> {
            if (!"Votre position".equals(marker.getTitle())) {
                Intent intent = new Intent(MapActivity.this, DetailActivity.class);
                intent.putExtra(IntentKeys.WS_EXPERT_NOM, marker.getTitle() != null ? marker.getTitle() : "Expert");
                intent.putExtra(IntentKeys.WS_EXPERT_SPECIALITE, "Intervenant spécialisé");
                intent.putExtra(IntentKeys.WS_EXPERT_TARIF, 45.0);
                intent.putExtra(IntentKeys.WS_EXPERT_TELEPHONE, "+21698111222");
                intent.putExtra(IntentKeys.WS_EXPERT_EMAIL, "expert@sos.tn");
                intent.putExtra(IntentKeys.WS_EXPERT_LAT, marker.getPosition().latitude);
                intent.putExtra(IntentKeys.WS_EXPERT_LNG, marker.getPosition().longitude);
                intent.putExtra(IntentKeys.WS_EXPERT_DISPO, true);
                intent.putExtra(IntentKeys.WS_EXPERT_ICON, R.drawable.ic_expert_wrench);
                intent.putExtra(IntentKeys.WS_EXPERT_DISTANCE, 2.5f);
                intent.putExtra(IntentKeys.WS_EXPERT_POSITION, 1);
                intent.putExtra(IntentKeys.WS_EXPERT_TOTAL, 12);
                startActivity(intent);
            }
        });
    }

    private static class ExpertMapItem {
        String name;
        LatLng latLng;
        boolean disponible;

        ExpertMapItem(String name, LatLng latLng, boolean disponible) {
            this.name = name;
            this.latLng = latLng;
            this.disponible = disponible;
        }
    }
}
