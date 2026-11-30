package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import model.Membre;
import util.DBConnection;

public class MembreDAOImpl implements MembreDAO {

    @Override
    public void ajouter(Membre m) {
        String sql = "INSERT INTO membre "
            + "(nom, prenom, email, telephone, filiere, club_id) "
            + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, m.getNom());
            ps.setString(2, m.getPrenom());
            ps.setString(3, m.getEmail());
            ps.setString(4, m.getTelephone());
            ps.setString(5, m.getFiliere());

            if (m.getClubId() == null) {
                ps.setNull(6, Types.BIGINT);
            } else {
                ps.setLong(6, m.getClubId());
            }

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Membre> lister() {
        List<Membre> membres = new ArrayList<>();
        String sql = "SELECT * FROM membre";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                long club = rs.getLong("club_id");
                Long clubId = rs.wasNull() ? null : club;

                Membre m = new Membre(
                    rs.getLong("id_membre"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getString("email"),
                    rs.getString("telephone"),
                    rs.getString("filiere"),
                    clubId
                );

                membres.add(m);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return membres;
    }

    @Override
    public Membre trouverParId(long id) {
        String sql = "SELECT * FROM membre WHERE id_membre = ?";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setLong(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    long club = rs.getLong("club_id");
                    Long clubId = rs.wasNull() ? null : club;

                    return new Membre(
                        rs.getLong("id_membre"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("email"),
                        rs.getString("telephone"),
                        rs.getString("filiere"),
                        clubId
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public void modifier(Membre m) {
        String sql = "UPDATE membre SET nom=?, prenom=?, "
            + "email=?, telephone=?, filiere=?, club_id=? "
            + "WHERE id_membre=?";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, m.getNom());
            ps.setString(2, m.getPrenom());
            ps.setString(3, m.getEmail());
            ps.setString(4, m.getTelephone());
            ps.setString(5, m.getFiliere());

            if (m.getClubId() == null) {
                ps.setNull(6, Types.BIGINT);
            } else {
                ps.setLong(6, m.getClubId());
            }

            ps.setLong(7, m.getIdMembre());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void supprimer(long id) {
        String sql = "DELETE FROM membre WHERE id_membre=?";

        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setLong(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}