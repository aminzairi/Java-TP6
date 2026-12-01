package techstore;

public abstract class Personne {
    private String nom;
    private String prenom;

    public Personne(String nom, String prenom) {
        this.nom = nom;
        this.prenom = prenom;
    }

    public String getNom() { 
    	return nom; }
    public void setNom(String nom) { 
    	this.nom = nom; }
    public String getPrenom() { 
    	return prenom; }
    public void setPrenom(String prenom) { 
    	this.prenom = prenom; }

    public abstract String getRole();

    @Override
    public String toString() {
        return getRole() + " : " + prenom + " " + nom;
    }
}
