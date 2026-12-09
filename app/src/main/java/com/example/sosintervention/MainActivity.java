package com.example.sosintervention;

import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {


    private ArrayList<Expert> listeComplete = new ArrayList<>();
    private ArrayList<Expert> listeAffichee = new ArrayList<>();

    private ExpertAdapter adapter;
    private CheckBox cbDisponibles;
    private ListView listViewExperts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 1)relieé les composants apartir layout
        cbDisponibles = findViewById(R.id.cbDisponibles);
        listViewExperts = findViewById(R.id.listViewExperts);

        // 2)n3amrou liste des experts
        chargerExperts();

        // 3) no3rdhohom lkolou listeComplete
        listeAffichee.addAll(listeComplete);

        // 4) n3mrou adaptateur mara 1 mb3id norbtouh b  ListView
        adapter = new ExpertAdapter(this, listeAffichee);
        listViewExperts.setAdapter(adapter);
        // 5) الفلتر: كي نعمل check/uncheck نحدّثو القائمة على نفس الأدابتور
        cbDisponibles.setOnCheckedChangeListener((buttonView, isChecked) -> {
            filtrerExperts(isChecked);
        });
    }
    // دالة الفلترة: ما نعملوش new ExpertAdapter، نبدّلو محتوى القائمة برك
    private void filtrerExperts(boolean seulementDisponibles) {

        // 1) نفرّغو القائمة المعروضة (الأدابتور يستعمل نفس الليست)
        adapter.clear();

        // 2) نعمّروها من القائمة الكاملة
        if (seulementDisponibles) {
            // نزيدو برك الخبراء المتاحين
            for (Expert e : listeComplete) {
                if (e.isEstDisponible()) {
                    adapter.add(e);
                }
            }
        } else {
            // نزيدو الكل
            adapter.addAll(listeComplete);
        }

        // 3) نعلمو الـ ListView أن البيانات تبدّلت
        adapter.notifyDataSetChanged();
    }

    // t3mir les experts selon le filtre
    private void chargerExperts() {
        int icone = R.drawable.ic_expert;

        // الترتيب: nom, specialite, tarif, tel, email, latitude, longitude, dispo, icone
        listeComplete.add(new Expert("Ahmed Ben Ali", "Serrurier", 40, "+21620111111", "ahmed.benali@sos.tn", 36.8065, 10.1815, true, icone));
        listeComplete.add(new Expert("Salah Trabelsi", "Plombier", 55, "+21620222222", "salah.trabelsi@sos.tn", 36.8190, 10.1658, false, icone));
        listeComplete.add(new Expert("Mohamed Gharbi", "Electricien", 60, "+21620333333", "mohamed.gharbi@sos.tn", 36.7948, 10.1800, true, icone));
        listeComplete.add(new Expert("Karim Jlassi", "Réparateur Telecom", 45, "+21620444444", "karim.jlassi@sos.tn", 36.8442, 10.2037, true, icone));
        listeComplete.add(new Expert("Amine Hamdi", "Réparateur machine à café", 70, "+21620555555", "amine.hamdi@sos.tn", 35.8256, 10.6084, false, icone));
        listeComplete.add(new Expert("Slim Mansouri", "Serrurier", 65, "+21620666666", "slim.mansouri@sos.tn", 34.7406, 10.7603, false, icone));
        listeComplete.add(new Expert("Walid Bouzid", "Plombier", 35, "+21620777777", "walid.bouzid@sos.tn", 36.4513, 10.7357, true, icone));
        listeComplete.add(new Expert("Nabil Chebbi", "Electricien", 50, "+21620888888", "nabil.chebbi@sos.tn", 35.7643, 10.8113, false, icone));
        listeComplete.add(new Expert("Fares Dridi", "Réparateur Telecom", 80, "+21620999999", "fares.dridi@sos.tn", 33.8815, 10.0982, false, icone));
        listeComplete.add(new Expert("Hichem Ayari", "Réparateur machine à café", 48, "+21621111111", "hichem.ayari@sos.tn", 37.2746, 9.8739, true, icone));
        listeComplete.add(new Expert("Yassine Kacem", "Climatisation", 52, "+21621222222", "yassine.kacem@sos.tn", 35.6781, 10.0963, true, icone));
        listeComplete.add(new Expert("Rami Zouari", "Serrurier", 90, "+21621333333", "rami.zouari@sos.tn", 36.7256, 9.1817, false, icone));
    }
}