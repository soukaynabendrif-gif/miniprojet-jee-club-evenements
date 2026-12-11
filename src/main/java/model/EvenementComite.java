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
        setRoleMission(roleMission);
    }

    public long getIdEvenement() {
        return idEvenement;
    }

    public void setIdEvenement(long idEvenement) {
        if (idEvenement <= 0) {
            throw new IllegalArgumentException("ID événement invalide.");
        }
        this.idEvenement = idEvenement;
    }

    public long getIdComite() {
        return idComite;
    }

    public void setIdComite(long idComite) {
        if (idComite <= 0) {
            throw new IllegalArgumentException("ID comité invalide.");
        }
        this.idComite = idComite;
    }

    public String getRoleMission() {
        return roleMission;
    }

    public void setRoleMission(String roleMission) {
        if (roleMission == null || roleMission.trim().isEmpty()) {
            throw new IllegalArgumentException("Le rôle est obligatoire.");
        }
        this.roleMission = roleMission.trim();
    }

    @Override
    public String toString() {
        return "EvenementComite [idEvenement=" + idEvenement
                + ", idComite=" + idComite
                + ", roleMission=" + roleMission + "]";
    }
}