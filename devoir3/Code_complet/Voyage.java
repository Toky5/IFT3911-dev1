package transport;
import commun.DateHeure;

import reservation.Reservation;
import commun.Priorite;
import reservation.IReservable;
import reservation.IOffre;

public abstract class Voyage implements IOffre {
	private String numero;
	private DateHeure depart;
	private DateHeure arrivee;
	private java.util.Vector<Reservation> reservations = new java.util.Vector<>();
	private IStrategieAttribution strategie = new attribution.AttributionPremiereLibre();

	public abstract boolean correspond(CritereRecherche c);
	
	protected Voyage() {
	}

	protected Voyage(String numero, String depart, String arrivee) {
		this.numero = numero;
		this.depart = new DateHeure(java.time.LocalDateTime.parse(depart));
		this.arrivee = new DateHeure(java.time.LocalDateTime.parse(arrivee));

		if (!this.arrivee.getValeur().isAfter(this.depart.getValeur())) {
			throw new IllegalArgumentException("L'arrivee doit suivre le depart");
		}

	}

	public void setStrategie(IStrategieAttribution strategie) {
		this.strategie = java.util.Objects.requireNonNull(
			strategie, "La strategie est obligatoire"
		);
	}

	public synchronized int getNbUnitesLibres(ITypeSection t) {
		return getUnitesLibres(t).size();
	}

	public synchronized Reservation reserver(ITypeSection t, Priorite p) {
		java.util.Objects.requireNonNull(p, "La priorite est obligatoire");

		java.util.List<UniteReservable> libres = getUnitesLibres(t);

		UniteReservable choisie = strategie.choisir(
			java.util.Collections.unmodifiableList(libres), p);

		if (choisie == null || !libres.contains(choisie)) {
			throw new IllegalStateException(
				"La strategie a retourne une unite invalide"
			);
		}

		Reservation reservation = new Reservation(this, choisie);
		reservations.add(reservation);
		return reservation;
	}

	private java.util.List<UniteReservable> getUnitesLibres(ITypeSection t) {
		java.util.List<UniteReservable> libres = new java.util.ArrayList<>(
			getVehicule().getSection(t).getUnites()
		);

		DateHeure maintenant = new DateHeure(java.time.LocalDateTime.now());

		for (Reservation reservation : reservations) {
			if (reservation.estActive(maintenant)) {
				libres.remove(reservation.getUnite());
			}
		}

		return libres;
	}
	
	public double getPrix(IReservable u) {
		throw new UnsupportedOperationException();
	}

	public abstract Compagnie getCompagnie();

	public abstract Vehicule getVehicule();

	public abstract String accepter(VisiteurVoyage v);

	public String getNumero() {
		return this.numero;
	}

	public DateHeure getDepart() {
		return this.depart;
	}

	public DateHeure getArrivee() {
		return this.arrivee;
	}
}