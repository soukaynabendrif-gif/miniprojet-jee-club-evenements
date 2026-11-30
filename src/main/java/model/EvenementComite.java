package model;

public class EvenementComite {
    private long idEvenement;
    private long idComite;
    private String roleMission;

    public EvenementComite() {}

    public EvenementComite(long idEvenement, long idComite,
                           String roleMission) {
        this.idEvenement = idEvenement;
        this.idComite = idComite;
        this.roleMission = roleMission;
    }

    public long getIdEvenement() { return idEvenement; }
    public void setIdEvenement(long idEvenement) {
        this.idEvenement = idEvenement;
    }

    public long getIdComite() { return idComite; }
    public void setIdComite(long idComite) { this.idComite = idComite; }

    public String getRoleMission() { return roleMission; }
    public void setRoleMission(String roleMission) {
        this.roleMission = roleMission;
    }
}