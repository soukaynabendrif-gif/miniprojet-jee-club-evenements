package service;

import java.util.List;
import model.Club;

import dao.ClubDAO;
import dao.ClubDAOImpl;

public class ClubService {

    private ClubDAO clubDAO = new ClubDAOImpl();

    public void ajouter(Club club) {
        if (club == null || club.getNom() == null
                || club.getNom().trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom du club est obligatoire");
        }

        clubDAO.ajouter(club);
    }

    public List<Club> lister() {
        return clubDAO.lister();
    }

    public Club trouverParId(long id) {
        return clubDAO.trouverParId(id);
    }

    public void modifier(Club club) {
        if (club == null || club.getIdClub() <= 0
                || club.getNom() == null
                || club.getNom().trim().isEmpty()) {
            throw new IllegalArgumentException("Informations du club invalides");
        }

        clubDAO.modifier(club);
    }

    public void supprimer(long id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID invalide");
        }

        clubDAO.supprimer(id);
    }
}