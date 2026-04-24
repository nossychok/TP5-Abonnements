package partie2;

import partie1.Abonnement;

public class AbonnementJeux extends Abonnement {
    private int nbJeuxInclus;
    private int heuresJeuParMois;

    public AbonnementJeux(String nom, double prixBase, int nbProfils, int nbJeuxInclus, int heuresJeuParMois) {
        super(nom, prixBase, nbProfils);
        this.nbJeuxInclus = nbJeuxInclus;
        this.heuresJeuParMois = heuresJeuParMois;
    }

    public double calculerCoutMensuel() {
        double total = getPrixBase();
        if (nbJeuxInclus > 50) total += 25;
        if (heuresJeuParMois > 40) total += 15;
        return total;
    }

    public int calculerScoreSatisfaction() {
        int score = 40;
        if (nbJeuxInclus >= 30) score += 20;
        if (heuresJeuParMois >= 20) score += 20;
        if (getNbProfils() >= 2) score += 10;
        return Math.min(score, 100);
    }
}
