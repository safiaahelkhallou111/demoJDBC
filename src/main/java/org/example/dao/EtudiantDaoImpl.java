package org.example.dao;

import org.example.model.Etudiant;
import org.example.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class EtudiantDaoImpl implements Dao<Etudiant> {

    @Override
    public Etudiant save(Etudiant obj) {
        String sql = "INSERT INTO etudiant (nom, prenom, age, filiere) VALUES (?,?,?,?)";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, obj.getNom());
            ps.setString(2, obj.getPrenom());
            ps.setInt(3, obj.getAge());
            ps.setString(4, obj.getFiliere());
            ps.executeUpdate();
            try (ResultSet r = ps.getGeneratedKeys()) {
                if (r.next()) {
                    obj.setId(r.getInt(1));
                }
            }
            return obj;
        } catch (SQLException e) {
            System.err.println("erreur : " + e.getMessage() + " (code " + e.getErrorCode() + ")");
        }
        return null;
    }

    @Override
    public Etudiant update(Etudiant obj) {
        String sql = "UPDATE etudiant SET nom=?, prenom=?, age=?, filiere=? WHERE id=?";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, obj.getNom());
            ps.setString(2, obj.getPrenom());
            ps.setInt(3, obj.getAge());
            ps.setString(4, obj.getFiliere());
            ps.setInt(5, obj.getId());
            int n = ps.executeUpdate();
            System.out.println("lignes modifiées : " + n);
            return n == 1 ? obj : null;
        } catch (SQLException e) {
            System.err.println("erreur : " + e.getMessage());
        }
        return null;
    }

    @Override
    public void remove(Etudiant obj) {
        String sql = "DELETE FROM etudiant WHERE id=?";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, obj.getId());
            int n = ps.executeUpdate();
            System.out.println("lignes supprimées : " + n);
        } catch (SQLException e) {
            System.err.println("erreur : " + e.getMessage());
        }
    }

    @Override
    public Etudiant findById(int id) {
        String sql = "SELECT * FROM etudiant WHERE id=?";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet r = ps.executeQuery()) {
                if (r.next()) {
                    return map(r);
                }
            }
        } catch (SQLException e) {
            System.err.println("erreur : " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<Etudiant> getAll() {
        List<Etudiant> l = new ArrayList<>();
        String sql = "SELECT * FROM etudiant ORDER BY nom";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet r = ps.executeQuery()) {
            while (r.next()) {
                l.add(map(r));
            }
        } catch (SQLException e) {
            System.err.println("erreur : " + e.getMessage());
        }
        return l;
    }

    private Etudiant map(ResultSet r) throws SQLException {
        return new Etudiant(
                r.getInt("id"),
                r.getString("nom"),
                r.getString("prenom"),
                r.getInt("age"),
                r.getString("filiere"));
    }
}
