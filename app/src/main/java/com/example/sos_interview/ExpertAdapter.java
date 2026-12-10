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

import java.util.ArrayList;
import java.util.Locale;

// الادابتور متاع القائمة، يورث من ArrayAdapter
public class ExpertAdapter extends ArrayAdapter<Expert> {

    public ExpertAdapter(Context context, ArrayList<Expert> experts) {
        super(context, 0, experts);
    }

    // هذي الدالة تبني كل سطر في القائمة
    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        // اذا السطر مازال ما تعملش نعملوه
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_expert, parent, false);
        }

        Expert expert = getItem(position);

        ImageView imgIcone = convertView.findViewById(R.id.imgIcone);
        TextView tvNom = convertView.findViewById(R.id.tvNom);
        TextView tvSpecialite = convertView.findViewById(R.id.tvSpecialite);
        TextView tvTarif = convertView.findViewById(R.id.tvTarif);
        View pastille = convertView.findViewById(R.id.pastille);

        // نعمرو المعلومات
        imgIcone.setImageResource(expert.getIconeResId());
        tvNom.setText(expert.getNom());
        tvSpecialite.setText(expert.getSpecialite());
        tvTarif.setText(String.format(Locale.US, "%.0f DT/h", expert.getTarifHoraire()));

        // النقطة خضراء اذا متاح و حمراء اذا لا
        if (expert.isEstDisponible()) {
            pastille.setBackgroundResource(R.drawable.pastille_verte);
        } else {
            pastille.setBackgroundResource(R.drawable.pastille_rouge);
        }

        // نرجعو الستيل العادي اولا
        convertView.setBackgroundColor(Color.TRANSPARENT);
        tvTarif.setTextColor(Color.parseColor("#E65100"));
        tvTarif.setPaintFlags(tvTarif.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG);

        // اذا غير متاح و الثمن اكثر من 50 : خلفية رمادية و الثمن احمر مشطوب
        if (!expert.isEstDisponible() && expert.getTarifHoraire() > 50) {
            convertView.setBackgroundColor(Color.parseColor("#E0E0E0"));
            tvTarif.setTextColor(Color.RED);
            tvTarif.setPaintFlags(tvTarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        }

        return convertView;
    }
}