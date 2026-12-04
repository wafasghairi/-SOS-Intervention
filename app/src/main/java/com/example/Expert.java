package com.example;

// Modele de donnees Expert elli fiha ma3loumat l-ouvrier / expert (nom, specialite, tarif, dispo, etc.)
public class Expert {
    private int id;
    private String nom;
    private String specialite;
    private double tarifHoraire;
    private String telephone;
    private String email;
    private double latitude;
    private double longitude;
    private boolean estDisponible;
    private int iconeResId;
    private float distanceKm;

    public Expert(int id, String nom, String specialite, double tarifHoraire, String telephone, String email, double latitude, double longitude, boolean estDisponible, int iconeResId) {
        this.id = id;
        this.nom = nom;
        this.specialite = specialite;
        this.tarifHoraire = tarifHoraire;
        this.telephone = telephone;
        this.email = email;
        this.latitude = latitude;
        this.longitude = longitude;
        this.estDisponible = estDisponible;
        this.iconeResId = iconeResId;
        this.distanceKm = 0f;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getSpecialite() { return specialite; }
    public double getTarifHoraire() { return tarifHoraire; }
    public String getTelephone() { return telephone; }
    public String getEmail() { return email; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
    public boolean isEstDisponible() { return estDisponible; }
    public int getIconeResId() { return iconeResId; }
    public float getDistanceKm() { return distanceKm; }
    public void setDistanceKm(float distanceKm) { this.distanceKm = distanceKm; }
}

// feat: definition de la palette de couleurs Theme Color.java

// feat: definition de la palette de couleurs Theme Color.java

// ajout des couleurs dans Color.java
