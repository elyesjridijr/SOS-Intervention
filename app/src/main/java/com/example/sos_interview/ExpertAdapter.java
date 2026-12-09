package com.example.sos_interview;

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
import java.util.Locale;

public class ExpertAdapter extends ArrayAdapter<Expert> {

    private final LayoutInflater inflater;

    public ExpertAdapter(@NonNull Context context, @NonNull List<Expert> experts) {
        super(context, 0, experts);
        inflater = LayoutInflater.from(context);
    }

    private static class ViewHolder {
        ImageView imgIcone;
        TextView tvNom;
        TextView tvSpecialite;
        TextView tvTarif;
        View pastille;
        int couleurTarifParDefaut;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        ViewHolder h;

        if (convertView == null) {
            convertView = inflater.inflate(R.layout.item_expert, parent, false);
            h = new ViewHolder();
            h.imgIcone = convertView.findViewById(R.id.imgIcone);
            h.tvNom = convertView.findViewById(R.id.tvNom);
            h.tvSpecialite = convertView.findViewById(R.id.tvSpecialite);
            h.tvTarif = convertView.findViewById(R.id.tvTarif);
            h.pastille = convertView.findViewById(R.id.pastille);
            h.couleurTarifParDefaut = h.tvTarif.getCurrentTextColor();
            convertView.setTag(h);
        } else {
            h = (ViewHolder) convertView.getTag();
        }

        Expert e = getItem(position);
        if (e == null) return convertView;

        h.imgIcone.setImageResource(e.getIconeResId());
        h.tvNom.setText(e.getNom());
        h.tvSpecialite.setText(e.getSpecialite());
        h.tvTarif.setText(String.format(Locale.FRANCE, "%.0f DT/h", e.getTarifHoraire()));

        h.pastille.setBackgroundResource(e.isEstDisponible()
                ? R.drawable.pastille_verte : R.drawable.pastille_rouge);

        if (!e.isEstDisponible() && e.getTarifHoraire() > 50) {
            convertView.setBackgroundColor(Color.parseColor("#E0E0E0"));
            h.tvTarif.setTextColor(Color.RED);
            h.tvTarif.setPaintFlags(h.tvTarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        } else {
            convertView.setBackgroundColor(Color.TRANSPARENT);
            h.tvTarif.setTextColor(h.couleurTarifParDefaut);
            h.tvTarif.setPaintFlags(h.tvTarif.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG);
        }

        return convertView;
    }
}
