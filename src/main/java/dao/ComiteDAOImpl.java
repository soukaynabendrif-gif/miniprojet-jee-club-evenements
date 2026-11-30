package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import model.Comite;
import util.DBConnection;

public class ComiteDAOImpl implements ComiteDAO {

    @Override
    public void ajouter(Comite c) {
        String sql = "INSERT INTO comite (nom, description, club_id) VALUES (?, ?, ?)";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, c.getNom());
            ps.setString(2, c.getDescription());
            ps.setLong(3, c.getClubId());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Comite> lister() {
        List<Comite> liste = new ArrayList<>();
        String sql = "SELECT * FROM comite";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                liste.add(new Comite(
                    rs.getLong("id_comite"),
                    rs.getString("nom"),
                    rs.getString("description"),
                    rs.getLong("club_id")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return liste;
    }

    @Override
    public Comite trouverParId(long id) {
        String sql = "SELECT * FROM comite WHERE id_comite=?";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setLong(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Comite(
                        rs.getLong("id_comite"),
                        rs.getString("nom"),
                        rs.getString("description"),
                        rs.getLong("club_id")
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public void modifier(Comite c) {
        String sql = "UPDATE comite SET nom=?, description=?, club_id=? WHERE id_comite=?";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, c.getNom());
            ps.setString(2, c.getDescription());
            ps.setLong(3, c.getClubId());
            ps.setLong(4, c.getIdComite());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void supprimer(long id) {
        String sql = "DELETE FROM comite WHERE id_comite=?";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setLong(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}