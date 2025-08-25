package main;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import dao.Gestion_Livre;
import dao.Cnx_Manager;
import model.Livre;

public class Main {
	public static void main(String[] args) {
        Gestion_Livre manager = new Gestion_Livre();
        Scanner sc= new Scanner(System.in);
        Scanner sc1= new Scanner(System.in);

        // 1. Créer un livre
        Livre livre = new Livre();
        System.out.println("introduit le titre du livre:");
        livre.setTitre(sc.nextLine());
        System.out.println("introduit le nom de l'auteur:");
        livre.setAuteur(sc.nextLine());
        System.out.println("introduit l'ISBN:");
        livre.setISBN(sc.nextLine());
        System.out.println("rentrer l'année de publication");
        livre.setAnn_pub(sc.nextInt());
        System.out.println("rentrer le genre du livre:");
        livre.setGenre(sc1.nextLine());

        // 2. Ajouter en DB
        manager.ajouterLivreDB(livre);

        // 3. Lire tous les livres
        List<Livre> livres = manager.getAllLivresDB();
        for (Livre l : livres) {
            System.out.println(l);
        }
    }
}