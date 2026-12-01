package techstore;

public class Mobile extends AppareilInformatique {
    private double appareilPhotoArriere;
    private double appareilPhotoFrontal;
    private int nbSim;
    private long capaciteBatterie;

    public Mobile(int id, String nom, String reference, double prix,
            double resolutionEcran, String processeur, long ram,
            SystemeExploitation systemeExploitation,
            double appareilPhotoArriere, double appareilPhotoFrontal,
            int nbSim, long capaciteBatterie) {
        super(id, nom, reference, prix, resolutionEcran, processeur, ram, systemeExploitation);
        this.appareilPhotoArriere = appareilPhotoArriere;
        this.appareilPhotoFrontal = appareilPhotoFrontal;
        this.nbSim = nbSim;
        this.capaciteBatterie = capaciteBatterie;
    }

    @Override
    public int garantirAppareil() { return getPrix() > 1000 ? 2 : 1; }

    public double getAppareilPhotoArriere() { return appareilPhotoArriere; }
    public void setAppareilPhotoArriere(double a) { this.appareilPhotoArriere = a; }
    public double getAppareilPhotoFrontal() { return appareilPhotoFrontal; }
    public void setAppareilPhotoFrontal(double a) { this.appareilPhotoFrontal = a; }
    public int getNbSim() { return nbSim; }
    public void setNbSim(int n) { this.nbSim = n; }
    public long getCapaciteBatterie() { return capaciteBatterie; }
    public void setCapaciteBatterie(long c) { this.capaciteBatterie = c; }

    @Override
    public String toString() {
        return "Mobile " + super.toString() + ", photo AR=" + appareilPhotoArriere
                + " MP, photo AV=" + appareilPhotoFrontal + " MP, SIM=" + nbSim
                + ", batterie=" + capaciteBatterie + " mAh";
    }
}
