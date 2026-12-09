package com.example.sosintervention;

public class Expert {
    private String nom;           // اسم الخبير
    private String specialite;    // الاختصاص
    private double tarifHoraire;  // السعر في الساعة بالدينار
    private String telephone;     // رقم الهاتف
    private String email;         // البريد الإلكتروني
    private double latitude;      // خط العرض
    private double longitude;     // خط الطول
    private boolean estDisponible; // هل هو متاح؟
    private int iconeResId;       // رقم الصورة في drawable

    // الكونستركتور: يعمر كل الخاصيات مرة وحدة
    public Expert(String nom, String specialite, double tarifHoraire,
                  String telephone, String email, double latitude,
                  double longitude, boolean estDisponible, int iconeResId) {
        this.nom = nom;
        this.specialite = specialite;
        this.tarifHoraire = tarifHoraire;
        this.telephone = telephone;
        this.email = email;
        this.latitude = latitude;
        this.longitude = longitude;
        this.estDisponible = estDisponible;
        this.iconeResId = iconeResId;
    }

    // الـ getters باش نقراو القيم من برا الكلاس
    public String getNom() { return nom; }
    public String getSpecialite() { return specialite; }
    public double getTarifHoraire() { return tarifHoraire; }
    public String getTelephone() { return telephone; }
    public String getEmail() { return email; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
    public boolean isEstDisponible() { return estDisponible; }
    public int getIconeResId() { return iconeResId; }
}

