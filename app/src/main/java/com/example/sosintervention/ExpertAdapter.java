package com.example.sosintervention;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

//  ArrayAdapter<Expert> heritage
public class ExpertAdapter extends ArrayAdapter<Expert> {


    public ExpertAdapter(@NonNull Context context, @NonNull List<Expert> experts) {
        super(context, 0, experts);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {


        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_expert, parent, false);
        }

        // njibou expert  ml liste
        Expert expert = getItem(position);

        // 3) norbtou les composants  layout
        ImageView imgIcone = convertView.findViewById(R.id.imgIcone);
        TextView tvNom = convertView.findViewById(R.id.tvNom);
        TextView tvSpecialite = convertView.findViewById(R.id.tvSpecialite);
        TextView tvTarif = convertView.findViewById(R.id.tvTarif);
        View viewDispo = convertView.findViewById(R.id.viewDispo);

        // 4) remplir les composants
        imgIcone.setImageResource(expert.getIconeResId());
        tvNom.setText(expert.getNom());
        tvSpecialite.setText(expert.getSpecialite());
        tvTarif.setText((int) expert.getTarifHoraire() + " DT/h");

        // 5) vert si dipsonible sinon indisponible
        if (expert.isEstDisponible()) {
            viewDispo.setBackgroundResource(R.drawable.pastille_verte);
        } else {
            viewDispo.setBackgroundResource(R.drawable.pastille_rouge);
        }

        // 6) condition indiponible w tarif sup 50
        if (!expert.isEstDisponible() && expert.getTarifHoraire() > 50) {

            convertView.setBackgroundColor(Color.LTGRAY);

            tvTarif.setTextColor(Color.RED);
            tvTarif.setPaintFlags(tvTarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        } else {

            convertView.setBackgroundColor(Color.TRANSPARENT);
            tvTarif.setTextColor(tvSpecialite.getTextColors());
            tvTarif.setPaintFlags(tvTarif.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG);
        }

        return convertView;
    }
}