package heritage;

public class TestHeritage {
    public static void main(String[] args) {
        Adulte a1 = new Adulte("Amine", 35, "20123456", "Ingénieur");
        a1.afficherIdentite();                       // Partie 3.2
        Enfant e1 = new Enfant("Sami", 10, "20123457", "École primaire");
        Bebe b1 = new Bebe("Lina", 1, "20123458", true);

        System.out.println(a1);
        System.out.println(e1);
        System.out.println(b1);

        System.out.println(a1.getNom());             // question 20
        System.out.println(a1.getTelephone());

        // Partie 3.3 : énumération
        TypePersonne type = TypePersonne.ADULTE;
        System.out.println(type);
        for (TypePersonne t : TypePersonne.values()) {
            System.out.println(t);
        }
    }
}
