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
		if (!(v instanceof Avion)) {
			throw new IllegalArgumentException("Vehicule incompatible");
		}
		return new Vol((Avion) v, numero, depart, arrivee);
	}

	public Compagnie creerCompagnie(String code, String nom) {
		return new CompagnieAerienne(code, nom);
	}

	public Vehicule creerVehicule(Compagnie c, String id) {
		if (!(c instanceof CompagnieAerienne)) {
			throw new IllegalArgumentException("Compagnie incompatible");
		}
		return new Avion((CompagnieAerienne) c, id);
	}

	public Terminal creerTerminal(String code, String ville) {
		return new Aeroport(code, ville);
	}
}