package com.example.sosintervention;

public class Expert {
    private String nom;           // ism lkhabir
    private String specialite;    // li5titsas
    private double tarifHoraire;  // si3ir fi se3a b dt
    private String telephone;     // numero tlp
    private String email;
    private double latitude;      // 5at il 3ardh
    private double longitude;     // 5at toul
    private boolean estDisponible; //
    private int iconeResId;       // رقم الصورة في drawable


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

