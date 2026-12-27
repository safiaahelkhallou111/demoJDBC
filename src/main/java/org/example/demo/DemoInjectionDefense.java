package org.example.demo;

import java.sql.SQLException;

public class DemoInjectionDefense {

    private static void essai(String libelle, String login, String pwd) throws SQLException {
        System.out.println("\n--- " + libelle + " : login='" + login + "', pwd='" + pwd + "'");
        System.out.println("Accès " + (LoginSecurise.login(login, pwd) ? "ACCORDÉ" : "refusé"));
    }

    public static void main(String[] args) throws SQLException {
        essai("Bon mot de passe", "admin", "Adm!n2026");
        essai("Mauvais mot de passe", "admin", "ghalat");
        essai("Même saisie piégée : condition toujours vraie", "admin", "' OR '1'='1");
        essai("Même saisie piégée : commentaire SQL", "admin'-- ", "nimporte");
    }
}
