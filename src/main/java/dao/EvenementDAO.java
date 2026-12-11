package dao;

import java.util.List;
import model.Evenement;

public interface EvenementDAO {

    List<Evenement> lister();

    Evenement trouverParId(long id);

    void ajouter(Evenement evenement);

    void modifier(Evenement evenement);

    void supprimer(long id);
}