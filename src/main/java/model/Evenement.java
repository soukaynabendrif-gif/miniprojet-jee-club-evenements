package model;

import java.sql.Timestamp;
import java.util.Objects;

public class Evenement {

    private long idEvenement;
    private String titre;
    private String description;
    private Timestamp dateEvenement;
    private String lieu;
    private int capacite;
    private long clubId;

    public Evenement() {}

    public Evenement(long idEvenement, String titre,
                     String description, Timestamp dateEvenement,
                     String lieu, int capacite, long clubId) {
        this.idEvenement = idEvenement;
        setTitre(titre);
        this.description = description;
        this.dateEvenement = dateEvenement;
        this.lieu = lieu;
        setCapacite(capacite);
        this.clubId = clubId;
    }

    public long getIdEvenement() {
        return idEvenement;
    }

    public void setIdEvenement(long idEvenement) {
        this.idEvenement = idEvenement;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        if (titre == null || titre.trim().isEmpty()) {
            throw new IllegalArgumentException("Le titre est obligatoire.");
        }
        this.titre = titre.trim();
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Timestamp getDateEvenement() {
        return dateEvenement;
    }

    public void setDateEvenement(Timestamp dateEvenement) {
        this.dateEvenement = dateEvenement;
    }

    public String getLieu() {
        return lieu;
    }

    public void setLieu(String lieu) {
        this.lieu = lieu;
    }

    public int getCapacite() {
        return capacite;
    }

    public void setCapacite(int capacite) {
        if (capacite < 0) {
            throw new IllegalArgumentException("La capacité ne peut pas être négative.");
        }
        this.capacite = capacite;
    }

    public long getClubId() {
        return clubId;
    }

    public void setClubId(long clubId) {
        this.clubId = clubId;
    }

    @Override
    public String toString() {
        return "Evenement [id=" + idEvenement
                + ", titre=" + titre
                + ", lieu=" + lieu
                + ", capacite=" + capacite + "]";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Evenement)) return false;

        Evenement autre = (Evenement) obj;
        return idEvenement == autre.idEvenement;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idEvenement);
    }
}