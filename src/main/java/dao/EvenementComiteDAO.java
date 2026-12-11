package dao;

import java.util.List;
import model.EvenementComite;

public interface EvenementComiteDAO {

    void ajouter(EvenementComite ec);
    
    List<EvenementComite> listerParEvenement(long idEvenement);
    EvenementComite trouver(long idEvenement, long idComite);
    
    void supprimer(long idEvenement, long idComite);
}