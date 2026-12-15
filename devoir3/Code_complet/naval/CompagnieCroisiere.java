package naval;

import transport.Compagnie;

public class CompagnieCroisiere extends Compagnie {
	public CompagnieCroisiere() {
	}

	public CompagnieCroisiere(String code, String nom) {
		super(code, nom);
	}
	private java.util.Vector<Paquebot> paquebots;
	private java.util.Vector<Croisiere> croisieres;
}