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