package com.example;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private FusedLocationProviderClient fusedLocationClient;
    private ExpertAdapter expertAdapter;

    private final List<Expert> allExperts = new ArrayList<>();
    private final List<Expert> displayedExperts = new ArrayList<>();

    private String currentQuery = "";
    private String currentSpecialty = "Tous";
    private boolean onlyAvailable = false;
    private int currentSortIndex = 0;

    private double userLat = 35.8256;
    private double userLng = 10.6084;

    private static final int LOCATION_PERMISSION_REQUEST_CODE = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

        chargerExperts();
        configurerUI();
        verifierPermissionGpsEtCalculerDistance();
    }

    private void chargerExperts() {
        allExperts.clear();
        allExperts.add(new Expert(1, "Mohamed Ben Salah", "Réparateur de machine à café", 45.0, "+21698111222", "mohamed.cafe@sos.tn", 35.8245, 10.6346, true, R.drawable.ic_spec_coffee));
        allExperts.add(new Expert(2, "Karim Trabelsi", "Serrurier", 55.0, "+21693222333", "karim.lock@sos.tn", 35.8312, 10.6123, false, R.drawable.ic_spec_lock));
        allExperts.add(new Expert(3, "Amine Gharbi", "Plombier", 40.0, "+21699333444", "amine.plumb@sos.tn", 35.8150, 10.6400, true, R.drawable.ic_spec_plumbing));
        allExperts.add(new Expert(4, "Sami Mejri", "Réparateur Telecom", 60.0, "+21692444555", "sami.telecom@sos.tn", 35.8400, 10.5900, false, R.drawable.ic_spec_telecom));
        allExperts.add(new Expert(5, "Lotfi Jaziri", "Électricien", 48.0, "+21691555666", "lotfi.elec@sos.tn", 35.8200, 10.6200, true, R.drawable.ic_spec_electric));
        allExperts.add(new Expert(6, "Nizar Khelifi", "Climaticien", 65.0, "+21697666777", "nizar.clim@sos.tn", 35.8500, 10.5800, false, R.drawable.ic_spec_ac));
        allExperts.add(new Expert(7, "Tarek Chebbi", "Vitrier", 35.0, "+21696777888", "tarek.glass@sos.tn", 35.8100, 10.6500, true, R.drawable.ic_spec_glass));
        allExperts.add(new Expert(8, "Riadh Bouazizi", "Plombier", 52.0, "+21695888999", "riadh.plumb@sos.tn", 35.8350, 10.6050, true, R.drawable.ic_spec_plumbing));
        allExperts.add(new Expert(9, "Hatem Mrad", "Électricien", 58.0, "+21694999000", "hatem.elec@sos.tn", 35.8050, 10.6600, false, R.drawable.ic_spec_electric));
        allExperts.add(new Expert(10, "Sondes Riahi", "Serrurier", 42.0, "+21690123456", "sondes.lock@sos.tn", 35.8450, 10.5950, true, R.drawable.ic_spec_lock));
        allExperts.add(new Expert(11, "Moez Guesmi", "Climaticien", 70.0, "+21693456789", "moez.clim@sos.tn", 35.7950, 10.6700, true, R.drawable.ic_spec_ac));
        allExperts.add(new Expert(12, "Leila Trabelsi", "Réparateur de machine à café", 50.0, "+21691876543", "leila.cafe@sos.tn", 35.8600, 10.5700, true, R.drawable.ic_spec_coffee));
    }

    private void configurerUI() {
        ListView lvExperts = findViewById(R.id.lvExperts);
        Switch switchDispo = findViewById(R.id.switchDisponibles);
        EditText etSearch = findViewById(R.id.etSearch);
        Button btnMap = findViewById(R.id.btnOpenMap);
        Spinner spinnerSort = findViewById(R.id.spinnerSort);
        TextView tvCount = findViewById(R.id.tvExpertCount);
        View emptyView = findViewById(R.id.emptyView);

        expertAdapter = new ExpertAdapter(this, displayedExperts);
        lvExperts.setAdapter(expertAdapter);
        lvExperts.setEmptyView(emptyView);

        switchDispo.setOnCheckedChangeListener((buttonView, isChecked) -> {
            onlyAvailable = isChecked;
            appliquerFiltres();
        });

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                currentQuery = s != null ? s.toString().trim() : "";
                appliquerFiltres();
            }
            @Override
            public void afterTextChanged(Editable s) {}
        });

        setupCategoryChips();

        String[] sortOptions = {"Tri : Par défaut", "Distance (plus proche)", "Tarif (croissant)", "Tarif (décroissant)"};
        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, sortOptions);
        spinnerSort.setAdapter(spinnerAdapter);
        spinnerSort.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                currentSortIndex = position;
                appliquerFiltres();
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        lvExperts.setOnItemClickListener((parent, view, position, id) -> {
            Expert expert = displayedExperts.get(position);
            int originalIndex = allExperts.indexOf(expert) + 1;

            Intent intent = new Intent(MainActivity.this, DetailActivity.class);
            intent.putExtra(IntentKeys.WS_EXPERT_NOM, expert.getNom());
            intent.putExtra(IntentKeys.WS_EXPERT_SPECIALITE, expert.getSpecialite());
            intent.putExtra(IntentKeys.WS_EXPERT_TARIF, expert.getTarifHoraire());
            intent.putExtra(IntentKeys.WS_EXPERT_TELEPHONE, expert.getTelephone());
            intent.putExtra(IntentKeys.WS_EXPERT_EMAIL, expert.getEmail());
            intent.putExtra(IntentKeys.WS_EXPERT_LAT, expert.getLatitude());
            intent.putExtra(IntentKeys.WS_EXPERT_LNG, expert.getLongitude());
            intent.putExtra(IntentKeys.WS_EXPERT_DISPO, expert.isEstDisponible());
            intent.putExtra(IntentKeys.WS_EXPERT_ICON, expert.getIconeResId());
            intent.putExtra(IntentKeys.WS_EXPERT_DISTANCE, expert.getDistanceKm());
            intent.putExtra(IntentKeys.WS_EXPERT_POSITION, originalIndex);
            intent.putExtra(IntentKeys.WS_EXPERT_TOTAL, allExperts.size());
            startActivity(intent);
        });

        btnMap.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, MapActivity.class);
            intent.putExtra(IntentKeys.WS_USER_LAT, userLat);
            intent.putExtra(IntentKeys.WS_USER_LNG, userLng);
            startActivity(intent);
        });
    }

    private void setupCategoryChips() {
        TextView chipTous = findViewById(R.id.chipTous);
        TextView chipPlomberie = findViewById(R.id.chipPlomberie);
        TextView chipSerrurerie = findViewById(R.id.chipSerrurerie);
        TextView chipElect = findViewById(R.id.chipElect);
        TextView chipClim = findViewById(R.id.chipClim);
        TextView chipTelecom = findViewById(R.id.chipTelecom);
        TextView chipGlass = findViewById(R.id.chipGlass);
        TextView chipCoffee = findViewById(R.id.chipCoffee);

        List<TextView> chips = new ArrayList<>();
        chips.add(chipTous);
        chips.add(chipPlomberie);
        chips.add(chipSerrurerie);
        chips.add(chipElect);
        chips.add(chipClim);
        chips.add(chipTelecom);
        chips.add(chipGlass);
        chips.add(chipCoffee);

        View.OnClickListener clickListener = v -> {
            for (TextView chip : chips) {
                if (chip != null) {
                    chip.setSelected(false);
                    chip.setBackgroundResource(R.drawable.bg_search_bar);
                }
            }
            v.setSelected(true);
            v.setBackgroundResource(R.drawable.bg_availability_dot);
            currentSpecialty = ((TextView) v).getText().toString();
            appliquerFiltres();
        };

        for (TextView chip : chips) {
            if (chip != null) chip.setOnClickListener(clickListener);
        }
        if (chipTous != null) chipTous.performClick();
    }

    private void verifierPermissionGpsEtCalculerDistance() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED ||
            ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
            obtenirDernierePositionEtCalculer();
        } else {
            ActivityCompat.requestPermissions(
                this,
                new String[]{Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION},
                LOCATION_PERMISSION_REQUEST_CODE
            );
        }
    }

    private void obtenirDernierePositionEtCalculer() {
        try {
            fusedLocationClient.getLastLocation().addOnSuccessListener(location -> {
                if (location != null) {
                    userLat = location.getLatitude();
                    userLng = location.getLongitude();
                }
                calculerToutesLesDistances();
                appliquerFiltres();
            }).addOnFailureListener(e -> {
                calculerToutesLesDistances();
                appliquerFiltres();
            });
        } catch (SecurityException e) {
            calculerToutesLesDistances();
            appliquerFiltres();
        }
    }

    private void calculerToutesLesDistances() {
        for (Expert exp : allExperts) {
            exp.setDistanceKm(calculerDistanceHaversine(userLat, userLng, exp.getLatitude(), exp.getLongitude()));
        }
    }

    private float calculerDistanceHaversine(double lat1, double lon1, double lat2, double lon2) {
        double r = 6371.0;
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2) +
                Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2)) *
                Math.sin(dLon / 2) * Math.sin(dLon / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return (float) (r * c);
    }

    private void appliquerFiltres() {
        List<Expert> filtered = new ArrayList<>();
        for (Expert expert : allExperts) {
            boolean matchDispo = !onlyAvailable || expert.isEstDisponible();
            boolean matchSpecialite = currentSpecialty.equals("Tous") || expert.getSpecialite().equalsIgnoreCase(currentSpecialty);
            boolean matchQuery = currentQuery.isEmpty() ||
                    expert.getNom().toLowerCase().contains(currentQuery.toLowerCase()) ||
                    expert.getSpecialite().toLowerCase().contains(currentQuery.toLowerCase());

            if (matchDispo && matchSpecialite && matchQuery) {
                filtered.add(expert);
            }
        }

        if (currentSortIndex == 1) {
            filtered.sort(Comparator.comparingDouble(Expert::getDistanceKm));
        } else if (currentSortIndex == 2) {
            filtered.sort(Comparator.comparingDouble(Expert::getTarifHoraire));
        } else if (currentSortIndex == 3) {
            filtered.sort((e1, e2) -> Double.compare(e2.getTarifHoraire(), e1.getTarifHoraire()));
        }

        displayedExperts.clear();
        displayedExperts.addAll(filtered);
        expertAdapter.updateList(displayedExperts);

        TextView tvCount = findViewById(R.id.tvExpertCount);
        if (tvCount != null) {
            tvCount.setText(displayedExperts.size() + " expert" + (displayedExperts.size() > 1 ? "s" : ""));
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == LOCATION_PERMISSION_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                obtenirDernierePositionEtCalculer();
            } else {
                calculerToutesLesDistances();
                appliquerFiltres();
            }
        }
    }
}
