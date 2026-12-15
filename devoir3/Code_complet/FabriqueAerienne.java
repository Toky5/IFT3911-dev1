package aerien;

import transport.Voyage;
import transport.Vehicule;
import transport.Compagnie;
import transport.Terminal;
import transport.FabriqueTransport;

public class FabriqueAerienne implements FabriqueTransport {

	private static final FabriqueAerienne instance = new FabriqueAerienne();

	private FabriqueAerienne() {
	}

	public static FabriqueAerienne getInstance() {
    	return instance;
	}

	public Voyage creerVoyage(Vehicule v, String numero, String depart, String arrivee) {
		throw new UnsupportedOperationException();
	}

	public Compagnie creerCompagnie(String code, String nom) {
		throw new UnsupportedOperationException();
	}

	public Vehicule creerVehicule(Compagnie c, String id) {
		throw new UnsupportedOperationException();
	}

	public Terminal creerTerminal(String code, String ville) {
		throw new UnsupportedOperationException();
	}
}