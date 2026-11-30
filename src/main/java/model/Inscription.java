package model;

import java.sql.Timestamp;

public class Inscription {
    private long idInscription;
    private Timestamp dateInscription;
    private String statut;
    private long membreId;
    private long evenementId;

    public Inscription() {}

    public Inscription(long idInscription,
                       Timestamp dateInscription,
                       String statut, long membreId,
                       long evenementId) {
        this.idInscription = idInscription;
        this.dateInscription = dateInscription;
        this.statut = statut;
        this.membreId = membreId;
        this.evenementId = evenementId;
    }

    public long getIdInscription() { return idInscription; }
    public void setIdInscription(long idInscription) {
        this.idInscription = idInscription;
    }

    public Timestamp getDateInscription() { return dateInscription; }
    public void setDateInscription(Timestamp dateInscription) {
        this.dateInscription = dateInscription;
    }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public long getMembreId() { return membreId; }
    public void setMembreId(long membreId) { this.membreId = membreId; }

    public long getEvenementId() { return evenementId; }
    public void setEvenementId(long evenementId) {
        this.evenementId = evenementId;
    }
}