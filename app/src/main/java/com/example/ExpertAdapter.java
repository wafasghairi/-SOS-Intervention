package com.example;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.List;
import java.util.Locale;

// Adaptateur mta3 ListView elli yoreth men ArrayAdapter<Expert> (bla reinstanciation)
public class ExpertAdapter extends ArrayAdapter<Expert> {

    public ExpertAdapter(Context context, List<Expert> experts) {
        super(context, R.layout.item_expert, experts);
    }

    // Nbaddlou l-contenu mta3 l-adaptateur l-mawjoud (clear + addAll + notifyDataSetChanged)
    public void updateList(List<Expert> newExperts) {
        clear();
        addAll(newExperts);
        notifyDataSetChanged();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        // Nista3mlou convertView ken mawjoud bech nerb7ou memoire (recyclage des vues)
        View view = convertView;
        if (view == null) {
            view = LayoutInflater.from(getContext()).inflate(R.layout.item_expert, parent, false);
        }

        Expert expert = getItem(position);
        if (expert == null) return view;

        View layoutRoot = view.findViewById(R.id.layoutRoot);
        ImageView ivIcon = view.findViewById(R.id.ivIcon);
        View viewAvailability = view.findViewById(R.id.viewAvailability);
        TextView tvNom = view.findViewById(R.id.tvNom);
        TextView tvSpecialite = view.findViewById(R.id.tvSpecialite);
        TextView tvDistance = view.findViewById(R.id.tvDistance);
        TextView tvTarif = view.findViewById(R.id.tvTarif);

        // N3amrou ma3loumat l-expert w l-masafa b 1 chiffre ba3d l-fasila
        tvNom.setText(expert.getNom());
        tvSpecialite.setText(expert.getSpecialite());
        tvDistance.setText(String.format(Locale.FRANCE, "%.1f km", expert.getDistanceKm()));
        tvTarif.setText(String.format(Locale.FRANCE, "%d DT/h", (int) expert.getTarifHoraire()));
        ivIcon.setImageResource(expert.getIconeResId());

        // Pastille khadhra ken disponible, 7amra ken indisponible
        viewAvailability.setBackgroundResource(R.drawable.bg_availability_dot);
        int dotTint = expert.isEstDisponible() ? Color.parseColor("#2E7D32") : Color.parseColor("#FF5252");
        if (viewAvailability.getBackground() != null) {
            viewAvailability.getBackground().mutate().setTint(dotTint);
        }

        // N7adhrou khalfiya mdawwra (rounded card) w nbadlou l-alwan 7asab l-9a3da
        float density = getContext().getResources().getDisplayMetrics().density;
        GradientDrawable cardDrawable = new GradientDrawable();
        cardDrawable.setCornerRadius(14f * density);
        cardDrawable.setStroke((int) (1f * density), Color.parseColor("#2E2E2E"));

        // 9a3da mta3 getView(): ken indisponible W tarif > 50 DT -> fond gris + tarif a7mar mechtob
        if (!expert.isEstDisponible() && expert.getTarifHoraire() > 50.0) {
            cardDrawable.setColor(Color.parseColor("#3A3A3A"));
            layoutRoot.setBackground(cardDrawable);
            tvNom.setTextColor(Color.parseColor("#FFE0E0E0"));
            tvSpecialite.setTextColor(Color.parseColor("#FFB0B0B0"));
            tvDistance.setTextColor(Color.parseColor("#FFFFD600"));
            tvTarif.setTextColor(Color.parseColor("#FFFF5252"));
            tvTarif.setPaintFlags(tvTarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        } else {
            // Nrejj3ou kol chay l-style l-asli 3la 5ater recyclage mta3 ListView
            cardDrawable.setColor(Color.parseColor("#1E1E1E"));
            layoutRoot.setBackground(cardDrawable);
            tvNom.setTextColor(Color.parseColor("#FFFFFFFF"));
            tvSpecialite.setTextColor(Color.parseColor("#FFFF9E40"));
            tvDistance.setTextColor(Color.parseColor("#FFFFD600"));
            tvTarif.setTextColor(Color.parseColor("#FFFFFFFF"));
            tvTarif.setPaintFlags(tvTarif.getPaintFlags() & (~Paint.STRIKE_THRU_TEXT_FLAG));
        }

        return view;
    }
}
