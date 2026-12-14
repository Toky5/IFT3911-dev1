package naval;
import java.util.List;

import transport.CritereRecherche;
import transport.VisiteurVoyage;
import reservation.IReservable;
import transport.Compagnie;
import transport.Vehicule;
import transport.Voyage;

public class Croisiere extends Voyage {
	private Paquebot paquebot;
	private java.util.Vector<Escale> escales =
        new java.util.Vector<>();

	public boolean correspond(CritereRecherche c) {
		throw new UnsupportedOperationException();
	}

	@Override
	public String accepter(VisiteurVoyage v) {
		return v.visiter(this);
	}

	public List<Escale> getEscales() {
		return java.util.Collections.unmodifiableList(escales);
	}

	public String getNumero() {
		return super.getNumero();
	}

	public double getPrix(IReservable u) {
		throw new UnsupportedOperationException();
	}

	public Compagnie getCompagnie() {
		return paquebot.getCompagnie();
	}

	public Vehicule getVehicule() {
		return paquebot;
	}
}