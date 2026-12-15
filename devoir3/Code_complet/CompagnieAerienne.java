package aerien;

import transport.Compagnie;

public class CompagnieAerienne extends Compagnie {
	public CompagnieAerienne() {
	}
	public CompagnieAerienne(String code, String nom) {
		super(code, nom);
	}
	private java.util.Vector<Avion> flotte;
	private java.util.Vector<Vol> vols;
}