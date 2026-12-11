package service;

import java.util.List;

import dao.MembreDAO;
import dao.MembreDAOImpl;
import model.Membre;

public class MembreService {

    private final MembreDAO membreDAO = new MembreDAOImpl();

    public void ajouter(Membre membre) {
        if (membre == null
                || membre.getNom() == null
                || membre.getNom().trim().isEmpty()
                || membre.getPrenom() == null
                || membre.getPrenom().trim().isEmpty()
                || membre.getEmail() == null
                || membre.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("Informations obligatoires manquantes");
        }

        membreDAO.ajouter(membre);
    }

    public void modifier(Membre membre) {
        if (membre == null || membre.getIdMembre() <= 0) {
            throw new IllegalArgumentException("Membre invalide");
        }

        membreDAO.modifier(membre);
    }

    public void supprimer(long id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID invalide");
        }

        membreDAO.supprimer(id);
    }

    public void rejoindreClub(long idMembre, long idClub) {
        Membre membre = membreDAO.trouverParId(idMembre);

        if (membre == null) {
            throw new IllegalArgumentException("Membre introuvable");
        }

        if (membre.getClubId() != null) {
            throw new IllegalArgumentException(
                "Le membre appartient déjà à un club");
        }

        membre.setClubId(idClub);
        membreDAO.modifier(membre);
    }

    public void quitterClub(long idMembre) {
        Membre membre = membreDAO.trouverParId(idMembre);

        if (membre == null) {
            throw new IllegalArgumentException("Membre introuvable");
        }

        membre.setClubId(null);
        membreDAO.modifier(membre);
    }

    public List<Membre> lister() {
        return membreDAO.lister();
    }

    public Membre trouverParId(long id) {
        return membreDAO.trouverParId(id);
    }
}