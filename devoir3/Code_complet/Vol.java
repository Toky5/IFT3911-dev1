package aerien;

import transport.CritereRecherche;
import transport.VisiteurVoyage;
import reservation.IReservable;
import transport.Compagnie;
import transport.Vehicule;
import transport.Voyage;

public class Vol extends Voyage {
	private Avion avion;
	private Aeroport origine;
	private Aeroport destination;

	public Vol() {
	}

	public Vol(Avion avion, String numero, String depart, String arrivee) {
		super(numero, depart, arrivee);
		this.avion = java.util.Objects.requireNonNull(avion);
	}

	public boolean correspond(CritereRecherche c) {
		throw new UnsupportedOperationException();
	}

	@Override
	public String accepter(VisiteurVoyage v) {
		return v.visiter(this);
	}

	public Aeroport getOrigine() {
		return this.origine;
	}

	public Aeroport getDestination() {
		return this.destination;
	}

	public String getNumero() {
    return super.getNumero();
	}

	public double getPrix(IReservable u) {
		throw new UnsupportedOperationException();
	}

	public Compagnie getCompagnie() {
		return avion.getCompagnie();
	}

	public Vehicule getVehicule() {
		return avion;
	}
}