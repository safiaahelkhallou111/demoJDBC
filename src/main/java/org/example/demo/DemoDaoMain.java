package org.example.demo;

import org.example.dao.EtudiantDaoImpl;
import org.example.model.Etudiant;

import java.util.List;
import java.util.Scanner;

public class DemoDaoMain {
    public static void main(String[] args) {
        EtudiantDaoImpl dao = new EtudiantDaoImpl();
        Scanner sc = new Scanner(System.in);
        int choix;
        do {
            System.out.println("\n1. Lister  2. Ajouter  3. Modifier l'âge  4. Supprimer  0. Quitter");
            System.out.print("Choix : ");
            try {
                choix = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                choix = -1;
            }
            switch (choix) {
                case 1 -> {
                    List<Etudiant> liste = dao.getAll();
                    if (liste.isEmpty()) {
                        System.out.println("Aucun étudiant.");
                    }
                    liste.forEach(System.out::println);
                }
                case 2 -> {
                    System.out.print("Nom : ");
                    String nom = sc.nextLine();
                    System.out.print("Prénom : ");
                    String prenom = sc.nextLine();
                    System.out.print("Age : ");
                    int age = Integer.parseInt(sc.nextLine().trim());
                    System.out.print("Filière : ");
                    String filiere = sc.nextLine();
                    Etudiant e = dao.save(new Etudiant(nom, prenom, age, filiere));
                    if (e != null) {
                        System.out.println("Étudiant ajouté, id généré : " + e.getId());
                    } else {
                        System.out.println("Échec de l'ajout.");
                    }
                }
                case 3 -> {
                    System.out.print("id : ");
                    Etudiant e = dao.findById(Integer.parseInt(sc.nextLine().trim()));
                    if (e == null) {
                        System.out.println("Étudiant introuvable.");
                    } else {
                        System.out.println("Actuel : " + e);
                        System.out.print("Nouvel âge : ");
                        e.setAge(Integer.parseInt(sc.nextLine().trim()));
                        dao.update(e);
                    }
                }
                case 4 -> {
                    System.out.print("id : ");
                    Etudiant e = dao.findById(Integer.parseInt(sc.nextLine().trim()));
                    if (e == null) {
                        System.out.println("Étudiant introuvable.");
                    } else {
                        dao.remove(e);
                    }
                }
                case 0 -> System.out.println("Au revoir !");
                default -> System.out.println("Choix invalide.");
            }
        } while (choix != 0);
    }
}
