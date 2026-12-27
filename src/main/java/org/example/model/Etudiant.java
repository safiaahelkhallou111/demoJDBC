package org.example.model;

public class Etudiant {
    private int id;
    private String nom;
    private String prenom;
    private int age;
    private String filiere;

    public Etudiant() {
    }

    public Etudiant(String nom, String prenom, int age, String filiere) {
        this.nom = nom;
        this.prenom = prenom;
        this.age = age;
        this.filiere = filiere;
    }

    public Etudiant(int id, String nom, String prenom, int age, String filiere) {
        this(nom, prenom, age, filiere);
        this.id = id;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public int getAge() { return age; }
    public String getFiliere() { return filiere; }

    public void setId(int id) { this.id = id; }
    public void setNom(String nom) { this.nom = nom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public void setAge(int age) { this.age = age; }
    public void setFiliere(String filiere) { this.filiere = filiere; }

    @Override
    public String toString() {
        return id + " | " + nom + " " + prenom + " | " + age + " ans | " + filiere;
    }
}
