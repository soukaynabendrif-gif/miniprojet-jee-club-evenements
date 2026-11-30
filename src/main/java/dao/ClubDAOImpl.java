package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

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
            e.printStackTrace();
        }
    }

    @Override
    public List<Club> lister() {
        List<Club> clubs = new ArrayList<>();

        String sql = "SELECT * FROM club";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Club club = new Club(
                    rs.getLong("id_club"),
                    rs.getString("nom"),
                    rs.getString("description"),
                    rs.getDate("date_creation")
                );

                clubs.add(club);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return clubs;
    }

    @Override
    public Club trouverParId(long id) {
        String sql = "SELECT * FROM club WHERE id_club = ?";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setLong(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Club(
                        rs.getLong("id_club"),
                        rs.getString("nom"),
                        rs.getString("description"),
                        rs.getDate("date_creation")
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public void modifier(Club club) {
        String sql = "UPDATE club SET nom=?, description=?, date_creation=? WHERE id_club=?";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, club.getNom());
            ps.setString(2, club.getDescription());
            ps.setDate(3, club.getDateCreation());
            ps.setLong(4, club.getIdClub());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void supprimer(long id) {
        String sql = "DELETE FROM club WHERE id_club=?";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setLong(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}