package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.EvenementComite;
import util.DBConnection;

public class EvenementComiteDAOImpl implements EvenementComiteDAO {

    @Override
    public void ajouter(EvenementComite ec) {

        String sql = "INSERT INTO evenement_comite "
                   + "(id_evenement, id_comite, role_mission) "
                   + "VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, ec.getIdEvenement());
            ps.setLong(2, ec.getIdComite());
            ps.setString(3, ec.getRoleMission());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de l'ajout", e);
        }
    }

    @Override
    public List<EvenementComite> listerParEvenement(long idEvenement) {

        List<EvenementComite> liste = new ArrayList<>();

        String sql = "SELECT id_evenement, id_comite, role_mission "
                   + "FROM evenement_comite WHERE id_evenement = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, idEvenement);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    EvenementComite ec = new EvenementComite();

                    ec.setIdEvenement(rs.getLong("id_evenement"));
                    ec.setIdComite(rs.getLong("id_comite"));
                    ec.setRoleMission(rs.getString("role_mission"));

                    liste.add(ec);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la liste", e);
        }

        return liste;
    }

    @Override
    public EvenementComite trouver(long idEvenement, long idComite) {

        String sql = "SELECT id_evenement, id_comite, role_mission "
                   + "FROM evenement_comite "
                   + "WHERE id_evenement = ? AND id_comite = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, idEvenement);
            ps.setLong(2, idComite);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    EvenementComite ec = new EvenementComite();

                    ec.setIdEvenement(rs.getLong("id_evenement"));
                    ec.setIdComite(rs.getLong("id_comite"));
                    ec.setRoleMission(rs.getString("role_mission"));

                    return ec;
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la recherche", e);
        }

        return null;
    }

    @Override
    public void supprimer(long idEvenement, long idComite) {

        String sql = "DELETE FROM evenement_comite "
                   + "WHERE id_evenement = ? AND id_comite = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, idEvenement);
            ps.setLong(2, idComite);

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la suppression", e);
        }
    }
}