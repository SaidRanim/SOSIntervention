package com.example.sosintervention;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import java.util.ArrayList;import java.util.ArrayList;
import java.util.ArrayList;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.CheckBox;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import android.content.Intent;
public class MainActivity extends AppCompatActivity {
    private ArrayList<Expert> listeExperts;
    private ArrayList<Expert> listeAffichee;

    private ListView lvExperts;
    private CheckBox chkDisponibles;

    private ExpertAdapter adapter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        lvExperts = findViewById(R.id.lvExperts);
        chkDisponibles = findViewById(R.id.chkDisponibles);
        listeExperts = new ArrayList<>();

        listeExperts.add(new Expert("Ahmed Ben Ali", "Plombier",
                35, "20000001", "ahmed@example.com",
                36.451, 10.735, true, android.R.drawable.ic_menu_manage));
        listeExperts.add(new Expert("Sami Trabelsi", "Electricien",
                45, "20000002", "sami@example.com",
                36.453, 10.738, true, android.R.drawable.ic_menu_manage));
        listeExperts.add(new Expert("Mohamed Saidi", "Serrurier",
                55, "20000003", "mohamed@example.com",
                36.455, 10.740, false, android.R.drawable.ic_menu_manage));
        listeExperts.add(new Expert("Karim Mansour", "Informatique",
                60, "20000004", "karim@example.com",
                36.457, 10.742, false, android.R.drawable.ic_menu_manage));
        listeExperts.add(new Expert("Youssef Amri", "Telecom",
                40, "20000005", "youssef@example.com",
                36.459, 10.744, true, android.R.drawable.ic_menu_manage));

        listeExperts.add(new Expert("Walid Gharbi", "Plombier",
                30, "20000006", "walid@example.com",
                36.461, 10.746, false, android.R.drawable.ic_menu_manage));

        listeExperts.add(new Expert("Hatem Jaziri", "Electricien",
                65, "20000007", "hatem@example.com",
                36.463, 10.748, false, android.R.drawable.ic_menu_manage));

        listeExperts.add(new Expert("Nizar Ben Salem", "Serrurier",
                50, "20000008", "nizar@example.com",
                36.465, 10.750, true, android.R.drawable.ic_menu_manage));

        listeExperts.add(new Expert("Fares Khelifi", "Informatique",
                75, "20000009", "fares@example.com",
                36.467, 10.752, false, android.R.drawable.ic_menu_manage));

        listeExperts.add(new Expert("Amine Haddad", "Telecom",
                45, "20000010", "amine@example.com",
                36.469, 10.754, true, android.R.drawable.ic_menu_manage));

        listeExperts.add(new Expert("Bilel Nasri", "Electromenager",
                55, "20000011", "bilel@example.com",
                36.471, 10.756, true, android.R.drawable.ic_menu_manage));

        listeExperts.add(new Expert("Omar Ben Amor", "Plombier",
                70, "20000012", "omar@example.com",
                36.473, 10.758, false, android.R.drawable.ic_menu_manage));
        listeAffichee = new ArrayList<>(listeExperts);
        adapter = new ExpertAdapter(this, listeAffichee);
        lvExperts.setAdapter(adapter);
        chkDisponibles.setOnCheckedChangeListener((buttonView, isChecked) -> {
            lvExperts.setOnItemClickListener((parent, view, position, id) -> {

                Expert expert = adapter.getItem(position);

                Intent intent = new Intent(MainActivity.this, DetailActivity.class);

                intent.putExtra("SR_NOM", expert.getNom());
                intent.putExtra("SR_SPECIALITE", expert.getSpecialite());
                intent.putExtra("SR_TARIF", expert.getTarifHoraire());
                intent.putExtra("SR_TELEPHONE", expert.getTelephone());
                intent.putExtra("SR_EMAIL", expert.getEmail());
                intent.putExtra("SR_DISPONIBLE", expert.isEstDisponible());
                intent.putExtra("SR_ICONE", expert.getIconeResId());

                intent.putExtra("SR_POSITION", position);
                intent.putExtra("SR_TOTAL", adapter.getCount());

                // les coordonnées GPS
                intent.putExtra("SR_LATITUDE", expert.getLatitude());
                intent.putExtra("SR_LONGITUDE", expert.getLongitude());

                startActivity(intent);
            });

            listeAffichee.clear();

            for (Expert expert : listeExperts) {

                if (!isChecked || expert.isEstDisponible()) {
                    listeAffichee.add(expert);
                }
            }

            adapter.notifyDataSetChanged();
        });



    }
}