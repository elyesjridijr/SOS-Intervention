package com.example.sos_interview;

/**
 * Modèle représentant un expert d'intervention à domicile.
 */
public class Expert {

    private final String nom;
    private final String specialite;
    private final double tarifHoraire;
    private final String telephone;
    private final String email;
    private final double latitude;
    private final double longitude;
    private final boolean estDisponible;
    private final int iconeResId;

    /**
     * Constructeur complet pour initialiser un objet Expert.
     *
     * @param nom           Nom complet de l'expert.
     * @param specialite    Domaine de spécialité (ex: Plombier, Électricien).
     * @param tarifHoraire   Tarif horaire en DT.
     * @param telephone     Numéro de téléphone de contact.
     * @param email         Adresse email professionnelle.
     * @param latitude      Coordonnée GPS latitude.
     * @param longitude     Coordonnée GPS longitude.
     * @param estDisponible Indique si l'expert est immédiatement disponible.
     * @param iconeResId    Identifiant de la ressource icône représentant la spécialité.
     */
    public Expert(String nom, String specialite, double tarifHoraire, String telephone,
                  String email, double latitude, double longitude,
                  boolean estDisponible, int iconeResId) {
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

    /** @return Le nom complet de l'expert. */
    public String getNom() { return nom; }

    /** @return La spécialité professionnelle de l'expert. */
    public String getSpecialite() { return specialite; }

    /** @return Le tarif horaire en DT. */
    public double getTarifHoraire() { return tarifHoraire; }

    /** @return Le numéro de téléphone de l'expert. */
    public String getTelephone() { return telephone; }

    /** @return L'adresse email de l'expert. */
    public String getEmail() { return email; }

    /** @return La latitude des coordonnées GPS de l'expert. */
    public double getLatitude() { return latitude; }

    /** @return La longitude des coordonnées GPS de l'expert. */
    public double getLongitude() { return longitude; }

    /** @return Vrai si l'expert est disponible, faux sinon. */
    public boolean isEstDisponible() { return estDisponible; }

    /** @return L'identifiant de ressource drawable de l'icône de spécialité. */
    public int getIconeResId() { return iconeResId; }

    @Override
    public String toString() {
        return nom + " (" + specialite + ")";
    }
}
