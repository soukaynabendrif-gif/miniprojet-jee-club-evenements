package dao;

import java.util.List;
import model.Comite;

public interface ComiteDAO {
    void ajouter(Comite comite);
    List<Comite> lister();
    Comite trouverParId(long id);
    void modifier(Comite comite);
    void supprimer(long id);
}