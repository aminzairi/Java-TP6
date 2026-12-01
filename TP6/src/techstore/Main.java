package techstore;

import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static int compteurId = 1;

    private static String lireString(String msg) {
        System.out.print(msg);
        return sc.nextLine().trim();
    }

    private static int lireInt(String msg) {
        while (true) {
            try { return Integer.parseInt(lireString(msg)); }
            catch (NumberFormatException e) { System.out.println("Entier attendu."); }
        }
    }

    private static long lireLong(String msg) {
        while (true) {
            try { return Long.parseLong(lireString(msg)); }
            catch (NumberFormatException e) { System.out.println("Entier attendu."); }
        }
    }

    private static double lireDouble(String msg) {
        while (true) {
            try { return Double.parseDouble(lireString(msg).replace(',', '.')); }
            catch (NumberFormatException e) { System.out.println("Nombre attendu."); }
        }
    }

    private static SystemeExploitation lireOS() {
        SystemeExploitation[] v = SystemeExploitation.values();
        for (int i = 0; i < v.length; i++) System.out.println("  " + i + " : " + v[i]);
        while (true) {
            int c = lireInt("Système d'exploitation : ");
            if (c >= 0 && c < v.length) return v[c];
            System.out.println("Choix invalide.");
        }
    }

    public static void main(String[] args) {
        Stock stock = new Stock();
        Administrateur gerant = new Administrateur("Ben Ali", "Sami", stock);
        Client client = new Client("Trabelsi", "Amel");

        gerant.ajouterArticle(compteurId++, "Galaxy S", "MOB01", 1500, 5,
                6.1, "Exynos", 8, SystemeExploitation.Android, 50, 12, 2, 4000);
        gerant.ajouterArticle(compteurId++, "SSD 1To", "STO01", 220, 10, 1000);
        gerant.ajouterArticle(compteurId++, "Souris", "PER01", 35, 20, "Bluetooth", "sans fil");

        int choix;
        do {
            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("0 : Gérant\n1 : Client\n2 : Quitter");
            choix = lireInt("Votre choix : ");
            switch (choix) {
                case 0: menuGerant(gerant); break;
                case 1: menuClient(client, stock); break;
                case 2: System.out.println("Au revoir !"); break;
                default: System.out.println("Choix invalide.");
            }
        } while (choix != 2);
    }

    private static void menuGerant(Administrateur gerant) {
        int choix;
        do {
            System.out.println("\n--- Espace gérant ---");
            System.out.println("0 : Ajouter un article");
            System.out.println("1 : Modifier un article");
            System.out.println("2 : Supprimer un article");
            System.out.println("3 : Afficher le stock");
            System.out.println("4 : Afficher mon identité et mon stock");
            System.out.println("5 : Quitter");
            choix = lireInt("Votre choix : ");
            switch (choix) {
                case 0: ajouterArticleGerant(gerant); break;
                case 1:
                    String ref = lireString("Référence : ");
                    String nom = lireString("Nouveau nom : ");
                    double prix = lireDouble("Nouveau prix : ");
                    int q = lireInt("Nouvelle quantité : ");
                    System.out.println(gerant.modifierArticle(ref, nom, prix, q)
                            ? "Article modifié." : "Référence introuvable.");
                    break;
                case 2:
                    System.out.println(gerant.supprimerArticle(lireString("Référence : "))
                            ? "Article supprimé." : "Référence introuvable.");
                    break;
                case 3: gerant.afficherStock(); break;
                case 4: System.out.println(gerant); break;
                case 5: break;
                default: System.out.println("Choix invalide.");
            }
        } while (choix != 5);
    }

    private static void ajouterArticleGerant(Administrateur g) {
        System.out.println("Catégorie : 0 Mobile | 1 PC bureau | 2 PC portable | 3 Stockage | 4 Périphérique");
        int cat = lireInt("Catégorie : ");
        if (cat < 0 || cat > 4) { System.out.println("Catégorie invalide."); return; }

        String nom = lireString("Nom : ");
        String ref = lireString("Référence : ");
        double prix = lireDouble("Prix (TND) : ");
        int qte = lireInt("Quantité : ");
        int id = compteurId++;

        switch (cat) {
            case 0: {
                double res = lireDouble("Résolution écran : ");
                String proc = lireString("Processeur : ");
                long ram = lireLong("RAM (Go) : ");
                SystemeExploitation os = lireOS();
                double ar = lireDouble("Appareil photo arrière (MP) : ");
                double av = lireDouble("Appareil photo frontal (MP) : ");
                int sim = lireInt("Nombre de SIM : ");
                long bat = lireLong("Batterie (mAh) : ");
                g.ajouterArticle(id, nom, ref, prix, qte, res, proc, ram, os, ar, av, sim, bat);
                break;
            }
            case 1: case 2: {
                double res = lireDouble("Résolution écran : ");
                String proc = lireString("Processeur : ");
                long ram = lireLong("RAM (Go) : ");
                SystemeExploitation os = lireOS();
                long dd = lireLong("Disque dur (Go) : ");
                String gpu = lireString("Carte graphique : ");
                if (cat == 1) {
                    String alim = lireString("Alimentation : ");
                    g.ajouterArticle(id, nom, ref, prix, qte, res, proc, ram, os, dd, gpu, alim);
                } else {
                    long bat = lireLong("Capacité batterie : ");
                    g.ajouterArticle(id, nom, ref, prix, qte, res, proc, ram, os, dd, gpu, bat);
                }
                break;
            }
            case 3:
                g.ajouterArticle(id, nom, ref, prix, qte, lireInt("Capacité (Go) : "));
                break;
            case 4: {
                String tech = lireString("Technologie de connexion : ");
                String itf = lireString("Interface avec l'ordinateur : ");
                g.ajouterArticle(id, nom, ref, prix, qte, tech, itf);
                break;
            }
        }
        System.out.println("Article ajouté au stock.");
    }

    // ---------- Menu client ----------
    private static void menuClient(Client client, Stock stock) {
        System.out.println("\nBonjour cher/chère client(e)");
        int choix;
        do {
            System.out.println("\n0 : Ajouter un article au panier");
            System.out.println("1 : Consulter mon panier");
            System.out.println("2 : Consulter les articles en stock");
            System.out.println("3 : Mettre à jour la quantité d'un article dans le panier");
            System.out.println("4 : Supprimer un article du panier");
            System.out.println("5 : Finaliser la commande");
            System.out.println("6 : Annuler la commande");
            System.out.println("7 : Quitter");
            choix = lireInt("Votre choix : ");
            switch (choix) {
                case 0:
                    client.ajouterAuPanier(stock, lireString("Référence : "), lireInt("Quantité : "));
                    break;
                case 1: client.afficherMonPanier(); break;
                case 2:
                    int ordre = lireInt("0 : prix croissant, 1 : prix décroissant : ");
                    if (ordre == 0) client.afficherStockCroissant(stock);
                    else client.afficherStockDecroissant(stock);
                    break;
                case 3:
                    client.mettreAjourQuantite(lireString("Référence : "), lireInt("Nouvelle quantité : "));
                    break;
                case 4: client.supprimerArticle(lireString("Référence : ")); break;
                case 5: client.finaliserCommande(stock); break;
                case 6: client.annulerCommande(); break;
                case 7: break;
                default: System.out.println("Choix invalide.");
            }
        } while (choix != 7);
    }
}
