package com.example.sos_interview;

import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class DetailActivity extends AppCompatActivity {

    // مفاتيح putExtra كلها تبدا بالحروف الاولى متاعي
    public static final String KEY_NOM = "TM_EXPERT_NOM";
    public static final String KEY_SPECIALITE = "TM_EXPERT_SPECIALITE";
    public static final String KEY_TARIF = "TM_EXPERT_TARIF";
    public static final String KEY_TEL = "TM_EXPERT_TEL";
    public static final String KEY_EMAIL = "TM_EXPERT_EMAIL";
    public static final String KEY_LAT = "TM_EXPERT_LAT";
    public static final String KEY_LNG = "TM_EXPERT_LNG";
    public static final String KEY_DISPO = "TM_EXPERT_DISPO";
    public static final String KEY_ICONE = "TM_EXPERT_ICONE";
    public static final String KEY_POSITION = "TM_EXPERT_POSITION";
    public static final String KEY_TOTAL = "TM_EXPERT_TOTAL";

    // الامضاء في آخر الميساج
    private static final String SIGNATURE = "Tasnim Makni";

    private String nom, specialite, tel, email;
    private double lat, lng;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // نجيبو المعلومات اللي بعثتها MainActivity
        Intent in = getIntent();
        nom = in.getStringExtra(KEY_NOM);
        specialite = in.getStringExtra(KEY_SPECIALITE);
        double tarif = in.getDoubleExtra(KEY_TARIF, 0);
        tel = in.getStringExtra(KEY_TEL);
        email = in.getStringExtra(KEY_EMAIL);
        lat = in.getDoubleExtra(KEY_LAT, 0);
        lng = in.getDoubleExtra(KEY_LNG, 0);
        boolean dispo = in.getBooleanExtra(KEY_DISPO, false);
        int icone = in.getIntExtra(KEY_ICONE, 0);
        int position = in.getIntExtra(KEY_POSITION, 0);
        int total = in.getIntExtra(KEY_TOTAL, 0);

        // نعرضو المعلومات
        ((TextView) findViewById(R.id.tvRang)).setText("Intervenant n°" + position + " sur " + total);
        ((ImageView) findViewById(R.id.imgIconeDetail)).setImageResource(icone);
        ((TextView) findViewById(R.id.tvNomDetail)).setText(nom);
        ((TextView) findViewById(R.id.tvSpecialiteDetail)).setText(specialite);
        ((TextView) findViewById(R.id.tvTarifDetail)).setText(String.format(Locale.US, "Tarif : %.0f DT/h", tarif));
        ((TextView) findViewById(R.id.tvTelDetail)).setText("Téléphone : " + tel);
        ((TextView) findViewById(R.id.tvEmailDetail)).setText("Email : " + email);
        ((TextView) findViewById(R.id.tvGpsDetail)).setText("GPS : " + lat + ", " + lng);

        // حالة التوفر
        View pastille = findViewById(R.id.pastilleDetail);
        TextView tvDispo = findViewById(R.id.tvDispoDetail);
        if (dispo) {
            pastille.setBackgroundResource(R.drawable.pastille_verte);
            tvDispo.setText("Disponible");
            tvDispo.setTextColor(Color.parseColor("#2E7D32"));
        } else {
            pastille.setBackgroundResource(R.drawable.pastille_rouge);
            tvDispo.setText("Indisponible");
            tvDispo.setTextColor(Color.RED);
        }

        Button btnAppeler = findViewById(R.id.btnAppeler);
        Button btnLocaliser = findViewById(R.id.btnLocaliser);
        Button btnDevis = findViewById(R.id.btnDevis);

        // زر الاتصال
        btnAppeler.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + tel));
            lancerIntent(intent);
        });

        // زر الموقع يحل الخريطة
        btnLocaliser.setOnClickListener(v -> {
            Uri geo = Uri.parse("geo:" + lat + "," + lng + "?q=" + lat + "," + lng + "(" + Uri.encode(nom) + ")");
            Intent intent = new Intent(Intent.ACTION_VIEW, geo);
            lancerIntent(intent);
        });

        // زر طلب الدوفي يحل الايميل و الميساج جاهز
        btnDevis.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_SENDTO);
            intent.setData(Uri.parse("mailto:" + email));
            intent.putExtra(Intent.EXTRA_SUBJECT, "Demande de devis - " + specialite);
            intent.putExtra(Intent.EXTRA_TEXT,
                    "Bonjour " + nom + ",\n\n"
                            + "Je souhaiterais obtenir un devis pour une intervention en tant que "
                            + specialite + ".\n\n"
                            + "Cordialement,\n" + SIGNATURE);
            lancerIntent(intent);
        });
    }

    // نتأكدو اللي فما تطبيق يخدم قبل startActivity، كان لا نظهرو Toast
    private void lancerIntent(Intent intent) {
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            Toast.makeText(this, "Aucune application disponible pour réaliser cette action", Toast.LENGTH_LONG).show();
        }
    }
}