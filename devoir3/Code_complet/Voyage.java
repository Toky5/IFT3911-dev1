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
	private java.util.Vector<Reservation> reservations;
	private IStrategieAttribution strategie;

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

		this.reservations = new java.util.Vector<>();
	}

	public void setStrategie(IStrategieAttribution strategie) {
		this.strategie = java.util.Objects.requireNonNull(
			strategie, "La strategie est obligatoire"
		);
	}

	public int getNbUnitesLibres(ITypeSection t) {
		throw new UnsupportedOperationException();
	}

	public Reservation reserver(ITypeSection t, Priorite p) {
		throw new UnsupportedOperationException();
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