package ferroviaire;
import java.util.List;

import transport.CritereRecherche;
import transport.VisiteurVoyage;
import reservation.IReservable;
import transport.Compagnie;
import transport.Vehicule;
import transport.Voyage;

public class TrajetFerroviaire extends Voyage {
	private Train train;
	private java.util.Vector<Arret> arrets =
        new java.util.Vector<>();

	public TrajetFerroviaire() {
	}

	public TrajetFerroviaire(Train train, String numero, String depart, String arrivee) {
		super(numero, depart, arrivee);
		this.train = java.util.Objects.requireNonNull(train);
	}

	public boolean correspond(CritereRecherche c) {
		throw new UnsupportedOperationException();
	}

	public String accepter(VisiteurVoyage v) {
		return v.visiter(this);
	}

	public List<Arret> getArrets() {
		return java.util.Collections.unmodifiableList(arrets);
	}

	public String getNumero() {
		return super.getNumero();
	}

	public double getPrix(IReservable u) {
		throw new UnsupportedOperationException();
	}

	public Compagnie getCompagnie() {
		return train.getCompagnie();
	}

	public Vehicule getVehicule() {
		return train;
	}
}