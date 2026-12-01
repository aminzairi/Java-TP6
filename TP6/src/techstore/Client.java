package techstore;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Client extends Personne {
    private ArrayList<Element> panier;
    private static int idFacture = 0;

    public Client(String nom, String prenom, ArrayList<Element> panier) {
        super(nom, prenom);
        this.panier = panier;
    }

    public Client(String nom, String prenom) {
        this(nom, prenom, new ArrayList<Element>());
    }

    @Override
    public String getRole() { return "Client"; }

    public ArrayList<Element> getPanier() { return panier; }
    public void setPanier(ArrayList<Element> panier) { this.panier = panier; }

    public Element trouverArticle(String reference) {
        for (Element e : panier)
            if (e.getReferenceArticle().equalsIgnoreCase(reference))
                return e;
        return null;
    }

    public void ajouterAuPanier(Stock stock, String reference, int quantite) {
        if (quantite <= 0) {
            System.out.println("Quantité invalide.");
            return;
        }
        Element enStock = stock.trouver(reference);
        if (enStock == null) {
            System.out.println("Article introuvable en stock : " + reference);
            return;
        }
        Element dansPanier = trouverArticle(reference);
        int deja = (dansPanier == null) ? 0 : dansPanier.getQuantite();
        if (deja + quantite > enStock.getQuantite()) {
            System.out.println("Stock insuffisant (disponible : " + enStock.getQuantite()
                    + ", déjà dans le panier : " + deja + ").");
            return;
        }
        if (dansPanier != null)
            dansPanier.setQuantite(deja + quantite);
        else
            panier.add(new Element(enStock.getArticle(), quantite));
        System.out.println("Article ajouté au panier.");
    }

    public void mettreAjourQuantite(String reference, int nouvelleQuantite) {
        Element e = trouverArticle(reference);
        if (e == null) {
            System.out.println("Article absent du panier.");
        } else if (nouvelleQuantite <= 0) {
            System.out.println("Quantité invalide (utilisez la suppression).");
        } else {
            e.setQuantite(nouvelleQuantite);
            System.out.println("Quantité mise à jour.");
        }
    }

    public void supprimerArticle(String reference) {
        Element e = trouverArticle(reference);
        if (e == null)
            System.out.println("Article absent du panier.");
        else {
            panier.remove(e);
            System.out.println("Article supprimé du panier.");
        }
    }

    public void annulerCommande() {
        panier.clear();
        System.out.println("Commande annulée, panier vidé.");
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(super.toString()).append("\nPanier :\n");
        if (panier.isEmpty()) sb.append("(panier vide)\n");
        for (Element e : panier) sb.append(e).append("\n");
        return sb.toString();
    }

    public void afficherMonPanier() {
        System.out.println(this);
    }

    public void afficherStockCroissant(Stock stock) {
        stock.afficherCroissant();
    }

    public void afficherStockDecroissant(Stock stock) {
        stock.afficherDecroissant();
    }

    public void finaliserCommande(Stock stock) {
        if (panier.isEmpty()) {
            System.out.println("Le panier est vide.");
            return;
        }
        for (Element e : panier) {
            Element s = stock.trouver(e.getReferenceArticle());
            if (s == null || s.getQuantite() < e.getQuantite()) {
                System.out.println("Stock insuffisant pour " + e.getReferenceArticle()
                        + ". Mettez à jour votre panier.");
                return;
            }
        }
        double total = genererFacture();
        System.out.println("Total de l'achat : " + total + " TND");

        for (Element e : panier) {
            Element s = stock.trouver(e.getReferenceArticle());
            s.setQuantite(s.getQuantite() - e.getQuantite());
            if (s.getQuantite() == 0)
                stock.supprimer(s.getReferenceArticle());
        }
        panier.clear();
    }

    double genererFacture() {
        double total = 0;
        String facture = "Article\tQuantite\tPrix unitaire\n";
        File dossier = new File("factures");
        dossier.mkdirs();
        String file = new File(dossier,
                "Facture_" + idFacture + "_" + System.currentTimeMillis() + ".txt").getPath();

        for (Element e : getPanier()) {
            total += e.getPrixArticle() * e.getQuantite();
            facture += e.getReferenceArticle()
                    + "\t\t\t" + e.getQuantite()
                    + "\t\t\t" + e.getPrixArticle() + "\n";
        }
        facture += "\n------------------------------\n"
                + "\t\tTotal:\t" + total;

        try (BufferedWriter br = new BufferedWriter(new FileWriter(file))) {
            br.write("Client : " + getPrenom() + " " + getNom() + "\n\n");
            br.write(facture + "\n\n");
            System.out.println("Facture enregistrée : " + file);
        } catch (IOException e) {
            e.printStackTrace();
        }
        idFacture++;
        return total;
    }
}
