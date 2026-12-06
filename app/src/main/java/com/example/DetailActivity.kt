package com.example

import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

// Activite 2: Fiche d-intervention mta3 l-expert elli khtarna
class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        // Na9raw les extras elli jaw mel Intent b cles WS_
        val nom = intent.getStringExtra(IntentKeys.WS_EXPERT_NOM) ?: "Inconnu"
        val specialite = intent.getStringExtra(IntentKeys.WS_EXPERT_SPECIALITE) ?: ""
        val tarif = intent.getDoubleExtra(IntentKeys.WS_EXPERT_TARIF, 0.0)
        val telephone = intent.getStringExtra(IntentKeys.WS_EXPERT_TELEPHONE) ?: ""
        val email = intent.getStringExtra(IntentKeys.WS_EXPERT_EMAIL) ?: ""
        val lat = intent.getDoubleExtra(IntentKeys.WS_EXPERT_LAT, 0.0)
        val lng = intent.getDoubleExtra(IntentKeys.WS_EXPERT_LNG, 0.0)
        val dispo = intent.getBooleanExtra(IntentKeys.WS_EXPERT_DISPO, true)
        val iconRes = intExtraOrFallback(intent, IntentKeys.WS_EXPERT_ICON, R.drawable.ic_expert_wrench)
        val distanceKm = intent.getFloatExtra(IntentKeys.WS_EXPERT_DISTANCE, 0f)
        val position = intent.getIntExtra(IntentKeys.WS_EXPERT_POSITION, 1)
        val total = intent.getIntExtra(IntentKeys.WS_EXPERT_TOTAL, 12)

        val tvRank = findViewById<TextView>(R.id.tvRank)
        val ivDetailIcon = findViewById<ImageView>(R.id.ivDetailIcon)
        val tvDetailNom = findViewById<TextView>(R.id.tvDetailNom)
        val tvDetailSpecialite = findViewById<TextView>(R.id.tvDetailSpecialite)
        val tvDetailTarif = findViewById<TextView>(R.id.tvDetailTarif)
        val tvDetailDistance = findViewById<TextView>(R.id.tvDetailDistance)
        val tvDetailTelephone = findViewById<TextView>(R.id.tvDetailTelephone)
        val tvDetailEmail = findViewById<TextView>(R.id.tvDetailEmail)
        val tvDetailDispo = findViewById<TextView>(R.id.tvDetailDispo)
        val tvDetailGps = findViewById<TextView>(R.id.tvDetailGps)

        val btnCall = findViewById<Button>(R.id.btnCall)
        val btnLocate = findViewById<Button>(R.id.btnLocate)
        val btnQuote = findViewById<Button>(R.id.btnQuote)

        // N3amrou l-profil l-kamel bima fih rang w distance
        tvRank.text = "Intervenant n°$position sur $total"
        ivDetailIcon.setImageResource(iconRes)
        tvDetailNom.text = nom
        tvDetailSpecialite.text = specialite
        tvDetailTarif.text = "${tarif.toInt()} DT/h"
        tvDetailDistance.text = String.format(Locale.FRANCE, "%.1f km", distanceKm)
        tvDetailTelephone.text = telephone
        tvDetailEmail.text = email
        tvDetailDispo.text = if (dispo) "Disponible" else "Indisponible"
        tvDetailDispo.setTextColor(
            if (dispo) Color.parseColor("#2E7D32") else Color.parseColor("#FFFF5252")
        )
        tvDetailGps.text = "$lat, $lng"

        // Action 1: Appeler (Intent implicite ACTION_DIAL b verification resolveActivity)
        btnCall.setOnClickListener {
            val callIntent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$telephone"))
            if (callIntent.resolveActivity(packageManager) != null) {
                startActivity(callIntent)
            } else {
                Toast.makeText(this, "Impossible d'ouvrir le composeur téléphonique", Toast.LENGTH_LONG).show()
            }
        }

        // Action 2: Localiser (Intent implicite ACTION_VIEW geo b verification resolveActivity)
        btnLocate.setOnClickListener {
            val geoUri = Uri.parse("geo:$lat,$lng?q=$lat,$lng(${Uri.encode(nom)})")
            val mapIntent = Intent(Intent.ACTION_VIEW, geoUri)
            if (mapIntent.resolveActivity(packageManager) != null) {
                startActivity(mapIntent)
            } else {
                Toast.makeText(this, "Aucune application de cartographie disponible", Toast.LENGTH_LONG).show()
            }
        }

        // Action 3: Demander un devis (Intent implicite ACTION_SENDTO b signature Wafa Sghairi)
        btnQuote.setOnClickListener {
            val subject = "Demande de devis - Urgence $specialite"
            val body = "Bonjour $nom,\n\nJ'ai besoin de vos services en tant que $specialite pour une intervention urgente.\nMerci de me contacter.\n\nCordialement,\nWafa Sghairi"
            val emailUri = Uri.parse(
                "mailto:${Uri.encode(email)}?subject=${Uri.encode(subject)}&body=${Uri.encode(body)}"
            )
            val emailIntent = Intent(Intent.ACTION_SENDTO, emailUri)

            if (emailIntent.resolveActivity(packageManager) != null) {
                startActivity(emailIntent)
            } else {
                Toast.makeText(this, "Aucune application de messagerie disponible", Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun intExtraOrFallback(intent: Intent, key: String, fallback: Int): Int {
        val value = intent.getIntExtra(key, fallback)
        return if (value == 0) fallback else value
    }
}
