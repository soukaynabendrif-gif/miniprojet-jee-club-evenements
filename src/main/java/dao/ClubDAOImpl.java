package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;
import model.Club;
import util.DBConnection;

public class ClubDAOImpl implements ClubDAO {

    @Override
    public void ajouter(Club club) {
        String sql = "INSERT INTO club (nom, description, date_creation) VALUES (?, ?, ?)";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, club.getNom());
            ps.setString(2, club.getDescription());
            ps.setDate(3, club.getDateCreation());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de l'ajout du club : " + e.getMessage(), e);
        }
    }

    @Override
    public List<Club> lister() {
        List<Club> clubs = new ArrayList<>();
        String sql = "SELECT id_club, nom, description, date_creation FROM club ORDER BY id_club ASC";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Club club = new Club(
                    rs.getLong("id_club"),
                    rs.getString("nom"),
                    rs.getDate("date_creation"),
                    rs.getString("description")
                );
                clubs.add(club);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la récupération des clubs : " + e.getMessage(), e);
        }

        return clubs;
    }

    @Override
    public Club trouverParId(long id) {
        String sql = "SELECT id_club, nom, description, date_creation FROM club WHERE id_club = ?";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setLong(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Club(
                        rs.getLong("id_club"),
                        rs.getString("nom"),
                        rs.getDate("date_creation"),
                        rs.getString("description")
                    );
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la recherche du club : " + e.getMessage(), e);
        }

        return null;
    }

    @Override
    public void modifier(Club club) {
        String sql = "UPDATE club SET nom = ?, description = ?, date_creation = ? WHERE id_club = ?";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, club.getNom());
            ps.setString(2, club.getDescription());
            ps.setDate(3, club.getDateCreation());
            ps.setLong(4, club.getIdClub());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la modification du club : " + e.getMessage(), e);
        }
    }

    @Override
    public void supprimer(long id) {
        String sql = "DELETE FROM club WHERE id_club = ?";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setLong(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la suppression du club : " + e.getMessage(), e);
        }
    }
}