package transport;

import reservation.IReservable;

public abstract class UniteReservable implements IReservable {
	private String numero;

	public String getIdentifiant() {
		throw new UnsupportedOperationException();
	}

	public double getCoefficient() {
		throw new UnsupportedOperationException();
	}
}