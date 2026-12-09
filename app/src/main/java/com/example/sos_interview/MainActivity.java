package com.example.sos_interview;

import android.content.Intent;
import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ArrayList<Expert> tousLesExperts;
    private ExpertAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        CheckBox cbDisponibles = findViewById(R.id.cbDisponibles);
        ListView listView = findViewById(R.id.listExperts);
        TextView tvVide = findViewById(R.id.tvVide);

        tousLesExperts = chargerExperts();

        adapter = new ExpertAdapter(this, new ArrayList<>(tousLesExperts));
        listView.setAdapter(adapter);
        listView.setEmptyView(tvVide);

        cbDisponibles.setOnCheckedChangeListener((buttonView, isChecked) -> appliquerFiltre(isChecked));
        if (cbDisponibles.isChecked()) {
            appliquerFiltre(true);
        }

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Expert e = adapter.getItem(position);
            if (e == null) return;

            Intent intent = new Intent(MainActivity.this, DetailActivity.class);
            intent.putExtra(Constantes.KEY_NOM, e.getNom());
            intent.putExtra(Constantes.KEY_SPECIALITE, e.getSpecialite());
            intent.putExtra(Constantes.KEY_TARIF, e.getTarifHoraire());
            intent.putExtra(Constantes.KEY_TELEPHONE, e.getTelephone());
            intent.putExtra(Constantes.KEY_EMAIL, e.getEmail());
            intent.putExtra(Constantes.KEY_LATITUDE, e.getLatitude());
            intent.putExtra(Constantes.KEY_LONGITUDE, e.getLongitude());
            intent.putExtra(Constantes.KEY_DISPO, e.isEstDisponible());
            intent.putExtra(Constantes.KEY_ICONE, e.getIconeResId());
            intent.putExtra(Constantes.KEY_POSITION, position);
            intent.putExtra(Constantes.KEY_TOTAL, adapter.getCount());
            startActivity(intent);
        });
    }

    private void appliquerFiltre(boolean seulementDisponibles) {
        ArrayList<Expert> resultat = new ArrayList<>();
        if (tousLesExperts != null) {
            for (Expert e : tousLesExperts) {
                if (!seulementDisponibles || e.isEstDisponible()) {
                    resultat.add(e);
                }
            }
        }
        if (adapter != null) {
            adapter.clear();
            adapter.addAll(resultat);
            adapter.notifyDataSetChanged();
        }
    }

    private ArrayList<Expert> chargerExperts() {
        ArrayList<Expert> l = new ArrayList<>();
        l.add(new Expert("Mohamed Ben Salah", "Plombier", 40, "+21620123456", "m.bensalah@sos-intervention.tn", 36.8065, 10.1815, true, R.drawable.ic_plombier));
        l.add(new Expert("Sami Trabelsi", "Serrurier", 65, "+21621234567", "s.trabelsi@sos-intervention.tn", 36.8782, 10.3247, false, R.drawable.ic_serrurier));
        l.add(new Expert("Karim Jlassi", "Électricien", 55, "+21622345678", "k.jlassi@sos-intervention.tn", 35.8256, 10.6084, true, R.drawable.ic_electricien));
        l.add(new Expert("Anis Gharbi", "Réparateur de machine à café", 35, "+21623456789", "a.gharbi@sos-intervention.tn", 34.7406, 10.7603, false, R.drawable.ic_cafe));
        l.add(new Expert("Walid Mansouri", "Réparateur Telecom", 45, "+21624567890", "w.mansouri@sos-intervention.tn", 36.4513, 10.7357, true, R.drawable.ic_telecom));
        l.add(new Expert("Rim Haddad", "Technicien climatisation", 70, "+21625678901", "r.haddad@sos-intervention.tn", 37.2744, 9.8739, false, R.drawable.ic_clim));
        l.add(new Expert("Fares Chaabane", "Plombier", 52, "+21626789012", "f.chaabane@sos-intervention.tn", 36.8665, 10.1647, false, R.drawable.ic_plombier));
        l.add(new Expert("Hichem Bouzid", "Serrurier", 30, "+21627890123", "h.bouzid@sos-intervention.tn", 35.7643, 10.8113, true, R.drawable.ic_serrurier));
        l.add(new Expert("Nour Ayari", "Électricien", 80, "+21628901234", "n.ayari@sos-intervention.tn", 33.8815, 10.0982, false, R.drawable.ic_electricien));
        l.add(new Expert("Slim Dridi", "Réparateur électroménager", 48, "+21629012345", "s.dridi@sos-intervention.tn", 35.6781, 10.0963, true, R.drawable.ic_outils));
        l.add(new Expert("Yassine Khemiri", "Réparateur Telecom", 60, "+21650123456", "y.khemiri@sos-intervention.tn", 36.7531, 10.2189, true, R.drawable.ic_telecom));
        l.add(new Expert("Ines Mejri", "Réparateur de machine à café", 42, "+21651234567", "i.mejri@sos-intervention.tn", 35.5047, 11.0622, true, R.drawable.ic_cafe));
        l.add(new Expert("Mehdi Zouari", "Technicien climatisation", 50, "+21652345678", "m.zouari@sos-intervention.tn", 36.8065, 10.1815, false, R.drawable.ic_clim));
        l.add(new Expert("Hatem Sassi", "Menuisier / Vitrier", 58, "+21653456789", "h.sassi@sos-intervention.tn", 34.7406, 10.7603, false, R.drawable.ic_outils));
        return l;
    }
}
