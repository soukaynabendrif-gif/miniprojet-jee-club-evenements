package service;

import java.util.List;

import dao.EvenementDAO;
import dao.EvenementDAOImpl;
import dao.InscriptionDAO;
import dao.InscriptionDAOImpl;
import dao.MembreDAO;
import dao.MembreDAOImpl;
import model.Evenement;
import model.Inscription;
import model.Membre;

public class InscriptionService {

    private final InscriptionDAO inscriptionDAO = new InscriptionDAOImpl();
    private final MembreDAO membreDAO = new MembreDAOImpl();
    private final EvenementDAO evenementDAO = new EvenementDAOImpl();

    public void ajouter(Inscription inscription) {
        if (inscription == null
                || inscription.getMembreId() <= 0
                || inscription.getEvenementId() <= 0) {
            throw new IllegalArgumentException("Inscription invalide");
        }

        Membre membre = membreDAO.trouverParId(inscription.getMembreId());
        Evenement evenement = evenementDAO.trouverParId(inscription.getEvenementId());

        if (membre == null || evenement == null) {
            throw new IllegalArgumentException("Membre ou événement introuvable");
        }

        if (membre.getClubId() == null
                || membre.getClubId().longValue() != evenement.getClubId()) {
            throw new IllegalArgumentException(
                "Le membre doit appartenir au club de cet événement");
        }

        int nombre = inscriptionDAO.compterParEvenement(inscription.getEvenementId());

        if (nombre >= evenement.getCapacite()) {
            throw new IllegalArgumentException("Capacité maximale atteinte");
        }

        if (inscription.getStatut() == null
                || inscription.getStatut().trim().isEmpty()) {
            inscription.setStatut("CONFIRMEE");
        }

        inscriptionDAO.ajouter(inscription);
    }

    public void supprimer(long id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID invalide");
        }

        inscriptionDAO.supprimer(id);
    }

    public List<Inscription> lister() {
        return inscriptionDAO.lister();
    }

    public List<Inscription> listerParMembre(long idMembre) {
        return inscriptionDAO.listerParMembre(idMembre);
    }

    public List<Inscription> listerParEvenement(long idEvenement) {
        return inscriptionDAO.listerParEvenement(idEvenement);
    }
}