package service;

import java.util.List;

import dao.ComiteDAO;
import dao.ComiteDAOImpl;
import model.Comite;

public class ComiteService {

    private ComiteDAO comiteDAO = new ComiteDAOImpl();

    public void ajouter(Comite comite) {

        if (comite == null || comite.getNom() == null
                || comite.getNom().trim().isEmpty()
                || comite.getClubId() <= 0) {

            throw new IllegalArgumentException("Informations du comité invalides");
        }

        comiteDAO.ajouter(comite);
    }

    public List<Comite> lister() {
        return comiteDAO.lister();
    }

    public Comite trouverParId(long id) {
        return comiteDAO.trouverParId(id);
    }

    public void modifier(Comite comite) {
        if (comite == null || comite.getIdComite() <= 0) {
            throw new IllegalArgumentException("Comité invalide");
        }

        comiteDAO.modifier(comite);
    }

    public void supprimer(long id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID invalide");
        }

        comiteDAO.supprimer(id);
    }
}