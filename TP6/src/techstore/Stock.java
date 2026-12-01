package techstore;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Stock {
    private ArrayList<Element> articleList;

    public Stock() {
        this.articleList = new ArrayList<>();
    }

    public ArrayList<Element> getArticleList() { return articleList; }
    public int getArticleNb() { return articleList.size(); }

    public Element trouver(String reference) {
        for (Element e : articleList)
            if (e.getReferenceArticle().equalsIgnoreCase(reference))
                return e;
        return null;
    }

    public void ajouter(Article article, int quantite) {
        Element e = trouver(article.getReference());
        if (e != null)
            e.setQuantite(e.getQuantite() + quantite);
        else
            articleList.add(new Element(article, quantite));
    }

    public boolean modifier(String reference, String nom, double prix, int quantite) {
        Element e = trouver(reference);
        if (e == null) return false;
        e.getArticle().setNom(nom);
        e.getArticle().setPrix(prix);
        e.setQuantite(quantite);
        return true;
    }

    public boolean supprimer(String reference) {
        Element e = trouver(reference);
        return e != null && articleList.remove(e);
    }

    public String toString(Element[] articleTable) {
        String articleDescription = "";
        for (int i = 0; i < articleTable.length; i++)
            articleDescription += articleTable[i].toString() + "\n";
        return articleDescription;
    }

    public Element[] filtrerPrix() {
        Element[] articleTable = new Element[getArticleNb()];
        for (int i = 0; i < getArticleNb(); i++)
            articleTable[i] = articleList.get(i);
        Arrays.sort(articleTable, new SortbyPrice());
        return articleTable;
    }

    public void afficherCroissant() {
        Element[] articleTable = filtrerPrix();
        System.out.println(toString(articleTable));
    }

    public void afficherDecroissant() {
        Element[] articleTable = filtrerPrix();
        Arrays.sort(articleTable, Collections.reverseOrder(new SortbyPrice()));
        System.out.println(toString(articleTable));
    }

    @Override
    public String toString() {
        if (articleList.isEmpty()) return "(stock vide)\n";
        StringBuilder sb = new StringBuilder();
        for (Element e : articleList)
            sb.append(e).append("\n");
        return sb.toString();
    }
}
