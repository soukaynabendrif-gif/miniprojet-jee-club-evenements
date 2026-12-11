package dao;


import model.Club;
import java.util.List;

public interface ClubDAO {

    void ajouter(Club club);

    List<Club> lister();

    Club trouverParId(long id);

    void modifier(Club club);

    void supprimer(long id);
}