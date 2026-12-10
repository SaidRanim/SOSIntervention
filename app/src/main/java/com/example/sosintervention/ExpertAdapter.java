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

import java.util.ArrayList;
public class ExpertAdapter extends ArrayAdapter<Expert> {
    // 1. Constructeur
    public ExpertAdapter(Context context, ArrayList<Expert> experts) {
        super(context, 0, experts);
    }
    public void mettreAJourListe(ArrayList<Expert> nouvelleListe) {
        clear();
        addAll(nouvelleListe);
        notifyDataSetChanged();
    }
    // Affichage de chaque expert
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_expert, parent, false);
        }
        Expert expert = getItem(position);
        ImageView imgExpert = convertView.findViewById(R.id.imgExpert);
        TextView txtNom = convertView.findViewById(R.id.txtNom);
        TextView txtSpecialite = convertView.findViewById(R.id.txtSpecialite);
        TextView txtTarif = convertView.findViewById(R.id.txtTarif);
        TextView txtDisponibilite = convertView.findViewById(R.id.txtDisponibilite);
        txtNom.setText(expert.getNom());
        txtSpecialite.setText(expert.getSpecialite());
        txtTarif.setText(expert.getTarifHoraire() + " DT / heure");
        imgExpert.setImageResource(expert.getIconeResId());
        if (expert.isEstDisponible()) {
            txtDisponibilite.setText("● Disponible");
            txtDisponibilite.setTextColor(Color.GREEN);
        } else {
            txtDisponibilite.setText("● Indisponible");
            txtDisponibilite.setTextColor(Color.RED);
        }
        convertView.setBackgroundColor(Color.TRANSPARENT);

        txtTarif.setTextColor(Color.BLACK);
        txtTarif.setPaintFlags(
                txtTarif.getPaintFlags() &
                        (~Paint.STRIKE_THRU_TEXT_FLAG)
        );
        if (!expert.isEstDisponible()
                && expert.getTarifHoraire() > 50) {
            convertView.setBackgroundColor(
                    Color.parseColor("#E0E0E0")
            );
            txtTarif.setTextColor(Color.RED);

            txtTarif.setPaintFlags(
                    txtTarif.getPaintFlags() |
                            Paint.STRIKE_THRU_TEXT_FLAG
            );
        }
        return convertView;
    }

}
