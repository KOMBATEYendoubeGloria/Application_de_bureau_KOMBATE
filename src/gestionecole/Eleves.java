/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestionecole;

/**
 *
 * @author HP
 */
public class Eleves {

    private String matricule;
    private String nom;
    private String classe;

    public Eleves(String matricule, String nom, String classe) {
        this.matricule = matricule;
        this.nom = nom;
        this.classe = classe;
    }

    public String getMatricule() {
        return matricule;
    }

    public String getNom() {
        return nom;
    }

    public String getClasse() {
        return classe;
    }

    @Override
    public String toString() {
        return "Matricule: " + matricule +
               " | Nom: " + nom +
               " | Classe: " + classe;
    }
}