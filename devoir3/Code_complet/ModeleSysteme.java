package catalogue;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import commun.Priorite;
import reservation.Reservation;
import transport.CritereRecherche;
import transport.ITypeSection;
import transport.Voyage;

/**
 * Sujet concret du patron Observateur et receveur du patron Commande.
 * Chaque methode qui change l'etat appelle notifier() a la fin
 * (notification declenchee par le sujet).
 */
public class ModeleSysteme extends Sujet {
	private CatalogueVoyages voyages;
	private CatalogueTerminaux terminaux;
	private CatalogueCompagnies compagnies;
	private RegistreReservations registre;
	/** Prix assigne par l'administrateur, par voyage et par section (cle "numero/section"). */
	private Map<String, Double> prix = new HashMap<String, Double>();

	public ModeleSysteme() {
		this(new CatalogueVoyages(), new CatalogueTerminaux(), new CatalogueCompagnies(), new RegistreReservations());
	}

	public ModeleSysteme(CatalogueVoyages voyages, CatalogueTerminaux terminaux,
			CatalogueCompagnies compagnies, RegistreReservations registre) {
		this.voyages = voyages;
		this.terminaux = terminaux;
		this.compagnies = compagnies;
		this.registre = registre;
	}

	public void ajouterVoyage(Voyage v) {
		voyages.ajouter(v);
		notifier();
	}

	/** Retire le voyage et le retourne, pour que la commande puisse l'annuler. */
	public Voyage retirerVoyage(String numero) {
		Voyage v = voyages.trouver(numero);
		if (v != null) {
			voyages.retirer(numero);
			notifier();
		}
		return v;
	}

	/** Assigne un prix et retourne l'ancien, pour que la commande puisse l'annuler. */
	public double modifierPrix(String numero, String section, double nouveauPrix) {
		double ancien = getPrix(numero, section);
		prix.put(cle(numero, section), nouveauPrix);
		notifier();
		return ancien;
	}

	/**
	 * Reservation d'une unite. Le choix de l'unite est delegue a Voyage.reserver
	 * (patron Strategie, partie d'un autre membre).
	 */
	public Reservation reserver(String numero, ITypeSection t, Priorite p) {
		Voyage v = voyages.trouver(numero);
		if (v == null) {
			throw new IllegalArgumentException("Voyage inconnu : " + numero);
		}
		Reservation r = v.reserver(t, p);
		registre.ajouter(r);
		notifier();
		return r;
	}

	/** Tous les voyages : un critere nul signifie aucun filtre. */
	public List<Voyage> getVoyages() {
		return voyages.rechercher(null);
	}

	public List<Voyage> rechercher(CritereRecherche c) {
		return voyages.rechercher(c);
	}

	/** Retourne 0 si aucun prix n'a encore ete assigne. */
	public double getPrix(String numero, String section) {
		Double p = prix.get(cle(numero, section));
		if (p == null) {
			return 0.0;
		}
		return p.doubleValue();
	}

	public CatalogueTerminaux getTerminaux() {
		return terminaux;
	}

	public CatalogueCompagnies getCompagnies() {
		return compagnies;
	}

	private String cle(String numero, String section) {
		return numero + "/" + section;
	}
}
