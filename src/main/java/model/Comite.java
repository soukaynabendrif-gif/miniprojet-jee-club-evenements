package model;

public class Comite {
    private long idComite;
    private String nom;
    private String description;
    private long clubId;

    public Comite() {}

    public Comite(long idComite, String nom,
                  String description, long clubId) {
        this.idComite = idComite;
        this.nom = nom;
        this.description = description;
        this.clubId = clubId;
    }

    public long getIdComite() { return idComite; }
    public void setIdComite(long idComite) { this.idComite = idComite; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getDescription() { return description; }
    public void setDescription(String description) {
        this.description = description;
    }

    public long getClubId() { return clubId; }
    public void setClubId(long clubId) { this.clubId = clubId; }
}