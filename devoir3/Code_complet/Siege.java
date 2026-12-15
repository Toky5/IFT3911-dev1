package transport;

public class Siege extends UniteReservable {
	private int rangee;
	private char colonne;
	private boolean fenetre;
	private boolean allee;

	public Siege() {
	}

	public Siege(int rangee, char colonne, boolean fenetre, boolean allee) {
		this.rangee = rangee;
		this.colonne = colonne;
		this.fenetre = fenetre;
		this.allee = allee;
	}

	public boolean estAllee() {
		return this.allee;
	}

	public boolean estFenetre() {
		return this.fenetre;
	}

	public String getIdentifiant() {
		throw new UnsupportedOperationException();
	}

	public double getCoefficient() {
		throw new UnsupportedOperationException();
	}
}