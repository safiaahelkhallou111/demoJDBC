package org.example.demo;

import org.example.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DemoTransaction {

    public static void afficherSoldes() {
        String sql = "SELECT id, titulaire, solde FROM compte ORDER BY id";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet r = ps.executeQuery()) {
            while (r.next()) {
                System.out.println("  " + r.getInt("id") + " | " + r.getString("titulaire") + " | " + r.getDouble("solde"));
            }
        } catch (SQLException e) {
            System.err.println("erreur : " + e.getMessage());
        }
    }

    public static double getSolde(int id) throws SQLException {
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT solde FROM compte WHERE id=?")) {
            ps.setInt(1, id);
            try (ResultSet r = ps.executeQuery()) {
                if (!r.next()) {
                    throw new SQLException("compte " + id + " introuvable");
                }
                return r.getDouble(1);
            }
        }
    }

    static void retirer(Connection c, int id, double montant) throws SQLException {
        String sql = "UPDATE compte SET solde = solde - ? WHERE id = ? AND solde >= ?";
        try (PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setDouble(1, montant);
            ps.setInt(2, id);
            ps.setDouble(3, montant);
            if (ps.executeUpdate() != 1) {
                throw new SQLException("compte " + id + " introuvable ou solde insuffisant");
            }
        }
    }

    static void ajouter(Connection c, int id, double montant) throws SQLException {
        String sql = "UPDATE compte SET solde = solde + ? WHERE id = ?";
        try (PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setDouble(1, montant);
            ps.setInt(2, id);
            if (ps.executeUpdate() != 1) {
                throw new SQLException("compte " + id + " introuvable");
            }
        }
    }

    public static boolean virement(int idSource, int idDestination, double montant) {
        try (Connection c = DBUtil.getConnection()) {
            c.setAutoCommit(false);
            try {
                retirer(c, idSource, montant);
                ajouter(c, idDestination, montant);
                c.commit();
                System.out.println("virement validé");
                return true;
            } catch (SQLException e) {
                c.rollback();
                System.out.println("virement annulé : " + e.getMessage());
                return false;
            } finally {
                c.setAutoCommit(true);
            }
        } catch (SQLException e) {
            System.err.println("erreur : " + e.getMessage());
            return false;
        }
    }

    public static void main(String[] args) {
        System.out.println("Soldes de départ :");
        afficherSoldes();

        System.out.println("\n1) 1 -> 2 : 300 (valide)");
        virement(1, 2, 300.0);
        afficherSoldes();

        System.out.println("\n2) 3 -> 1 : 200 (solde insuffisant)");
        virement(3, 1, 200.0);
        afficherSoldes();

        System.out.println("\n3) 1 -> 99 : 100.50 (compte inexistant : le débit est annulé aussi)");
        virement(1, 99, 100.50);
        afficherSoldes();
    }
}
