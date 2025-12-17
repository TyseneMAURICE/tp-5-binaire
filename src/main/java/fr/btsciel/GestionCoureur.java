package fr.btsciel;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Comparator;

public class GestionCoureur {
    private static final ArrayList<Coureur> coureurs = new ArrayList<>();
    ObjectOutputStream oos;
    ObjectInputStream ois;
    private static final Path fichier = Paths.get("course.bin");


    public static ArrayList<Coureur> getCoureurs() {
        return coureurs;
    }

    public GestionCoureur() throws IOException, ClassNotFoundException {
        lectureFichier();
    }

    private void lectureFichier() throws IOException, ClassNotFoundException {
            if (!Files.exists(fichier)) {
                System.out.println("Fichier introuvable");
                return;
            }

            try (ObjectInputStream ois = new ObjectInputStream(Files.newInputStream(fichier))) {
                coureurs.clear();
                coureurs.addAll((ArrayList<Coureur>) ois.readObject());
            } catch (IOException | ClassNotFoundException e) {
                System.out.println("Impossible de lire le fichier");
            }


//        ObjectInputStream ois = new ObjectInputStream(Files.newInputStream(fichier));
//        if (Files.exists(fichier)) {
//            do {
//                Coureur coureur = (Coureur) ois.readObject();
//                coureurs.add(coureur);
//                initCoureurs.add(coureur);
//            } while (true);
//        }
    }

    public void triDuPrenom() {
        coureurs.sort(Comparator.comparing(Coureur::getPrenom));
    }
    public void triDuPrenomDecroissant() {
        coureurs.sort(Comparator.comparing(Coureur::getPrenom).reversed());
    }

    public void triDuNom() {
        coureurs.sort(Comparator.comparing(Coureur::getNom));
    }
    public void triDuNomDecroissant() {
        coureurs.sort(Comparator.comparing(Coureur::getNom).reversed());
    }

    public void triClassement() {
        coureurs.sort(Comparator.comparing(Coureur::getCategorie));
    }
    public void triClassementDecroissant() {
        coureurs.sort(Comparator.comparing(Coureur::getCategorie).reversed());
    }



    public void ajoutCoureur(String nom, String prenom, int genre, int categorie, int lt) {
        Genre genre1 = Genre.values()[genre];
        Categorie categorie1 = Categorie.values()[categorie];
        LocalTime lt1 = LocalTime.ofSecondOfDay(lt);
        Coureur c1 = new Coureur(nom, prenom, genre1, categorie1, lt1);
        coureurs.add(c1);
    }

    public void sauvegardeCoureur() throws IOException {

        //écrase le fichier pour le remplacer avec les nouvelles modifications
        oos  =  new ObjectOutputStream(Files.newOutputStream(fichier));
        oos.writeObject(coureurs);
        oos.close();
    }


    public boolean supprimerCoureur(int indiceCoureur) throws IOException {

        int CoureurSupprimer = indiceCoureur - 1;
        if (CoureurSupprimer < 0 || CoureurSupprimer >= coureurs.size()) {
            return false; //si le numéro est invalide
        }
        coureurs.remove(CoureurSupprimer);
        return true;
    }



    public boolean modifierCoureur(int num,int parametreModifier,int nouveauGenre,String nouveauNom, String nouveauPrenom, int nouvelleCategorie, int nouveauTemps) {
        int index = num - 1;

        if (index < 0 || index >= coureurs.size()) {
            return false;
        }
        Coureur c = coureurs.get(index);
        switch (parametreModifier) {
            case 1:
                Genre genre = Genre.values()[nouveauGenre];
                c.setGenre(genre);
                break;
            case 2:
                c.setNom(nouveauNom);
                break;
            case 3:
                c.setPrenom(nouveauPrenom);
                break;
            case 4:
                c.setCategorie(Categorie.values()[nouvelleCategorie]);
                break;
            case 5:
                c.setTemps(LocalTime.ofSecondOfDay(nouveauTemps));
                break;

        }
        return true;
    }
}
