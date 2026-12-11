package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Inscription;
import util.DBConnection;

public class InscriptionDAOImpl implements InscriptionDAO {

    private static final String SELECT_BASE =
            "SELECT id_inscription, date_inscription, statut, membre_id, evenement_id FROM inscription";

    @Override
    public void ajouter(Inscription inscription) {

        String sql = "INSERT INTO inscription (statut, membre_id, evenement_id) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            String statut = (inscription.getStatut() == null || inscription.getStatut().isBlank())
                    ? "CONFIRMEE"
                    : inscription.getStatut();

            ps.setString(1, statut);
            ps.setLong(2, inscription.getMembreId());
            ps.setLong(3, inscription.getEvenementId());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void modifier(Inscription inscription) {

        String sql = "UPDATE inscription SET statut = ?, membre_id = ?, evenement_id = ? WHERE id_inscription = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, inscription.getStatut());
            ps.setLong(2, inscription.getMembreId());
            ps.setLong(3, inscription.getEvenementId());
            ps.setLong(4, inscription.getIdInscription());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void supprimer(long id) {

        String sql = "DELETE FROM inscription WHERE id_inscription = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Inscription trouverParId(long id) {

        String sql = SELECT_BASE + " WHERE id_inscription = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return lireInscription(rs);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public List<Inscription> lister() {

        List<Inscription> liste = new ArrayList<>();
        String sql = SELECT_BASE + " ORDER BY date_inscription DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                liste.add(lireInscription(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return liste;
    }

    @Override
    public List<Inscription> listerParMembre(long idMembre) {

        List<Inscription> liste = new ArrayList<>();
        String sql = SELECT_BASE + " WHERE membre_id = ? ORDER BY date_inscription DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, idMembre);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    liste.add(lireInscription(rs));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return liste;
    }

    @Override
    public List<Inscription> listerParEvenement(long idEvenement) {

        List<Inscription> liste = new ArrayList<>();
        String sql = SELECT_BASE + " WHERE evenement_id = ? ORDER BY date_inscription DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, idEvenement);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    liste.add(lireInscription(rs));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return liste;
    }

    @Override
    public int compterParEvenement(long idEvenement) {

        String sql = "SELECT COUNT(*) FROM inscription WHERE evenement_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, idEvenement);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }

    private Inscription lireInscription(ResultSet rs) throws SQLException {

        Inscription inscription = new Inscription();

        inscription.setIdInscription(rs.getLong("id_inscription"));
        inscription.setDateInscription(rs.getTimestamp("date_inscription"));
        inscription.setStatut(rs.getString("statut"));
        inscription.setMembreId(rs.getLong("membre_id"));
        inscription.setEvenementId(rs.getLong("evenement_id"));

        return inscription;
    }
}