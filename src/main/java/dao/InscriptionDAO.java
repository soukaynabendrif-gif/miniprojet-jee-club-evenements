package dao;

import java.util.List;
import model.Inscription;

public interface InscriptionDAO {

    void ajouter(Inscription inscription);

    void modifier(Inscription inscription);

    void supprimer(long id);

    Inscription trouverParId(long id);

    List<Inscription> lister();

    List<Inscription> listerParMembre(long idMembre);

    List<Inscription> listerParEvenement(long idEvenement);

    int compterParEvenement(long idEvenement);
}