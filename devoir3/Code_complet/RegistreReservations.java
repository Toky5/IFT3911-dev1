package catalogue;

import commun.DateHeure;
import reservation.Reservation;

public class RegistreReservations implements Repertoire<Reservation> {
	private java.util.Vector<Reservation> reservations;

	public void expirerReservations(DateHeure maintenant) {
		throw new UnsupportedOperationException();
	}

	public void ajouter(Reservation reservation) {
		throw new UnsupportedOperationException();
	}

	public void retirer(String id) {
		throw new UnsupportedOperationException();
	}

	public Reservation trouver(String id) {
		throw new UnsupportedOperationException();
	}
}