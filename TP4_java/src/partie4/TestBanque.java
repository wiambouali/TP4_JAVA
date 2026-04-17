package partie4;
import partie1.Compte;
import partie2.CompteCourant;
import partie2.CompteEpargne;
import partie2.ComptePremium;
public class TestBanque {
    public static void main(String[] args) {

        Compte[] comptes = new Compte[4];

        comptes[0] = new CompteCourant("C001", "Ali", 1000, 500);
        comptes[1] = new CompteEpargne("E001", "Sara", 2000, 0.05);
        comptes[2] = new ComptePremium("P001", "Youssef", 3000, 1000);
        comptes[3] = new CompteCourant("C002", "Lina", 800, 300);
        for (Compte c : comptes) {
            c.deposer(200);
            c.retirer(600);
            c.afficher();
        }

        System.out.println("Comptes Epargne uniquement");
        for (Compte c : comptes) {
            if (c instanceof CompteEpargne) {
                c.afficher();
            }
        }

        System.out.println("Calcul d'interet pour les comptes epargne");
        for (Compte c : comptes) {
            if (c instanceof CompteEpargne) {
                CompteEpargne ce = (CompteEpargne) c;
                ce.calculerInteret();
                ce.afficher();
            }
        }

        System.out.println("=== Test du downcasting incorrect ===");
        Compte c = new CompteEpargne("E002", "Nadia", 1500, 0.04);

        if (c instanceof CompteCourant) {
            CompteCourant cc = (CompteCourant) c;
            cc.afficher();
        } else {
            System.out.println("Conversion impossible : ce compte n'est pas un CompteCourant.");
        }
    }
}