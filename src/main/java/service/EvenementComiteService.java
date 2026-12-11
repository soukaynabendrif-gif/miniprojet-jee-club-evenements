package service;

import java.util.List;

import dao.EvenementComiteDAO;
import dao.EvenementComiteDAOImpl;
import model.EvenementComite;

public class EvenementComiteService {

    private final EvenementComiteDAO ecDAO = new EvenementComiteDAOImpl();

    public void ajouter(EvenementComite ec) {

        if (ec == null
                || ec.getIdEvenement() <= 0
                || ec.getIdComite() <= 0
                || ec.getRoleMission() == null
                || ec.getRoleMission().trim().isEmpty()) {

            throw new IllegalArgumentException("Informations invalides");
        }

        ecDAO.ajouter(ec);
    }

    public List<EvenementComite> listerParEvenement(long idEvenement) {

        if (idEvenement <= 0) {
            throw new IllegalArgumentException("Identifiant evenement invalide");
        }

        return ecDAO.listerParEvenement(idEvenement);
    }

    public void supprimer(long idEvenement, long idComite) {

        if (idEvenement <= 0 || idComite <= 0) {
            throw new IllegalArgumentException("Identifiants invalides");
        }

        ecDAO.supprimer(idEvenement, idComite);
    }
}