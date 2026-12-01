package techstore;

public class Administrateur extends Personne {
    private Stock stock;

    public Administrateur(String nom, String prenom) {
        super(nom, prenom);
        this.stock = new Stock();
    }

    public Administrateur(String nom, String prenom, Stock stock) {
        super(nom, prenom);
        this.stock = stock;
    }

    @Override
    public String getRole() { return "Administrateur"; }

    public Stock getStock() { return stock; }
    public void setStock(Stock stock) { this.stock = stock; }

    public void ajouterArticle(Article a, int quantite) {
        stock.ajouter(a, quantite);
    }

    public void ajouterArticle(int id, String nom, String ref, double prix, int quantite,
            double resolutionEcran, String processeur, long ram, SystemeExploitation os,
            double photoAr, double photoAv, int nbSim, long batterie) {
        stock.ajouter(new Mobile(id, nom, ref, prix, resolutionEcran, processeur, ram, os,
                photoAr, photoAv, nbSim, batterie), quantite);
    }

    public void ajouterArticle(int id, String nom, String ref, double prix, int quantite,
            double resolutionEcran, String processeur, long ram, SystemeExploitation os,
            long disqueDur, String carteGraphique, String alimentation) {
        stock.ajouter(new OrdinateurDeBureau(id, nom, ref, prix, resolutionEcran, processeur,
                ram, os, disqueDur, carteGraphique, alimentation), quantite);
    }

    public void ajouterArticle(int id, String nom, String ref, double prix, int quantite,
            double resolutionEcran, String processeur, long ram, SystemeExploitation os,
            long disqueDur, String carteGraphique, long capaciteBatterie) {
        stock.ajouter(new OrdinateurPortable(id, nom, ref, prix, resolutionEcran, processeur,
                ram, os, disqueDur, carteGraphique, capaciteBatterie), quantite);
    }

    public void ajouterArticle(int id, String nom, String ref, double prix, int quantite,
            int capacite) {
        stock.ajouter(new ComposantStockage(id, nom, ref, prix, capacite), quantite);
    }

    public void ajouterArticle(int id, String nom, String ref, double prix, int quantite,
            String technologieConnexion, String interfaceOrdinateur) {
        stock.ajouter(new Peripheriques(id, nom, ref, prix, technologieConnexion,
                interfaceOrdinateur), quantite);
    }

    public boolean modifierArticle(String reference, String nom, double prix, int quantite) {
        return stock.modifier(reference, nom, prix, quantite);
    }

    public boolean supprimerArticle(String reference) {
        return stock.supprimer(reference);
    }

    public void afficherStock() {
        System.out.println(stock);
    }

    @Override
    public String toString() {
        return super.toString() + "\nStock :\n" + stock;
    }
}
