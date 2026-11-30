package dao;

import java.util.List;
import model.Membre;

public interface MembreDAO {
    void ajouter(Membre membre);
    List<Membre> lister();
    Membre trouverParId(long id);
    void modifier(Membre membre);
    void supprimer(long id);
}