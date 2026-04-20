/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestionecole;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;


/**
 *
 * @author HP
 */
public class Main {
    
    public static void main(String[] args) {

        ArrayList<Eleves> eleves = new ArrayList<>();
        HashMap<String, Eleves> recherche = new HashMap<>();

        Scanner sc = new Scanner(System.in);
        int choix;

        do {
            System.out.println("\n GESTION ECOLE ");
            System.out.println("1. Ajouter eleve");
            System.out.println("2. Afficher eleves");
            System.out.println("3. Rechercher eleve (matricule)");
            System.out.println("4. Supprimer eleve (matricule)");
            System.out.println("0. Quitter");
            System.out.print("Choix : ");

            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {

                case 1:
                    System.out.print("Matricule : ");
                    String mat = sc.nextLine();

                    System.out.print("Nom : ");
                    String nom = sc.nextLine();

                    System.out.print("Classe : ");
                    String classe = sc.nextLine();

                    Eleves s = new Eleves(mat, nom, classe);

                    eleves.add(s);
                    recherche.put(mat, s);

                    System.out.println("Élève ajouté ");
                    break;

                case 2:
                    System.out.println("\n  Liste des eleves ");
                    for (Eleves st : eleves) {
                        System.out.println(st);
                    }
                    break;

                case 3:
                    System.out.print("Matricule à rechercher : ");
                    String m = sc.nextLine();

                    if (recherche.containsKey(m)) {
                        System.out.println(recherche.get(m));
                    } else {
                        System.out.println("Eleve introuvable ");
                    }
                    break;

                case 4:
                    System.out.print("Matricule à supprimer : ");
                    String sup = sc.nextLine();

                    if (recherche.containsKey(sup)) {
                        Eleves st = recherche.get(sup);

                        eleves.remove(st);
                        recherche.remove(sup);

                        System.out.println("Eleve supprimé ");
                    } else {
                        System.out.println("Matricule inexistant ");
                    }
                    break;

                case 0:
                    System.out.println("Fin du programme ");
                    break;

                default:
                    System.out.println("Choix invalide ");
            }

        } while (choix != 0);
    }
}