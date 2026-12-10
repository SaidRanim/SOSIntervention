package com.example.sosintervention;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;


public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_detail);
        // on recupere les composants

        ImageView imgDetail = findViewById(R.id.imgDetail);
        TextView txtNom = findViewById(R.id.txtNomDetail);
        TextView txtSpecialite = findViewById(R.id.txtSpecialiteDetail);
        TextView txtTarif = findViewById(R.id.txtTarifDetail);
        TextView txtTelephone = findViewById(R.id.txtTelephoneDetail);
        TextView txtEmail = findViewById(R.id.txtEmailDetail);
        TextView txtDisponibilite = findViewById(R.id.txtDisponibiliteDetail);
        TextView txtPosition = findViewById(R.id.txtPositionDetail);

        // on recupere les trois boutons

        Button btnAppeler = findViewById(R.id.btnAppeler);
        Button btnLocaliser = findViewById(R.id.btnLocaliser);
        Button btnDevis = findViewById(R.id.btnDevis);

        // bouton Appeler
        btnAppeler.setOnClickListener(v -> {

            String telephone = getIntent().getStringExtra("SR_TELEPHONE");

            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:" + telephone));

            if (intent.resolveActivity(getPackageManager()) != null) {
                startActivity(intent);
            } else {
                Toast.makeText(this, "Aucune application disponible",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // bouton Devis

        btnDevis.setOnClickListener(v -> {

            String email = getIntent().getStringExtra("SR_EMAIL");
            String nom = getIntent().getStringExtra("SR_NOM");
            String specialite = getIntent().getStringExtra("SR_SPECIALITE");

            Intent intent = new Intent(Intent.ACTION_SENDTO);

            intent.setData(Uri.parse("mailto:" + Uri.encode(email)));

            intent.putExtra(Intent.EXTRA_SUBJECT, "Demande de devis");

            intent.putExtra(Intent.EXTRA_TEXT,
                    "Bonjour,\n\nJe souhaite obtenir un devis pour une intervention.\n"
                            + "Expert : " + nom + "\n"
                            + "Specialite : " + specialite + "\n\n"
                            + "Cordialement,\nSaid Ranim");

            if (intent.resolveActivity(getPackageManager()) != null) {
                startActivity(intent);
            } else {
                Toast.makeText(this, "Aucune application email disponible",
                        Toast.LENGTH_SHORT).show();
            }
        });
        // bouton Localiser
        btnLocaliser.setOnClickListener(v -> {

            double latitude = getIntent().getDoubleExtra("SR_LATITUDE", 0);
            double longitude = getIntent().getDoubleExtra("SR_LONGITUDE", 0);

            Uri uri = Uri.parse("geo:" + latitude + "," + longitude);

            Intent intent = new Intent(Intent.ACTION_VIEW, uri);

            if (intent.resolveActivity(getPackageManager()) != null) {
                startActivity(intent);
            } else {
                Toast.makeText(this, "Aucune application de carte disponible",
                        Toast.LENGTH_SHORT).show();
            }
        });
        // on recupere les donnees envoyees
        String nom = getIntent().getStringExtra("SR_NOM");
        String specialite = getIntent().getStringExtra("SR_SPECIALITE");
        double tarif = getIntent().getDoubleExtra("SR_TARIF", 0);
        String telephone = getIntent().getStringExtra("SR_TELEPHONE");
        String email = getIntent().getStringExtra("SR_EMAIL");
        boolean disponible = getIntent().getBooleanExtra("SR_DISPONIBLE", false);
        int icone = getIntent().getIntExtra("SR_ICONE", 0);
        int position = getIntent().getIntExtra("SR_POSITION", 0);
        int total = getIntent().getIntExtra("SR_TOTAL", 0);

        // Affichage des donnees

        txtNom.setText(nom);
        txtSpecialite.setText("Specialite : " + specialite);
        txtTarif.setText("Tarif horaire : " + tarif + " DT");
        txtTelephone.setText("Telephone : " + telephone);
        txtEmail.setText("Email : " + email);

        if (disponible) {
            txtDisponibilite.setText("Disponible");
        } else {
            txtDisponibilite.setText("Indisponible");
        }

        if (icone != 0) {
            imgDetail.setImageResource(icone);
        }

        txtPosition.setText("Intervenant n°" + (position + 1)
                + " sur " + total);
    }
}
