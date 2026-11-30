package dao;

import java.util.List;
import model.EvenementComite;

public interface EvenementComiteDAO {

    void ajouter(EvenementComite ec);

    List<EvenementComite> listerParEvenement(long idEvenement);

    void supprimer(long idEvenement, long idComite);
}