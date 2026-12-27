package org.example.demo;

import java.sql.SQLException;

public class DemoInjectionAttaque {

    private static void essai(String libelle, String login, String pwd) throws SQLException {
        System.out.println("\n--- " + libelle + " : login='" + login + "', pwd='" + pwd + "'");
        System.out.println("Accès " + (LoginVulnerable.login(login, pwd) ? "ACCORDÉ" : "refusé"));
    }

    public static void main(String[] args) throws SQLException {
        essai("Bon mot de passe", "admin", "Adm!n2026");
        essai("Mauvais mot de passe", "admin", "ghalat");
        essai("Attaque : condition toujours vraie", "admin", "' OR '1'='1");
        essai("Attaque : commentaire SQL", "admin'-- ", "nimporte");
    }
}
