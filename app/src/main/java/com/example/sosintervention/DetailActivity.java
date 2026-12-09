package com.example.sosintervention;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.content.Intent;
import android.net.Uri;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    // les cles mta3 putExtra, lazem yebdew bel initiales mte3ek bel majuscule
    public static final String KEY_NOM = "XX_EXPERT_NOM";
    public static final String KEY_SPECIALITE = "XX_EXPERT_SPECIALITE";
    public static final String KEY_TARIF = "XX_EXPERT_TARIF";
    public static final String KEY_TELEPHONE = "XX_EXPERT_TELEPHONE";
    public static final String KEY_EMAIL = "XX_EXPERT_EMAIL";
    public static final String KEY_LATITUDE = "XX_EXPERT_LATITUDE";
    public static final String KEY_LONGITUDE = "XX_EXPERT_LONGITUDE";
    public static final String KEY_DISPO = "XX_EXPERT_DISPO";
    public static final String KEY_ICONE = "XX_EXPERT_ICONE";
    public static final String KEY_POSITION = "XX_EXPERT_POSITION"; // rang fil liste
    public static final String KEY_TOTAL = "XX_EXPERT_TOTAL";       // 3adad el experts fil liste

    // les donnees mta3 el expert (nkhalliwhom attributs bech nesta3mlouhom fil boutons)
    private String nom, specialite, telephone, email;
    private double tarif, latitude, longitude;


    // methode moushtaraka: tchecki 9bal ma tlanci el Intent implicite
    private void lancerIntent(Intent intent) {
        // ken fama application compatible, nlanciw
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            // sinon Toast explicite lel utilisateur
            Toast.makeText(this,
                    "Impossible de realiser cette action: aucune application compatible n'est installee",
                    Toast.LENGTH_LONG).show();
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // njibou el Intent elli jebna men MainActivity
        // w nel9aw el donnees bel les memes cles
        nom = getIntent().getStringExtra(KEY_NOM);
        specialite = getIntent().getStringExtra(KEY_SPECIALITE);
        telephone = getIntent().getStringExtra(KEY_TELEPHONE);
        email = getIntent().getStringExtra(KEY_EMAIL);
        tarif = getIntent().getDoubleExtra(KEY_TARIF, 0);
        latitude = getIntent().getDoubleExtra(KEY_LATITUDE, 0);
        longitude = getIntent().getDoubleExtra(KEY_LONGITUDE, 0);
        boolean dispo = getIntent().getBooleanExtra(KEY_DISPO, false);
        int icone = getIntent().getIntExtra(KEY_ICONE, R.drawable.ic_expert);
        int position = getIntent().getIntExtra(KEY_POSITION, 0);
        int total = getIntent().getIntExtra(KEY_TOTAL, 0);

        // nrabtou el 3anaser mel layout
        ImageView imgIcone = findViewById(R.id.imgIconeDetail);
        TextView tvNom = findViewById(R.id.tvNomDetail);
        TextView tvSpecialite = findViewById(R.id.tvSpecialiteDetail);
        TextView tvTarif = findViewById(R.id.tvTarifDetail);
        TextView tvTelephone = findViewById(R.id.tvTelephoneDetail);
        TextView tvEmail = findViewById(R.id.tvEmailDetail);
        TextView tvDispo = findViewById(R.id.tvDispoDetail);
        TextView tvRang = findViewById(R.id.tvRangDetail);

        // na3mlou affichage mta3 el profil
        imgIcone.setImageResource(icone);
        tvNom.setText(nom);
        tvSpecialite.setText(specialite);
        tvTarif.setText((int) tarif + " DT/h");
        tvTelephone.setText("Tel : " + telephone);
        tvEmail.setText("Email : " + email);
        tvDispo.setText(dispo ? "Disponible" : "Indisponible");

        // rang fil liste: "Intervenant n°4 sur 12"
        tvRang.setText("Intervenant n°" + position + " sur " + total);


        // nrabtou les 3 boutons mel layout
        Button btnAppeler = findViewById(R.id.btnAppeler);
        Button btnLocaliser = findViewById(R.id.btnLocaliser);
        Button btnDevis = findViewById(R.id.btnDevis);

        // bouton 1: Appeler -> yefta7 el composeur bel numero mte3 el expert
        btnAppeler.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:" + telephone));
            lancerIntent(intent);
        });

        // bouton 2: Localiser -> yefta7 el map 3la les coordonnees GPS
        btnLocaliser.setOnClickListener(v -> {
            Uri uri = Uri.parse("geo:" + latitude + "," + longitude
                    + "?q=" + latitude + "," + longitude + "(" + Uri.encode(nom) + ")");
            Intent intent = new Intent(Intent.ACTION_VIEW, uri);
            lancerIntent(intent);
        });

        // bouton 3: Demander un devis -> yefta7 el email m3a destinataire, objet w corps
        btnDevis.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_SENDTO);
            intent.setData(Uri.parse("mailto:")); // mailto bark, ma ya3mel 7ata app okhra
            intent.putExtra(Intent.EXTRA_EMAIL, new String[]{email});
            intent.putExtra(Intent.EXTRA_SUBJECT, "Demande de devis - " + specialite);

            // el message lazem yenti9 bel signature (esmek w kenyetek) fil a5er
            String message = "Bonjour " + nom + ",\n\n"
                    + "Je souhaite obtenir un devis pour une intervention en tant que "
                    + specialite + ".\n\n"
                    + "Cordialement,\n"
                    + "ElaCerif";
            intent.putExtra(Intent.EXTRA_TEXT, message);
            lancerIntent(intent);
        });
    }
}