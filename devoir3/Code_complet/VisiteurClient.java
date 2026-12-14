
package application;

import aerien.Vol;
import ferroviaire.TrajetFerroviaire;
import naval.Croisiere;
import transport.ITypeSection;
import transport.Voyage;

public class VisiteurClient extends VisiteurAffichage {

    private ITypeSection typeSection;

    public VisiteurClient(ITypeSection t) {
        this.typeSection = java.util.Objects.requireNonNull(t);
    }

    @Override
    public String visiter(Vol v) {
        return formater(v, parcours(v));
    }

    @Override
    public String visiter(TrajetFerroviaire t) {
        return formater(t, parcours(t));
    }

    @Override
    public String visiter(Croisiere c) {
        return formater(c, parcours(c));
    }

    @Override
    protected String formaterSections(Voyage v) {

        return "|" + prix(v.getCompagnie().getPrix(typeSection))
                + "|" + typeSection.getCode()
                + v.getNbUnitesLibres(typeSection);
    }
}
