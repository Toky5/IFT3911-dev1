package application;

import transport.Voyage;
import transport.VisiteurVoyage;
import java.util.Locale;
import aerien.Vol;
import ferroviaire.TrajetFerroviaire;
import naval.Croisiere;
import java.util.stream.Collectors;

public abstract class VisiteurAffichage implements VisiteurVoyage {

    protected final String formater(Voyage v, String parcours) {
        return formaterEntete(v, parcours) + formaterSections(v);
    }

    protected String formaterEntete(Voyage v, String parcours) {
        return parcours + ":[" + v.getCompagnie().getCode() + "]"
                + v.getNumero()
                + "(" + v.getDepart().formater("yyyy.MM.dd:HH.mm")
                + "-" + v.getArrivee().formater("yyyy.MM.dd:HH:mm")
                + ")";
    }

    protected abstract String formaterSections(Voyage v);

    protected static String prix(double montant) {
        return String.format(Locale.ROOT, "%.2f", montant);
    }

    protected static String parcours(Vol v) {
        return v.getOrigine().getCode()
                + "-" + v.getDestination().getCode();
    }

    protected static String parcours(TrajetFerroviaire t) {
        return t.getArrets().stream()
                .map(a -> a.getGare().getCode())
                .collect(Collectors.joining("-"));
    }

    protected static String parcours(Croisiere c) {
        return c.getEscales().stream()
                .map(e -> e.getPort().getCode())
                .collect(Collectors.joining("-"));
    }
}
