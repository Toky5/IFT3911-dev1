package reservation;

import commun.DateHeure;
import paiement.Paiement;

public class Reservation {
	private String numero;
	private DateHeure dateHeureCreation;
	private EtatReservation etat;
	private IOffre offre;
	private IReservable unite;
	private Passager passager;
	private Paiement paiement;

	public boolean estActive(DateHeure maintenant) {
		throw new UnsupportedOperationException();
	}

	public double getMontant() {
		throw new UnsupportedOperationException();
	}

	public void confirmer(Passager p, Paiement pa) {
		throw new UnsupportedOperationException();
	}
}