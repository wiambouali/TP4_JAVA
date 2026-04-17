package partie2;
import partie1.Compte;
public class CompteEpargne extends Compte {
    private double tauxInteret;
    public CompteEpargne(String numero, String titulaire, double solde, double tauxInteret) {
        super(numero, titulaire, solde);
        this.tauxInteret = tauxInteret;
    }

    public double getTauxInteret() {
        return tauxInteret;
    }

    public void setTauxInteret(double tauxInteret) {
        this.tauxInteret = tauxInteret;
    }

    public void calculerInteret() {
        double interet = solde * tauxInteret;
        solde += interet;
        System.out.println("Interet ajoute : " + interet);
    }
    @Override
    public void retirer(double montant) {
        if (montant > 0 && solde >= montant) {
            solde -= montant;
            System.out.println("Retrait de " + montant + " effectue.");
        } else {
            System.out.println("Retrait interdit : solde insuffisant.");
        }
    }
    @Override
    public void afficher() {
        super.afficher();
        System.out.println("Taux d'interet : " + tauxInteret);
    }
}