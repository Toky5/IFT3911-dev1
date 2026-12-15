package configuration;

import java.util.ArrayList;
import java.util.List;
import aerien.*;
import ferroviaire.*;
import naval.*;
import transport.*;
import commun.Priorite;
import attribution.AttributionParPriorite;
import attribution.AttributionPremiereLibre;
import reservation.Reservation;

public class Lanceur {

    public static List<Voyage> creerDonneesInitiales() {
        List<Voyage> voyages = new ArrayList<>();

        FabriqueTransport[] fabriques = {
            FabriqueAerienne.getInstance(),
            FabriqueFerroviaire.getInstance(),
            FabriqueNavale.getInstance()
        };

        String[] prefixes = {"VOL", "TRAIN", "CROISIERE"};
        String[] noms = {"Air Demo", "Rail Demo", "Croisieres Demo"};

        for (int mode = 0; mode < fabriques.length; mode++) {
            FabriqueTransport fabrique = fabriques[mode];
            Compagnie compagnie = fabrique.creerCompagnie(
                prefixes[mode], noms[mode]
            );
            Vehicule vehicule = fabrique.creerVehicule(
                compagnie, prefixes[mode] + "-V1"
            );

            Section section;

            if (mode == 0) {
                section = new SectionAvion(TypeSectionAvion.E);
            } else if (mode == 1) {
                section = new SectionTrain(TypeSectionTrain.E);
            } else {
                section = new SectionPaquebot(TypeSectionPaquebot.I);
            }

            if (mode < 2) {
                section.ajouterUnite(new Siege(1, 'B', false, false));
                section.ajouterUnite(new Siege(1, 'A', true, false));
                section.ajouterUnite(new Siege(1, 'C', false, true));
            } else {
                section.ajouterUnite(new Cabine());
                section.ajouterUnite(new Cabine());
                section.ajouterUnite(new Cabine());
            }

            vehicule.ajouterSection(section);

            for (int i = 1; i <= 3; i++) {
                int jour = 19 + i;

                Voyage voyage = fabrique.creerVoyage(
                    vehicule,
                    prefixes[mode] + "-" + i,
                    "2026-12-" + jour + "T09:00",
                    "2026-12-" + jour + "T18:00"
                );

                voyage.setStrategie(new AttributionParPriorite());
                voyages.add(voyage);
            }
        }

        return voyages;
    }

    public static void main(String[] args) {
        List<Voyage> voyages = creerDonneesInitiales();

        for (Voyage voyage : voyages) {
            ITypeSection type = voyage.getVehicule()
                .getSections().get(0).getType();

            System.out.println(
                voyage.getNumero() + " | "
                + voyage.getClass().getSimpleName() + " | "
                + voyage.getCompagnie().getNom() + " | "
                + voyage.getNbUnitesLibres(type) + " unites libres"
            );
        }

        verifier(voyages.size() == 9, "Neuf voyages crees");

        verifier(
            FabriqueAerienne.getInstance() == FabriqueAerienne.getInstance()
            && FabriqueFerroviaire.getInstance()
                == FabriqueFerroviaire.getInstance()
            && FabriqueNavale.getInstance() == FabriqueNavale.getInstance(),
            "Singleton des trois fabriques"
        );

        Voyage vol = voyages.get(0);

        Reservation fenetre = vol.reserver(
            TypeSectionAvion.E, Priorite.FENETRE
        );
        verifier(
            ((Siege) fenetre.getUnite()).estFenetre(),
            "Priorite fenetre"
        );

        Reservation allee = vol.reserver(
            TypeSectionAvion.E, Priorite.ALLEE
        );
        verifier(
            ((Siege) allee.getUnite()).estAllee(),
            "Priorite allee"
        );

        vol.setStrategie(new AttributionPremiereLibre());
        vol.reserver(TypeSectionAvion.E, Priorite.AUCUNE);

        verifier(
            vol.getNbUnitesLibres(TypeSectionAvion.E) == 0,
            "Vol complet"
        );

        try {
            vol.reserver(TypeSectionAvion.E, Priorite.AUCUNE);
            throw new AssertionError("Double reservation acceptee");
        } catch (java.util.NoSuchElementException attendu) {
            System.out.println("OK : reservation supplementaire refusee");
        }

        verifier(
            voyages.get(1).getNbUnitesLibres(TypeSectionAvion.E) == 3,
            "Disponibilites independantes entre voyages"
        );

        voyages.get(3).reserver(TypeSectionTrain.E, Priorite.ALLEE);
        voyages.get(6).reserver(TypeSectionPaquebot.I, Priorite.AUCUNE);

        verifier(
            voyages.get(3).getNbUnitesLibres(TypeSectionTrain.E) == 2
            && voyages.get(6).getNbUnitesLibres(TypeSectionPaquebot.I) == 2,
            "Reservations train et croisiere"
        );

        System.out.println("Demonstration terminee avec succes.");
    }

    private static void verifier(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
        System.out.println("OK : " + message);
    }
}