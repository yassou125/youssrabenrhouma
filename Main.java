import java.util.Date;

public class Main {
    public static void main(String[] args) {

        Produit p = new Produit();
        System.out.println("1. Produit vide créé:");
        p.afficher();


        Produit p1 = new Produit(1021, "Lait", "Delice");
        Produit p2 = new Produit(2510, "Yaourt", "Vitalait");
        Produit p3 = new Produit(3250, "Tomate", "Sicam", 1.200);

        System.out.println("2. Produits créés:");
        p1.afficher();
        p2.afficher();
        p3.afficher();


        System.out.println("3. Détails des produits:");
        p1.afficher();
        p2.afficher();
        p3.afficher();


        p1.setPrix(0.700);
        System.out.println("4. Lait après modification du prix:");
        p1.afficher();


        p.setId(4000);
        p.setLibelle("Fromage");
        p.setMarque("President");
        p.setPrix(2.500);

        p2.setPrix(0.800);

        System.out.println("5. Produits après complétion:");
        p.afficher();
        p2.afficher();


        System.out.println("6. Produits modifiés:");
        p.afficher();
        p2.afficher();
        p1.afficher();
        p3.afficher();


        System.out.println("7. Affichage avec toString():");
        System.out.println(p.toString());
        System.out.println(p1.toString());
        System.out.println(p2.toString());
        System.out.println(p3.toString());


        p1.setDateExpiration(new Date(2023, 11, 30));
        p2.setDateExpiration(new Date(2023, 11, 15));
        p3.setDateExpiration(new Date(2023, 10, 10));
        p.setDateExpiration(new Date(2024, 0, 31));

        System.out.println("8. Produits avec dates d'expiration:");
        p1.afficher();
        p2.afficher();
        p3.afficher();
        p.afficher();
    }
}

