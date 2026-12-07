package com.example;

import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;

// Activite 2: Fiche d-intervention mta3 l-expert elli khtarna
public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        Intent intent = getIntent();
        String nom = intent.getStringExtra(IntentKeys.WS_EXPERT_NOM);
        if (nom == null) nom = "Inconnu";
        String specialite = intent.getStringExtra(IntentKeys.WS_EXPERT_SPECIALITE);
        if (specialite == null) specialite = "";
        double tarif = intent.getDoubleExtra(IntentKeys.WS_EXPERT_TARIF, 0.0);
        String telephone = intent.getStringExtra(IntentKeys.WS_EXPERT_TELEPHONE);
        if (telephone == null) telephone = "";
        String email = intent.getStringExtra(IntentKeys.WS_EXPERT_EMAIL);
        if (email == null) email = "";
        double lat = intent.getDoubleExtra(IntentKeys.WS_EXPERT_LAT, 0.0);
        double lng = intent.getDoubleExtra(IntentKeys.WS_EXPERT_LNG, 0.0);
        boolean dispo = intent.getBooleanExtra(IntentKeys.WS_EXPERT_DISPO, true);
        int iconRes = intExtraOrFallback(intent, IntentKeys.WS_EXPERT_ICON, R.drawable.ic_expert_wrench);
        float distanceKm = intent.getFloatExtra(IntentKeys.WS_EXPERT_DISTANCE, 0f);
        int position = intent.getIntExtra(IntentKeys.WS_EXPERT_POSITION, 1);
        int total = intent.getIntExtra(IntentKeys.WS_EXPERT_TOTAL, 12);

        TextView tvRank = findViewById(R.id.tvRank);
        ImageView ivDetailIcon = findViewById(R.id.ivDetailIcon);
        TextView tvDetailNom = findViewById(R.id.tvDetailNom);
        TextView tvDetailSpecialite = findViewById(R.id.tvDetailSpecialite);
        TextView tvDetailTarif = findViewById(R.id.tvDetailTarif);
        TextView tvDetailDistance = findViewById(R.id.tvDetailDistance);
        TextView tvDetailTelephone = findViewById(R.id.tvDetailTelephone);
        TextView tvDetailEmail = findViewById(R.id.tvDetailEmail);
        TextView tvDetailDispo = findViewById(R.id.tvDetailDispo);
        TextView tvDetailGps = findViewById(R.id.tvDetailGps);

        Button btnCall = findViewById(R.id.btnCall);
        Button btnLocate = findViewById(R.id.btnLocate);
        Button btnQuote = findViewById(R.id.btnQuote);

        tvRank.setText("Intervenant n°" + position + " sur " + total);
        ivDetailIcon.setImageResource(iconRes);
        tvDetailNom.setText(nom);
        tvDetailSpecialite.setText(specialite);
        tvDetailTarif.setText(((int) tarif) + " DT/h");
        tvDetailDistance.setText(String.format(Locale.FRANCE, "%.1f km", distanceKm));
        tvDetailTelephone.setText(telephone);
        tvDetailEmail.setText(email);
        tvDetailDispo.setText(dispo ? "Disponible" : "Indisponible");
        tvDetailDispo.setTextColor(dispo ? Color.parseColor("#2E7D32") : Color.parseColor("#FFFF5252"));
        tvDetailGps.setText(lat + ", " + lng);

        final String finalTelephone = telephone;
        final String finalNom = nom;
        final String finalSpecialite = specialite;
        final String finalEmail = email;

        btnCall.setOnClickListener(v -> {
            Intent callIntent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + finalTelephone));
            if (callIntent.resolveActivity(getPackageManager()) != null) {
                startActivity(callIntent);
            } else {
                Toast.makeText(DetailActivity.this, "Impossible d'ouvrir le composeur téléphonique", Toast.LENGTH_LONG).show();
            }
        });

        btnLocate.setOnClickListener(v -> {
            Uri geoUri = Uri.parse("geo:" + lat + "," + lng + "?q=" + lat + "," + lng + "(" + Uri.encode(finalNom) + ")");
            Intent mapIntent = new Intent(Intent.ACTION_VIEW, geoUri);
            if (mapIntent.resolveActivity(getPackageManager()) != null) {
                startActivity(mapIntent);
            } else {
                Toast.makeText(DetailActivity.this, "Aucune application de cartographie disponible", Toast.LENGTH_LONG).show();
            }
        });

        btnQuote.setOnClickListener(v -> {
            String subject = "Demande de devis - Urgence " + finalSpecialite;
            String body = "Bonjour " + finalNom + ",\n\nJ'ai besoin de vos services en tant que " + finalSpecialite + " pour une intervention urgente.\nMerci de me contacter.\n\nCordialement,\nWafa Sghairi";
            Uri emailUri = Uri.parse("mailto:" + Uri.encode(finalEmail) + "?subject=" + Uri.encode(subject) + "&body=" + Uri.encode(body));
            Intent emailIntent = new Intent(Intent.ACTION_SENDTO, emailUri);

            if (emailIntent.resolveActivity(getPackageManager()) != null) {
                startActivity(emailIntent);
            } else {
                Toast.makeText(DetailActivity.this, "Aucune application de messagerie disponible", Toast.LENGTH_LONG).show();
            }
        });
    }

    private int intExtraOrFallback(Intent intent, String key, int fallback) {
        int value = intent.getIntExtra(key, fallback);
        return value == 0 ? fallback : value;
    }
}
