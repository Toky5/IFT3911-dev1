package test;

import java.util.List;
import java.util.Vector;
import application.ControleurAdmin;
import catalogue.CatalogueCompagnies;
import catalogue.CatalogueTerminaux;
import catalogue.CatalogueVoyages;
import catalogue.ModeleSysteme;
import catalogue.Observateur;
import catalogue.RegistreReservations;
import transport.Compagnie;
import transport.CritereRecherche;
import transport.Vehicule;
import transport.VisiteurVoyage;
import transport.Voyage;

/**
 * Test des operations de l'administrateur et de leur annulation
 * (patron Commande) et de la notification des observateurs
 * (patron Observateur).
 *
 * Le catalogue et les voyages sont remplaces par des doublures simples,
 * pour tester ces deux patrons sans dependre des autres parties.
 */
public class TestAdministration {

	private static int nbErreurs = 0;

	public static void main(String[] args) {
		CatalogueTest catalogue = new CatalogueTest();
		ModeleSysteme modele = new ModeleSysteme(catalogue, new CatalogueTerminaux(),
				new CatalogueCompagnies(), new RegistreReservations());
		ControleurAdmin admin = new ControleurAdmin(modele);
		CompteurObservateur obs1 = new CompteurObservateur(modele);
		CompteurObservateur obs2 = new CompteurObservateur(modele);
		modele.attacher(obs1);
		modele.attacher(obs2);

		admin.ajouterVoyage(new VoyageTest("AC100"));
		admin.ajouterVoyage(new VoyageTest("AC200"));
		verifier("ajout de deux voyages", catalogue.taille() == 2);
		verifier("deux notifications par observateur", obs1.nb == 2 && obs2.nb == 2);

		admin.modifierPrix("AC100", "E", 250.0);
		verifier("nouveau prix", modele.getPrix("AC100", "E") == 250.0);

		admin.retirerVoyage("AC200");
		verifier("retrait", catalogue.taille() == 1);
		verifier("l'observateur relit le modele (pull)", obs1.dernierNbVoyages == 1);

		admin.annuler();
		verifier("annuler le retrait", catalogue.taille() == 2);

		admin.annuler();
		verifier("annuler le prix", modele.getPrix("AC100", "E") == 0.0);

		admin.annuler();
		admin.annuler();
		verifier("annuler les deux ajouts", catalogue.taille() == 0);
		verifier("historique vide", !admin.annuler());

		modele.detacher(obs2);
		int avant = obs2.nb;
		admin.ajouterVoyage(new VoyageTest("AC300"));
		verifier("un observateur detache n'est plus notifie", obs2.nb == avant);

		if (nbErreurs == 0) {
			System.out.println("Tous les tests ont reussi.");
		} else {
			System.out.println(nbErreurs + " test(s) en echec.");
		}
	}

	private static void verifier(String nom, boolean ok) {
		if (ok) {
			System.out.println("OK     " + nom);
		} else {
			System.out.println("ECHEC  " + nom);
			nbErreurs = nbErreurs + 1;
		}
	}

	/** Observateur qui compte les notifications et relit le modele. */
	private static class CompteurObservateur implements Observateur {
		private ModeleSysteme modele;
		private int nb = 0;
		private int dernierNbVoyages = -1;

		CompteurObservateur(ModeleSysteme modele) {
			this.modele = modele;
		}

		public void mettreAJour() {
			nb = nb + 1;
			dernierNbVoyages = modele.getVoyages().size();
		}
	}

	/** Catalogue minimal en memoire. */
	private static class CatalogueTest extends CatalogueVoyages {
		private Vector<Voyage> liste = new Vector<Voyage>();

		public void ajouter(Voyage v) {
			liste.add(v);
		}

		public void retirer(String id) {
			liste.remove(trouver(id));
		}

		public Voyage trouver(String id) {
			for (Voyage v : liste) {
				if (v.getNumero().equals(id)) {
					return v;
				}
			}
			return null;
		}

		public List<Voyage> rechercher(CritereRecherche c) {
			return new Vector<Voyage>(liste);
		}

		int taille() {
			return liste.size();
		}
	}

	/** Voyage minimal identifie par son numero. */
	private static class VoyageTest extends Voyage {
		private String numero;

		VoyageTest(String numero) {
			this.numero = numero;
		}

		public String getNumero() {
			return numero;
		}

		public boolean correspond(CritereRecherche c) {
			return true;
		}

		public Compagnie getCompagnie() {
			return null;
		}

		public Vehicule getVehicule() {
			return null;
		}

		public String accepter(VisiteurVoyage v) {
			return "";
		}
	}
}
