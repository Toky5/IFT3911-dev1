package ferroviaire;

import transport.Voyage;
import transport.Vehicule;
import transport.Compagnie;
import transport.Terminal;
import transport.FabriqueTransport;

public class FabriqueFerroviaire implements FabriqueTransport {

	private static final FabriqueFerroviaire instance = new FabriqueFerroviaire();

	private FabriqueFerroviaire() {
		}

	public static FabriqueFerroviaire getInstance() {
    	return instance;
	}

	public Voyage creerVoyage(Vehicule v, String numero, String depart, String arrivee) {
		if (!(v instanceof Train)) {
			throw new IllegalArgumentException("Vehicule incompatible");
		}
		return new TrajetFerroviaire((Train) v, numero, depart, arrivee);
	}

	public Compagnie creerCompagnie(String code, String nom) {
		return new CompagnieFerroviaire(code, nom);
	}

	public Vehicule creerVehicule(Compagnie c, String id) {
		if (!(c instanceof CompagnieFerroviaire)) {
			throw new IllegalArgumentException("Compagnie incompatible");
		}
		return new Train((CompagnieFerroviaire) c, id);
	}

	public Terminal creerTerminal(String code, String ville) {
		return new Gare(code, ville);
	}
}