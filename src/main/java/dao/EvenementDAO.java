package dao;

import java.util.List;
import model.Evenement;

public interface EvenementDAO {
    void ajouter(Evenement evenement);
    List<Evenement> lister();
    Evenement trouverParId(long id);
    void modifier(Evenement evenement);
    void supprimer(long id);
}