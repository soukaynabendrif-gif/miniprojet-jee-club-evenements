package model;

import java.util.Objects;

public class Membre {

    private long idMembre;
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    private String filiere;
    private Long clubId;

    public Membre() {
    }

    public Membre(long idMembre,
                  String nom,
                  String prenom,
                  String email,
                  String telephone,
                  String filiere,
                  Long clubId) {
        this.idMembre = idMembre;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.telephone = telephone;
        this.filiere = filiere;
        this.clubId = clubId;
    }

    public long getIdMembre() {
        return idMembre;
    }

    public void setIdMembre(long idMembre) {
        this.idMembre = idMembre;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getFiliere() {
        return filiere;
    }

    public void setFiliere(String filiere) {
        this.filiere = filiere;
    }

    public Long getClubId() {
        return clubId;
    }

    public void setClubId(Long clubId) {
        this.clubId = clubId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Membre)) {
            return false;
        }
        Membre membre = (Membre) o;
        return idMembre == membre.idMembre;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idMembre);
    }

    @Override
    public String toString() {
        return "Membre{"
                + "idMembre=" + idMembre
                + ", nom='" + nom + '\''
                + ", prenom='" + prenom + '\''
                + ", filiere='" + filiere + '\''
                + ", clubId=" + clubId
                + '}';
    }
}