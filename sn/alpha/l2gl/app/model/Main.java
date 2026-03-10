package sn.alpha.l2gl.app;

import sn.alpha.l2gl.app.model.*;

public class Main {
        public static void main(String[] args) {
            System.out.println("=== Test Q1 ===");
            testQ1();
            System.out.println("\n=== Test Q2 ===");
            testQ2();
            System.out.println("\n=== Test Q3 ===");
            testQ3();
            System.out.println("\n=== Test Q4 ===");
            testQ4();
        }

    // Q1
    static void testQ1() {
        // Cas valides
        Etudiant e1 = new Etudiant("Fatou Diallo", "fatou@ugb.sn", "2023-001");
        Enseignant ens1 = new Enseignant("Moussa Ndiaye", "moussa@ugb.sn", "SOM-042");
        System.out.println("Etudiant créé : " + e1);
        System.out.println("Enseignant créé : " + ens1);

        // Cas invalides — on attrape les exceptions attendues
        try {
            new Etudiant(null, "x@x.com", "2023-001");
        } catch (IllegalArgumentException ex) {
            System.out.println("Exception attendue (nom null) : " + ex.getMessage());
        }
        try {
            new Etudiant("Fatou", "emailSansArobase", "2023-001");
        } catch (IllegalArgumentException ex) {
            System.out.println("Exception attendue (email sans @) : " + ex.getMessage());
        }

    }

    // Q2
    static void testQ2() {
        Etudiant e = new Etudiant("Awa Sow", "awa@ugb.sn", "2022-099");


        Personne p = e;
        System.out.println("p.identite() via Personne ref → " + p.identite());



        System.out.println("e.identite(\"ETU\") via Etudiant ref → " + e.identite("ETU"));

    }

    // Q3

    static void testQ3() {
        Etudiant e = new Etudiant("Ibou Fall", "ibou@ugb.sn", "2024-011");
        Module m = new Module("L2-ALGO", "Algorithmique avancée");


        Affichable[] elements = { e, m };
        for (Affichable a : elements) {
            System.out.println(a.afficher());
        }

    }

    // Q4
    static void testQ4() {
        Etudiant e = new Etudiant("Mariama Ba", "mariama@ugb.sn", "2023-007");
        Module m = new Module("L2-POO", "Programmation Orientée Objet");

        Note n1 = new Note(e, m, 15.0);
        Note n2 = new Note(e, m, 8.5);
        Note n3 = new Note(e, m, 10.0);

        for (Note n : new Note[]{n1, n2, n3}) {
            System.out.println(n + " | validée=" + n.estValidee() + " | " + n.mention());
        }


        n2.setValeur(11.0);
        System.out.println("Après correction : " + n2);


        try {
            n1.setValeur(21.0);
        } catch (IllegalArgumentException ex) {
            System.out.println("Exception attendue (valeur > 20) : " + ex.getMessage());
        }


    }

    


}
