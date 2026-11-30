package model;

import java.sql.Timestamp;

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
        this.titre = titre;
        this.description = description;
        this.dateEvenement = dateEvenement;
        this.lieu = lieu;
        this.capacite = capacite;
        this.clubId = clubId;
    }

    public long getIdEvenement() { return idEvenement; }
    public void setIdEvenement(long idEvenement) {
        this.idEvenement = idEvenement;
    }

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public String getDescription() { return description; }
    public void setDescription(String description) {
        this.description = description;
    }

    public Timestamp getDateEvenement() { return dateEvenement; }
    public void setDateEvenement(Timestamp dateEvenement) {
        this.dateEvenement = dateEvenement;
    }

    public String getLieu() { return lieu; }
    public void setLieu(String lieu) { this.lieu = lieu; }

    public int getCapacite() { return capacite; }
    public void setCapacite(int capacite) { this.capacite = capacite; }

    public long getClubId() { return clubId; }
    public void setClubId(long clubId) { this.clubId = clubId; }
}