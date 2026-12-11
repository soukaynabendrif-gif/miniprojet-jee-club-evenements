package service;

import java.util.List;

import dao.EvenementDAO;
import dao.EvenementDAOImpl;
import model.Evenement;

public class EvenementService {

    private final EvenementDAO evenementDAO = new EvenementDAOImpl();

    public void ajouter(Evenement evenement) {

        if (evenement == null
                || evenement.getTitre() == null
                || evenement.getTitre().trim().isEmpty()
                || evenement.getLieu() == null
                || evenement.getLieu().trim().isEmpty()
                || evenement.getCapacite() <= 0
                || evenement.getClubId() <= 0
                || evenement.getDateEvenement() == null) {

            throw new IllegalArgumentException("Informations de l'événement invalides");
        }

        evenementDAO.ajouter(evenement);
    }

    public List<Evenement> lister() {
        return evenementDAO.lister();
    }

    public Evenement trouverParId(long id) {

        if (id <= 0) {
            throw new IllegalArgumentException("ID invalide");
        }

        return evenementDAO.trouverParId(id);
    }

    public void modifier(Evenement evenement) {

        if (evenement == null
                || evenement.getIdEvenement() <= 0
                || evenement.getTitre() == null
                || evenement.getTitre().trim().isEmpty()
                || evenement.getLieu() == null
                || evenement.getLieu().trim().isEmpty()
                || evenement.getCapacite() <= 0
                || evenement.getClubId() <= 0
                || evenement.getDateEvenement() == null) {

            throw new IllegalArgumentException("Événement invalide");
        }

        evenementDAO.modifier(evenement);
    }

    public void supprimer(long id) {

        if (id <= 0) {
            throw new IllegalArgumentException("ID invalide");
        }

        evenementDAO.supprimer(id);
    }
}