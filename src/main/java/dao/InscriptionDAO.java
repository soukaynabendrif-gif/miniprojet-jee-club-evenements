package dao;

import java.util.List;
import model.Inscription;

public interface InscriptionDAO {

    void ajouter(Inscription inscription);

    List<Inscription> lister();

    List<Inscription> listerParMembre(long idMembre);

    List<Inscription> listerParEvenement(long idEvenement);

    Inscription trouverParId(long id);

    void modifier(Inscription inscription);

    void supprimer(long id);

    int compterParEvenement(long idEvenement);
}