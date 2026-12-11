package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import model.Evenement;
import util.DBConnection;

public class EvenementDAOImpl implements EvenementDAO {

    @Override
    public void ajouter(Evenement e) {
        String sql = "INSERT INTO evenement "
            + "(titre, description, date_evenement, lieu, capacite, club_id) "
            + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, e.getTitre());
            ps.setString(2, e.getDescription());
            ps.setTimestamp(3, e.getDateEvenement());
            ps.setString(4, e.getLieu());
            ps.setInt(5, e.getCapacite());
            ps.setLong(6, e.getClubId());

            ps.executeUpdate();

        } catch (SQLException ex) {
            throw new RuntimeException("Erreur lors de l'ajout de l'événement", ex);
        }
    }

    @Override
    public List<Evenement> lister() {
        List<Evenement> liste = new ArrayList<>();

        String sql = "SELECT id_evenement, titre, description, date_evenement, "
                   + "lieu, capacite, club_id "
                   + "FROM evenement ORDER BY id_evenement DESC";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                liste.add(new Evenement(
                    rs.getLong("id_evenement"),
                    rs.getString("titre"),
                    rs.getString("description"),
                    rs.getTimestamp("date_evenement"),
                    rs.getString("lieu"),
                    rs.getInt("capacite"),
                    rs.getLong("club_id")
                ));
            }

        } catch (SQLException ex) {
            throw new RuntimeException("Erreur lors de la récupération des événements", ex);
        }

        return liste;
    }

    @Override
    public Evenement trouverParId(long id) {
        String sql = "SELECT id_evenement, titre, description, date_evenement, "
                   + "lieu, capacite, club_id "
                   + "FROM evenement WHERE id_evenement = ?";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setLong(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Evenement(
                        rs.getLong("id_evenement"),
                        rs.getString("titre"),
                        rs.getString("description"),
                        rs.getTimestamp("date_evenement"),
                        rs.getString("lieu"),
                        rs.getInt("capacite"),
                        rs.getLong("club_id")
                    );
                }
            }

        } catch (SQLException ex) {
            throw new RuntimeException("Erreur lors de la recherche de l'événement", ex);
        }

        return null;
    }

    @Override
    public void modifier(Evenement e) {
        String sql = "UPDATE evenement SET titre=?, description=?, "
            + "date_evenement=?, lieu=?, capacite=?, club_id=? "
            + "WHERE id_evenement=?";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, e.getTitre());
            ps.setString(2, e.getDescription());
            ps.setTimestamp(3, e.getDateEvenement());
            ps.setString(4, e.getLieu());
            ps.setInt(5, e.getCapacite());
            ps.setLong(6, e.getClubId());
            ps.setLong(7, e.getIdEvenement());

            ps.executeUpdate();

        } catch (SQLException ex) {
            throw new RuntimeException("Erreur lors de la modification de l'événement", ex);
        }
    }

    @Override
    public void supprimer(long id) {
        String sql = "DELETE FROM evenement WHERE id_evenement=?";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setLong(1, id);
            ps.executeUpdate();

        } catch (SQLException ex) {
            throw new RuntimeException("Erreur lors de la suppression de l'événement", ex);
        }
    }
}