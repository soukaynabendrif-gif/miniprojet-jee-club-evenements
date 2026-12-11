package dao;

import model.Comite;
import java.util.List;


public interface ComiteDAO {
    void ajouter(Comite comite);
    List<Comite> lister();
    Comite trouverParId(long id);
    void modifier(Comite comite);
    void supprimer(long id);
}