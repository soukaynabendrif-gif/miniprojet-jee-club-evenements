package dao;

import java.util.List;
import model.Club;

public interface ClubDAO {

    void ajouter(Club club);

    List<Club> lister();

    Club trouverParId(long id);

    void modifier(Club club);

    void supprimer(long id);
}