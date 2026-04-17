package partie2;
import partie1.Compte;
public class CompteCourant extends Compte {
    private double decouvertAutorise;
    public CompteCourant(String numero, String titulaire, double solde, double decouvertAutorise) {
        super(numero, titulaire, solde);
        this.decouvertAutorise = decouvertAutorise;
    }
    public double getDecouvertAutorise() {
        return decouvertAutorise;
    }
    public void setDecouvertAutorise(double decouvertAutorise) {
        this.decouvertAutorise = decouvertAutorise;
    }
    @Override
    public void retirer(double montant) {
        if (montant > 0 && solde + decouvertAutorise >= montant) {
            solde -= montant;
            System.out.println("Retrait de " + montant + " effectue avec gestion du decouvert.");
        } else {
            System.out.println("Retrait impossible : depassement du decouvert autorise.");
        }
    }

    @Override
    public void afficher() {
        super.afficher();
        System.out.println("Decouvert autorise : " + decouvertAutorise);
    }
}