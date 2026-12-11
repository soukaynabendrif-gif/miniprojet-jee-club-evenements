package model;

import java.sql.Date;

public class Club {
    private long idClub;
    private String nom;
    private String description;
    private Date dateCreation;

    public Club() {}

    public Club(long idClub, String nom,
                 Date dateCreation,String description) {
        this.idClub = idClub;
        this.nom = nom;
        this.dateCreation = dateCreation;
        this.description = description;
    }

    public long getIdClub() { return idClub; }
    public void setIdClub(long idClub) { this.idClub = idClub; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public Date getDateCreation() { return dateCreation; }
    public void setDateCreation(Date dateCreation) {
        this.dateCreation = dateCreation;
    }
    
    public String getDescription() { return description; }
    public void setDescription(String description) {
        this.description = description;
    }
}