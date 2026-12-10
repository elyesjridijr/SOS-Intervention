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
import androidx.core.content.ContextCompat;

import java.util.List;
import java.util.Locale;

/**
 * Adaptateur personnalisé basatif sur {@link ArrayAdapter} pour afficher la liste des experts.
 */
public class ExpertAdapter extends ArrayAdapter<Expert> {

    private final LayoutInflater inflater;

    /**
     * Constructeur de l'adaptateur d'experts.
     *
     * @param context Le contexte de l'application.
     * @param experts La liste d'experts à afficher.
     */
    public ExpertAdapter(@NonNull Context context, @NonNull List<Expert> experts) {
        super(context, 0, experts);
        inflater = LayoutInflater.from(context);
    }

    /**
     * Conteneur de vues réutilisable (pattern ViewHolder).
     */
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
        View view = convertView;

        if (view == null) {
            view = inflater.inflate(R.layout.item_expert, parent, false);
            h = new ViewHolder();
            h.imgIcone = view.findViewById(R.id.imgIcone);
            h.tvNom = view.findViewById(R.id.tvNom);
            h.tvSpecialite = view.findViewById(R.id.tvSpecialite);
            h.tvTarif = view.findViewById(R.id.tvTarif);
            h.pastille = view.findViewById(R.id.pastille);
            h.couleurTarifParDefaut = h.tvTarif.getCurrentTextColor();
            view.setTag(h);
        } else {
            h = (ViewHolder) view.getTag();
        }

        Expert e = getItem(position);
        if (e == null) return view;

        h.imgIcone.setImageResource(e.getIconeResId());
        h.tvNom.setText(e.getNom());
        h.tvSpecialite.setText(e.getSpecialite());
        h.tvTarif.setText(String.format(Locale.FRANCE, getContext().getString(R.string.tarif_format), e.getTarifHoraire()));

        h.pastille.setBackgroundResource(e.isEstDisponible()
                ? R.drawable.pastille_verte : R.drawable.pastille_rouge);

        if (!e.isEstDisponible() && e.getTarifHoraire() > 50) {
            view.setBackgroundColor(ContextCompat.getColor(getContext(), R.color.indisponible_bg));
            h.tvTarif.setTextColor(ContextCompat.getColor(getContext(), R.color.tarif_indisponible));
            h.tvTarif.setPaintFlags(h.tvTarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        } else {
            view.setBackgroundColor(Color.TRANSPARENT);
            h.tvTarif.setTextColor(h.couleurTarifParDefaut);
            h.tvTarif.setPaintFlags(h.tvTarif.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG);
        }

        return view;
    }
}
