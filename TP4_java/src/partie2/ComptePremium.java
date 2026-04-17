package partie2;
import partie1.Compte;
public class ComptePremium extends Compte {
    private double plafondRetrait;

    public ComptePremium(String numero, String titulaire, double solde, double plafondRetrait) {
        super(numero, titulaire, solde);
        this.plafondRetrait = plafondRetrait;
    }

    public double getPlafondRetrait() {
        return plafondRetrait;
    }

    public void setPlafondRetrait(double plafondRetrait) {
        this.plafondRetrait = plafondRetrait;
    }

    @Override
    public void retirer(double montant) {
        if (montant > plafondRetrait) {
            System.out.println("Retrait refuse : montant superieur au plafond autorise.");
        } else if (montant > 0 && solde >= montant) {
            solde -= montant;
            System.out.println("Retrait de " + montant + " effectue.");
        } else {
            System.out.println("Retrait impossible : solde insuffisant ou montant invalide.");
        }
    }

    @Override
    public void afficher() {
        super.afficher();
        System.out.println("Plafond de retrait : " + plafondRetrait);
    }
}