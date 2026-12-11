package dao;

import java.util.List;
import model.Membre;

public interface MembreDAO {

    void ajouter(Membre membre);

    void modifier(Membre membre);

    void supprimer(long id);

    Membre trouverParId(long id);

    List<Membre> lister();
}