package application;

import aerien.Vol;
import aerien.SectionAvion;
import ferroviaire.TrajetFerroviaire;
import ferroviaire.SectionTrain;
import naval.Croisiere;
import transport.Voyage;
import transport.Section;

public class VisiteurAdministratif extends VisiteurAffichage {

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

        StringBuilder texte = new StringBuilder();

        for (Section s : v.getVehicule().getSections()) {

            String code = String.valueOf(s.getType().getCode());

            if (s instanceof SectionAvion) {
                code += ((SectionAvion) s).getDisposition().name();
            }

            if (s instanceof SectionTrain) {
                code += ((SectionTrain) s).getDisposition().name();
            }

            int total = s.getUnites().size();

            int reservees =
                    total - v.getNbUnitesLibres(s.getType());

            texte.append('|')
                 .append(code)
                 .append('(')
                 .append(reservees)
                 .append('/')
                 .append(total)
                 .append(')')
                 .append(prix(v.getCompagnie().getPrix(s.getType())));
        }

        return texte.toString();
    }
}
