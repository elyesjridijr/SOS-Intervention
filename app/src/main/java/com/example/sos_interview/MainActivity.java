package com.example.sos_interview;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    // القائمة الكاملة للخبراء
    private ArrayList<Expert> tousLesExperts = new ArrayList<>();
    private ExpertAdapter adapter;
    private CheckBox cbDisponibles;
    private TextView tvVide;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cbDisponibles = findViewById(R.id.cbDisponibles);
        ListView listExperts = findViewById(R.id.listExperts);
        tvVide = findViewById(R.id.tvVide);

        chargerExperts();

        // نعملو الادابتور مرة وحدة برك
        adapter = new ExpertAdapter(this, new ArrayList<Expert>());
        listExperts.setAdapter(adapter);
        appliquerFiltre();

        // كي نبدلو الفيلتر نحدثو نفس الادابتور
        cbDisponibles.setOnCheckedChangeListener((buttonView, isChecked) -> appliquerFiltre());

        // كي نضغطو على سطر نحلو DetailActivity و نبعثو المعلومات
        listExperts.setOnItemClickListener((parent, view, position, id) -> {
            Expert e = adapter.getItem(position);
            Intent intent = new Intent(MainActivity.this, DetailActivity.class);
            intent.putExtra(DetailActivity.KEY_NOM, e.getNom());
            intent.putExtra(DetailActivity.KEY_SPECIALITE, e.getSpecialite());
            intent.putExtra(DetailActivity.KEY_TARIF, e.getTarifHoraire());
            intent.putExtra(DetailActivity.KEY_TEL, e.getTelephone());
            intent.putExtra(DetailActivity.KEY_EMAIL, e.getEmail());
            intent.putExtra(DetailActivity.KEY_LAT, e.getLatitude());
            intent.putExtra(DetailActivity.KEY_LNG, e.getLongitude());
            intent.putExtra(DetailActivity.KEY_DISPO, e.isEstDisponible());
            intent.putExtra(DetailActivity.KEY_ICONE, e.getIconeResId());
            intent.putExtra(DetailActivity.KEY_POSITION, position + 1);
            intent.putExtra(DetailActivity.KEY_TOTAL, adapter.getCount());
            startActivity(intent);
        });
    }

    // تحديث القائمة حسب الفيلتر بدون ما نعملو ادابتور جديد
    private void appliquerFiltre() {
        adapter.clear();
        for (Expert e : tousLesExperts) {
            if (!cbDisponibles.isChecked() || e.isEstDisponible()) {
                adapter.add(e);
            }
        }
        adapter.notifyDataSetChanged();
        // اذا القائمة فارغة نظهرو الرسالة
        tvVide.setVisibility(adapter.isEmpty() ? View.VISIBLE : View.GONE);
    }

    // نعمرو 14 خبير في الميموار
    private void chargerExperts() {
        tousLesExperts.add(new Expert("Ahmed Ben Salah", "Plombier", 45, "+21698111222", "ahmed.plombier@mail.tn", 36.8065, 10.1815, true, R.drawable.ic_plombier));
        tousLesExperts.add(new Expert("Mohamed Trabelsi", "Serrurier", 60, "+21697222333", "m.trabelsi@mail.tn", 36.8190, 10.1658, false, R.drawable.ic_serrurier));
        tousLesExperts.add(new Expert("Sami Gharbi", "Électricien", 55, "+21696333444", "sami.elec@mail.tn", 36.7948, 10.1432, true, R.drawable.ic_electricien));
        tousLesExperts.add(new Expert("Karim Jlassi", "Réparateur machine à café", 40, "+21695444555", "karim.cafe@mail.tn", 36.8418, 10.2031, true, R.drawable.ic_cafe));
        tousLesExperts.add(new Expert("Walid Mejri", "Réparateur Telecom", 65, "+21694555666", "walid.telecom@mail.tn", 36.8530, 10.3080, false, R.drawable.ic_telecom));
        tousLesExperts.add(new Expert("Hichem Bouzid", "Climatisation", 70, "+21693666777", "hichem.clim@mail.tn", 36.7600, 10.2700, true, R.drawable.ic_clim));
        tousLesExperts.add(new Expert("Anis Chaabane", "Plombier", 35, "+21692777888", "anis.plomb@mail.tn", 36.8000, 10.1000, false, R.drawable.ic_plombier));
        tousLesExperts.add(new Expert("Fares Hammami", "Serrurier", 50, "+21691888999", "fares.serr@mail.tn", 36.8330, 10.2400, false, R.drawable.ic_serrurier));
        tousLesExperts.add(new Expert("Slim Dridi", "Électricien", 80, "+21690999000", "slim.elec@mail.tn", 36.7800, 10.1900, false, R.drawable.ic_electricien));
        tousLesExperts.add(new Expert("Nabil Kacem", "Outillage et dépannage", 30, "+21699000111", "nabil.outils@mail.tn", 36.8700, 10.1800, true, R.drawable.ic_outils));
        tousLesExperts.add(new Expert("Riadh Zouari", "Climatisation", 52, "+21698123456", "riadh.clim@mail.tn", 36.8100, 10.2200, false, R.drawable.ic_clim));
        tousLesExperts.add(new Expert("Bilel Mansouri", "Réparateur Telecom", 48, "+21697234567", "bilel.tel@mail.tn", 36.8250, 10.1500, true, R.drawable.ic_telecom));
        tousLesExperts.add(new Expert("Yassine Ayari", "Réparateur machine à café", 58, "+21696345678", "yassine.cafe@mail.tn", 36.8400, 10.1700, false, R.drawable.ic_cafe));
        tousLesExperts.add(new Expert("Mehdi Sassi", "Plombier", 42, "+21695456789", "mehdi.plomb@mail.tn", 36.7900, 10.2100, true, R.drawable.ic_plombier));
    }
}